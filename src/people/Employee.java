package people;

import humans.Human;
import interfaces.IWork;
import interfaces.IStudy;

public class Employee extends Human implements IWork, IStudy {
    public Employee(String name, int age) {
        super(name, age);
    }

    @Override
    public void introduce() {
        System.out.println("Greetings. I am an employee. My name is " + name + ", age: " + age);
    }

    @Override
    public void work() {
        System.out.println(name + " is performing work tasks.");
    }

    @Override
    public void study() {
        System.out.println(name + " is taking professional development courses.");
    }
}