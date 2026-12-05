// Practice file: Enum Classes
//
// What to practice:
// - Enum entries with constructor arguments
// - Enum functions and properties
// - Abstract members implemented per entry

enum class Level(val score: Int) {
    LOW(1),
    MEDIUM(5),
    HIGH(10);

    fun isAbove(other: Level): Boolean = score > other.score
}

// TASK 1 (Basic): Add a new entry CRITICAL with score 20 to Level.

// TASK 2 (Intermediate): Create an enum class Operation with entries ADD, SUBTRACT and MULTIPLY.
// Give it an abstract fun apply(a: Int, b: Int): Int and implement it for each entry.

// TASK 3 (Intermediate): Write a function parseLevel(text: String): Level? that returns the entry
// whose name matches text ignoring case, or null if none matches.
// Hint: check Level.entries and compare names. (Do not use valueOf, which throws.)

// TASK 4 (Interview): Explain why storing ordinal in a database is fragile.

fun main() {
    println(Level.HIGH.isAbove(Level.MEDIUM))
    println(Level.entries.map { it.name })
}
