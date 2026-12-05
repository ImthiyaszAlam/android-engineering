import kotlinx.coroutines.*

fun main() = runBlocking {
    val log = mutableListOf<String>()

    val job = launch {
        log.add("A start")
        delay(100)
        log.add("A end")
    }

    launch {
        log.add("B start")
        delay(50)
        log.add("B end")
    }

    log.add("main before join")
    job.join()
    log.add("main after join")

    println(log.joinToString(" | "))
}
