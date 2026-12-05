public class AccessModifiers {

    static class BankAccount {
        private int balance;
        final String accountId = "ACC-001";

        public void deposit(int amount) {
            balance += amount;
        }

        public int currentBalance() {
            return balance;
        }

        // TASK 1 (Basic): Add a private method isValid(int amount) that returns true when amount is positive.
        // Use it in deposit() so that invalid amounts are ignored.

        // TASK 2 (Basic): Add a protected method auditLog() returning a String.
        // Explain in a comment why it is accessible from another class in the same package
        // but would not be accessible from a non-subclass in another package.
    }

    static class Logger {
        protected String formatMessage(String message) {
            return message;
        }
    }

    // TASK 3 (Intermediate): Create class ConsoleLogger extends Logger and override formatMessage
    // with public visibility. Then try using package-private visibility and explain the error.

    // TASK 4 (Interview): Decide and explain whether a helper method used only inside one class
    // should be private, package-private or public.

    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.deposit(100);
        System.out.println(account.currentBalance());
        System.out.println(account.accountId);
    }
}
