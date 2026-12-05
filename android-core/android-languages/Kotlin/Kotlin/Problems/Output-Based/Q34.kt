class Counter {
    companion object {
        var created = 0

        init {
            println("Companion init")
        }
    }

    init {
        created++
        println("Counter init $created")
    }
}

fun main() {
    println("main start")
    Counter()
    Counter()
    println("created=${Counter.created}")
}
