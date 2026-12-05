public class ClassesAndConstructors {

    static class Person {
        private final String name;
        private int age;

        Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        // TASK 1 (Basic): Add a constructor Person(String name) that sets age to 0.
        // Use this(name, 0) to delegate to the existing constructor.

        // TASK 2 (Intermediate): Add a method birthday() that increases age by 1.

        String describe() {
            return name + " (" + age + ")";
        }
    }

    // TASK 3 (Intermediate): Create a static nested class Product with a private constructor
    // and a static factory method create(String title, double price) that returns a Product.

    // TASK 4 (Interview): Explain in a comment what happens if you write a method called
    // Person() that has a void return type, and why the compiler does not treat it as a constructor.

    public static void main(String[] args) {
        Person p = new Person("Asha", 30);
        System.out.println(p.describe());
    }
}
