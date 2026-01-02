package humans;

// Abstract class - cannot be instantiated directly
public abstract class Human {
    protected String name; // protected - accessible to subclasses
    protected int age;

    public Human(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Abstract method (no implementation)
    public abstract void introduce();
}