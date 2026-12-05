open class Animal(val name: String) {
    override fun toString(): String = "Animal($name)"
}

class Dog(name: String) : Animal(name)

class Box<out T>(private val item: T) {
    fun get(): T = item
}

class Namer<in T> {
    fun describe(value: T): String = "item: $value"
}

fun describeDogs(namer: Namer<Dog>, dogs: List<Dog>): List<String> =
    dogs.map { namer.describe(it) }

fun main() {
    val box: Box<Animal> = Box(Dog("Rex"))
    println(box.get().name)

    val namer: Namer<Animal> = Namer()
    println(describeDogs(namer, listOf(Dog("Ada"), Dog("Bolt"))))

    println(Dog("Mo"))
}
