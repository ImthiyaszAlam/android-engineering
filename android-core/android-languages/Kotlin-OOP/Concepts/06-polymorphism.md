# Polymorphism

## Concept
Polymorphism means one interface, many implementations. A variable of a supertype can refer to any subtype object, and the method that runs is chosen at runtime. This is called **dynamic dispatch**.

## Key rules
- Overridden methods are dispatched on the runtime type of the object.
- Only members are dispatched dynamically. Extension functions are resolved on the static (declared) type.
- Overloaded methods are chosen at compile time based on parameter types.

## Example
```kotlin
open class Animal {
    open fun sound(): String = "..."
}

class Dog : Animal() {
    override fun sound(): String = "Woof"
}

class Cat : Animal() {
    override fun sound(): String = "Meow"
}

fun main() {
    val animals: List<Animal> = listOf(Dog(), Cat(), Animal())
    animals.forEach { println(it.sound()) }
}
```

## Common pitfalls
- Assuming an extension function on a superclass is overridden by a subclass. It is not.
- Confusing overloading (compile-time) with overriding (runtime).

## Interview quick check
What does this print: a subclass defines `fun show(x: Any)` and an extension `fun Animal.show(x: String)`, then calls it through an `Animal` variable?
