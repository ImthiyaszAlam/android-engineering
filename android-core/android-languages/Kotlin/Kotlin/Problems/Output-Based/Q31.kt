open class Base {
    open val label: String = "base"

    init {
        println("Base init: $label")
    }
}

class Derived : Base() {
    override val label: String = "derived"

    init {
        println("Derived init: $label")
    }
}

fun main() {
    Derived()
}
