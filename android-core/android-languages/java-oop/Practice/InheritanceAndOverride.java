public class InheritanceAndOverride {

    static class Vehicle {
        protected final int wheels;

        Vehicle(int wheels) {
            this.wheels = wheels;
        }

        public String describe() {
            return "Vehicle with " + wheels + " wheels";
        }

        // TASK 1 (Basic): Add a method honk() that returns "Beep".
        // Do not mark it final, so subclasses may change it later.
    }

    static class Car extends Vehicle {
        Car() {
            super(4);
        }

        // TASK 2 (Basic): Override describe() and return "Car: " followed by the base result.
        // Use super.describe() and annotate with @Override.
    }

    static class Bicycle extends Vehicle {
        Bicycle() {
            super(2);
        }

        // TASK 3 (Intermediate): Override describe() and mark the method final so that
        // no subclass of Bicycle can override it again. Return "Bicycle with two wheels".
    }

    // TASK 4 (Interview): Create a class Scooter extends Bicycle and try to override describe().
    // Explain in a comment why this fails to compile.

    public static void main(String[] args) {
        Vehicle[] vehicles = { new Car(), new Bicycle(), new Vehicle(3) };
        for (Vehicle v : vehicles) {
            System.out.println(v.describe());
        }
    }
}
