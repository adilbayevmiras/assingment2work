package com.example.assingment2;

import humans.Human;
import interfaces.IStudy;
import people.Employee;
import people.Student;
import java.util.Scanner; // Required for user input

public class Assingment2Application {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Interactive Program Demonstration ---");

        // 1. Input for Student
        System.out.print("Enter Student's name: ");
        String studentName = scanner.nextLine();

        // Creating student with your specific group ST-2501
        Student student = new Student(studentName, 19, "ST-2501");

        // 2. Input for Employee
        System.out.print("Enter Employee's name: ");
        String employeeName = scanner.nextLine();
        Employee employee = new Employee(employeeName, 30);

        System.out.println("\n--- Results ---\n");

        // 3. Demonstration of Polymorphism
        Human humanRef = student;
        IStudy studyRef = employee;

        // 4. Calling methods
        humanRef.introduce();
        student.study();
        System.out.println();

        employee.introduce();
        employee.work();
        studyRef.study();

        scanner.close(); // Closing the scanner
    }
}