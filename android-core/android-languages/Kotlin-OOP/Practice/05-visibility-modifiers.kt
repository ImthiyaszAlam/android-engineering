// Practice file: Visibility Modifiers
//
// What to practice:
// - private, protected, internal and public members
// - Restricting an override's visibility
// - Choosing the right modifier for a top-level declaration

class BankAccount {
    private var balance: Int = 0
    internal val accountId: String = "ACC-001"

    fun deposit(amount: Int) {
        balance += amount
    }

    fun currentBalance(): Int = balance
}

open class Logger {
    protected open fun formatMessage(message: String): String = message
}

// TASK 1 (Basic): Add a private function inside BankAccount called validate(amount: Int): Boolean
// that returns true when amount is positive. Use it in deposit() and ignore invalid amounts.

// TASK 2 (Basic): Add a protected function inside BankAccount named auditLog() returning a String.
// Explain in a comment why it is not accessible from main().

// TASK 3 (Intermediate): Create class ConsoleLogger that extends Logger and overrides
// formatMessage with public visibility. Explain why making it private would not compile.

// TASK 4 (Interview): Decide and explain whether a helper top-level function used by
// several files of the same module should be private, internal or public.

fun main() {
    val account = BankAccount()
    account.deposit(100)
    println(account.currentBalance())
    println(account.accountId)
}
