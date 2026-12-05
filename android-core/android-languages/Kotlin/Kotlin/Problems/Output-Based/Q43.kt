import kotlinx.coroutines.*

fun main() = runBlocking {
    val handler = CoroutineExceptionHandler { _, e ->
        println("handled: ${e.message}")
    }

    val scope = CoroutineScope(SupervisorJob() + handler)

    val a = scope.launch {
        delay(10)
        throw RuntimeException("A failed")
    }

    val b = scope.launch {
        delay(50)
        println("B finished")
    }

    joinAll(a, b)
    println("done, b cancelled? ${b.isCancelled}")
}
