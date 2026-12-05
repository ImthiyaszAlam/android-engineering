// Practice file: Inheritance and Override
//
// What to practice:
// - Making a class and a member open
// - Overriding and calling super
// - Preventing further overriding with final override
// - Calling a base constructor with arguments

open class Vehicle(val wheels: Int) {
    open fun describe(): String = "Vehicle with $wheels wheels"

    fun honk(): String = "Beep"
    // TASK 1 (Basic): Make honk() overridable, so that a subclass can change it.
}

class Car : Vehicle(4) {
    // TASK 2 (Basic): Override describe() and add the words "Car:" before the base result.
    // Use super.describe().
}

class Bicycle : Vehicle(2) {
    // TASK 3 (Intermediate): Override describe() and mark it final override so no
    // further subclass can change it. Return "Bicycle with two wheels".
}

class Scooter : Vehicle(2) {
    // TASK 4 (Interview): Explain in a comment why Scooter cannot override Bicycle's describe().
}

fun main() {
    val vehicles: List<Vehicle> = listOf(Car(), Bicycle(), Vehicle(3))
    vehicles.forEach { println(it.describe()) }
}
