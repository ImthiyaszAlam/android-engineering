fun process(items: List<Int>): String {
    items.forEach { item ->
        if (item == 3) return "stopped at $item"
        println("item $item")
    }
    return "completed"
}

fun main() {
    println(process(listOf(1, 2, 3, 4)))
    println(process(listOf(5, 6)))

    val labels = listOf(1, 2, 3).map { x ->
        if (x == 2) return@map "two"
        "n$x"
    }
    println(labels)
}
