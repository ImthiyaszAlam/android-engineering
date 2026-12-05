import kotlinx.coroutines.*

suspend fun task(name: String, delayMs: Long): String {
    try {
        delay(delayMs)
        return "$name done"
    } finally {
        println("$name cleanup")
    }
}

fun main() = runBlocking {
    val result = withTimeoutOrNull(100) {
        task("slow", 500)
    }
    println("result: $result")

    val fast = task("fast", 10)
    println(fast)

    val ex = try {
        coroutineScope {
            launch { task("child", 1000) }
            launch { throw IllegalArgumentException("boom") }
        }
        "no error"
    } catch (e: IllegalArgumentException) {
        "caught ${e.message}"
    }
    println(ex)
}
