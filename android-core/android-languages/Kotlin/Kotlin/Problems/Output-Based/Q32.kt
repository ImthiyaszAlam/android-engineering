fun main() {
    val result = mutableListOf<String>()

    val total = listOf(3, 7, 2)
        .also { result.add("size=${it.size}") }
        .map { it * it }
        .let { squares -> squares.sum() }
        .run { this + 1 }

    println(total)
    println(result)

    val builder = StringBuilder()
        .apply { append("a") }
        .also { it.append("b") }
        .let { it.append("c") }

    println(builder)
}
