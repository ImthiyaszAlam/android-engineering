public class SealedClassesAndInterfaces {

    sealed interface UiState permits Loading, Success, Failure, Idle {}

    record Loading(int progress) implements UiState {}
    record Success(java.util.List<String> items) implements UiState {}
    record Failure(String reason) implements UiState {}
    record Idle() implements UiState {}

    static String describe(UiState state) {
        if (state instanceof Loading l) {
            return "Loading " + l.progress() + "%";
        } else if (state instanceof Success s) {
            return "Loaded " + s.items().size() + " items";
        } else if (state instanceof Failure f) {
            return "Error: " + f.reason();
        } else {
            return "Idle";
        }
    }

    // TASK 1 (Basic): Add a new record Retry(int attempt) implementing UiState.
    // Add it to the permits clause and update describe() so that it still returns a sensible String.

    // TASK 2 (Intermediate): Write static boolean isTerminal(UiState state) that returns true
    // for Success and Failure only, using instanceof checks.

    // TASK 3 (Intermediate): Create a sealed interface Result<T> permits Ok, Err.
    // Create record Ok<T>(T value) and record Err<T>(String message).
    // Write static <T> T getOrDefault(Result<T> result, T fallback) using instanceof.

    // TASK 4 (Interview): Explain in a comment what would happen to existing instanceof chains
    // if you added a new permitted type, and why a Java 21 switch would help catch the omission.

    public static void main(String[] args) {
        System.out.println(describe(new Loading(40)));
        System.out.println(describe(new Idle()));
    }
}
