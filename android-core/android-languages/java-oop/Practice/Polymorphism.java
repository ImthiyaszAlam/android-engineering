public class Polymorphism {

    static class Animal {
        String sound() {
            return "...";
        }
    }

    static class Dog extends Animal {
        @Override
        String sound() {
            return "Woof";
        }
    }

    static class Cat extends Animal {
        @Override
        String sound() {
            return "Meow";
        }
    }

    // TASK 1 (Basic): Create class Cow extends Animal and override sound() to return "Moo".

    // TASK 2 (Intermediate): Create an Animal array containing a Dog, a Cat and a Cow.
    // Print each sound through the Animal type.

    static String kind(Object o) {
        return "object";
    }

    static String kind(String s) {
        return "string";
    }

    // TASK 3 (Intermediate): Add an overload static String kind(Animal a) returning "animal".
    // Then in main, call kind() with an Object variable holding a String, and with a Dog variable.
    // Predict the result of each call before running the code.

    // TASK 4 (Interview): Write a comment explaining why overloaded methods are chosen at compile
    // time, and what changes if you cast an object to a different type before calling the method.

    public static void main(String[] args) {
        Animal a = new Dog();
        System.out.println(a.sound());
    }
}
