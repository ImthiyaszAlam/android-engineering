import kotlinx.coroutines.*

suspend fun fetch(id: Int): Int {
    delay(10)
    if (id == 2) throw IllegalStateException("bad id $id")
    return id * 100
}

fun main() = runBlocking {
    val results = mutableListOf<String>()

    for (id in 1..3) {
        try {
            val value = coroutineScope {
                async { fetch(id) }.await()
            }
            results.add("ok $value")
        } catch (e: IllegalStateException) {
            results.add("error ${e.message}")
        }
    }

    println(results)
}
