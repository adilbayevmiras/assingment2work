package people;

import humans.Human;
import interfaces.IStudy;

// final class - cannot be extended
public final class Student extends Human implements IStudy {
    private final String studentId; // final field - cannot be changed after initialization

    public Student(String name, int age, String studentId) {
        super(name, age);
        this.studentId = studentId;
    }

    @Override
    public void introduce() {
        System.out.println("Hello! I am a student. My name is " + name + ", I am " + age + " years old. My ID: " + studentId);
    }

    @Override
    public void study() {
        System.out.println(name + " is currently studying Java.");
    }
}