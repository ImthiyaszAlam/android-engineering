// Practice file: Abstract Classes
//
// What to practice:
// - Declaring abstract members
// - Concrete members in an abstract class that use abstract ones
// - Why you cannot instantiate an abstract class

abstract class Shape(val name: String) {
    abstract fun area(): Double

    fun info(): String = "$name with area ${area()}"
}

class Square(private val side: Double) : Shape("Square") {
    override fun area(): Double = side * side
}

// TASK 1 (Basic): Create a Circle class that extends Shape with name "Circle".
// It takes a radius and computes area as 3.14 * radius * radius.

// TASK 2 (Intermediate): Add an abstract function perimeter(): Double to Shape.
// Implement it in Square. Then decide what happens to Circle and fix it.

// TASK 3 (Intermediate): Add a non-abstract function describeAll(shapes: List<Shape>): List<String>
// that returns info() for each shape.

// TASK 4 (Interview): Explain in a comment why calling area() from the Shape init block
// would be risky if a subclass's property is used by area().

fun main() {
    val sq = Square(3.0)
    println(sq.info())
}
