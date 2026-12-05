// Practice file: Init Blocks and Initialisation Order
//
// What to practice:
// - Order of superclass init, property initialisers and init blocks
// - Multiple init blocks in one class
// - Risk of calling open members from a constructor

open class Base {
    init {
        println("Base init")
        describe()
    }

    open fun describe() {
        println("Base describe")
    }
}

class Derived : Base() {
    private val name: String = "derived-name"

    init {
        println("Derived init, name = $name")
    }

    override fun describe() {
        println("Derived describe, name = $name")
    }
}

// TASK 1 (Basic): Predict the output of main, then run it.

// TASK 2 (Intermediate): Add a second init block to Derived, placed before the first one.
// Predict where its output appears relative to the others.

// TASK 3 (Intermediate): Move the name property into Base as a constructor parameter instead.
// Explain how the output changes.

// TASK 4 (Interview): Explain why calling open functions from a constructor is considered
// a bug source, and how you would avoid it.

fun main() {
    Derived()
}
