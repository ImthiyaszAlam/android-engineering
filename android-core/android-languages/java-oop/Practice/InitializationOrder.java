public class InitializationOrder {

    static class Base {
        static {
            System.out.println("Base static block");
        }

        {
            System.out.println("Base instance block");
        }

        Base() {
            System.out.println("Base constructor");
            describe();
        }

        void describe() {
            System.out.println("Base describe");
        }
    }

    static class Derived extends Base {
        static {
            System.out.println("Derived static block");
        }

        private String name = "derived-name";

        {
            System.out.println("Derived instance block, name = " + name);
        }

        Derived() {
            System.out.println("Derived constructor");
        }

        @Override
        void describe() {
            System.out.println("Derived describe, name = " + name);
        }
    }

    // TASK 1 (Basic): Predict the output of main, then run it and compare.

    // TASK 2 (Intermediate): Add a second static block to Derived placed after the first one.
    // Predict where its output appears in the sequence.

    // TASK 3 (Intermediate): Change Derived so that name is initialised in its constructor
    // instead of at declaration. Explain how the output of describe() changes when called from Base.

    // TASK 4 (Interview): Explain in a comment why calling overridable methods from constructors
    // is a bug source, and how you would avoid it (for example, final classes or no overriding).

    public static void main(String[] args) {
        new Derived();
    }
}
