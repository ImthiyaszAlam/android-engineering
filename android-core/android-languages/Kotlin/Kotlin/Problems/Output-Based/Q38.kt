sealed interface Shape

data class Circle(val radius: Double) : Shape
data class Rect(val w: Double, val h: Double) : Shape

fun area(s: Shape): Double = when (s) {
    is Circle -> 3.0 * s.radius * s.radius
    is Rect -> s.w * s.h
}

fun main() {
    val shapes = listOf(Circle(2.0), Rect(3.0, 4.5), Circle(0.5))
    println(shapes.sumOf { area(it) })
    println(shapes.map { it::class.simpleName })
    println(Rect(1.0, 2.0) == Rect(1.0, 2.0))
}
