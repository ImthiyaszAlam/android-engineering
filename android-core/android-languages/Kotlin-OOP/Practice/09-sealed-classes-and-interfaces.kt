// Practice file: Sealed Classes and Interfaces
//
// What to practice:
// - Declaring a closed hierarchy
// - Exhaustive when without else
// - Mixing data classes and objects in one hierarchy

sealed interface UiState
data class Loading(val progress: Int) : UiState
data class Success(val items: List<String>) : UiState
data class Failure(val reason: String) : UiState
object Idle : UiState

fun describe(state: UiState): String = when (state) {
    is Loading -> "Loading ${state.progress}%"
    is Success -> "Loaded ${state.items.size} items"
    is Failure -> "Error: ${state.reason}"
    Idle -> "Idle"
}

// TASK 1 (Basic): Add a new subtype Retry(val attempt: Int) : UiState and update describe()
// so that the when still compiles without an else branch.

// TASK 2 (Intermediate): Write fun isTerminal(state: UiState): Boolean that returns true
// for Success and Failure only, using an exhaustive when.

// TASK 3 (Intermediate): Write a sealed class Result<out T> with Ok(value: T) and Err(message: String).
// Write fun <T> Result<T>.getOrNull(): T? using when.

// TASK 4 (Interview): Explain what happens to existing exhaustive when expressions
// when you add a new subtype to a sealed hierarchy, and why that is useful.

fun main() {
    println(describe(Loading(40)))
    println(describe(Idle))
}
