import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

fun main() = runBlocking {
    val source = flow {
        println("start")
        emit("x")
        emit("y")
        println("end")
    }

    source
        .onEach { println("before $it") }
        .map { it.uppercase() }
        .onCompletion { println("completed") }
        .collect { println("collected $it") }
}
