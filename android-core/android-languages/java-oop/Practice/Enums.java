public class Enums {

    enum Level {
        LOW(1),
        MEDIUM(5),
        HIGH(10);

        private final int score;

        Level(int score) {
            this.score = score;
        }

        int getScore() {
            return score;
        }

        boolean isAbove(Level other) {
            return this.score > other.score;
        }
    }

    // TASK 1 (Basic): Add a constant CRITICAL with score 20 to Level.

    // TASK 2 (Intermediate): Create an enum Operation with constants ADD, SUBTRACT and MULTIPLY.
    // Declare an abstract method int apply(int a, int b) and implement it in each constant body.

    // TASK 3 (Intermediate): Write a static method Level parseLevel(String text) that returns
    // the constant whose name matches text ignoring case, or null if none matches.
    // Do not use valueOf, which throws an exception.

    // TASK 4 (Interview): Explain in a comment why storing ordinal() in a database is fragile.

    public static void main(String[] args) {
        System.out.println(Level.HIGH.isAbove(Level.MEDIUM));
        for (Level l : Level.values()) {
            System.out.println(l.name() + " " + l.getScore());
        }
    }
}
