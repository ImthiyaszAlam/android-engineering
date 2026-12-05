public class StaticMembersAndSingleton {

    static class Order {
        private static int counter = 0;
        private final int id;

        Order() {
            counter++;
            this.id = counter;
        }

        static int totalCreated() {
            return counter;
        }

        int getId() {
            return id;
        }
    }

    static class AppSettings {
        private static final AppSettings INSTANCE = new AppSettings();
        private String theme = "light";

        private AppSettings() {
        }

        static AppSettings getInstance() {
            return INSTANCE;
        }

        String getTheme() {
            return theme;
        }

        // TASK 1 (Basic): Add a method setTheme(String newTheme) that updates the theme.

        // TASK 2 (Intermediate): Create a static nested class MathUtils with a static method
        // square(int x) returning x * x. Call it from main without creating an instance.
    }

    // TASK 3 (Intermediate): Add a static method resetCounter() to Order that resets the counter to 0.
    // Explain why a static method cannot read the id field of a particular Order.

    // TASK 4 (Interview): Explain in a comment why the static counter in Order is not thread-safe,
    // and how you could fix it with AtomicInteger.

    public static void main(String[] args) {
        Order a = new Order();
        Order b = new Order();
        System.out.println(a.getId() + " " + b.getId());
        System.out.println(Order.totalCreated());
        System.out.println(AppSettings.getInstance().getTheme());
    }
}
