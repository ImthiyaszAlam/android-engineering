data class Point(var x: Int, var y: Int)

fun main() {
    val a = Point(1, 2)
    val set = hashSetOf(a, Point(3, 4))

    println(set.contains(Point(1, 2)))

    a.x = 10

    println(set.contains(Point(1, 2)))
    println(set.contains(Point(10, 2)))
    println(set.size)
    println(Point(1, 2) == Point(1, 2))
    println(Point(1, 2) === Point(1, 2))
}
