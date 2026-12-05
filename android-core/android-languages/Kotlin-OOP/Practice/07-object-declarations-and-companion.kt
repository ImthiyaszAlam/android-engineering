// Practice file: Object Declarations and Companion Objects
//
// What to practice:
// - Singleton with object
// - Companion object used as a factory
// - Companion members accessed with the class name

object AppSettings {
    var theme: String = "light"
}

class Order(val id: Int) {
    companion object {
        private var counter = 0

        fun create(): Order {
            counter++
            return Order(counter)
        }
    }
}

// TASK 1 (Basic): Add a function setTheme(newTheme: String) inside AppSettings that updates theme.

// TASK 2 (Intermediate): Add a companion function totalCreated(): Int inside Order
// that returns the counter value. Make it return the correct count after several create() calls.

// TASK 3 (Intermediate): Create an object MathUtils with a function square(x: Int): Int.
// Use it from main without creating an instance.

// TASK 4 (Interview): Explain why a mutable companion counter like this is risky
// when several threads call create() at the same time.

fun main() {
    val a = Order.create()
    val b = Order.create()
    println("${a.id} ${b.id}")
    println(AppSettings.theme)
}
