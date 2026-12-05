fun main() {
    val numbers = listOf(1, 2, 3, 4, 5)

    val result = numbers.asSequence()
        .map { println("map $it"); it * 2 }
        .filter { println("filter $it"); it > 4 }
        .take(2)
        .toList()

    println(result)
}
