# Composition and Delegation

## Concept
Composition means building a class from other objects instead of inheriting from a parent class. Kotlin supports this directly with **delegation**: `class X(y: Y) : Y by y` forwards all `Y` members to `y` automatically.

## Key rules
- Prefer composition when a class only needs part of another class's behaviour.
- `by` delegation works with interfaces, not classes. The class must implement the interface.
- You can still override any delegated member.
- Property delegation (`by lazy`, `by Delegates.observable`) is a different feature that uses the same keyword.

## Example
```kotlin
interface Engine {
    fun start(): String
}

class PetrolEngine : Engine {
    override fun start(): String = "Petrol engine started"
}

class Car(engine: Engine) : Engine by engine

fun main() {
    val car = Car(PetrolEngine())
    println(car.start())
}
```

## Common pitfalls
- Trying to delegate to a class that is not an interface.
- Using inheritance for code reuse when a simple delegate would be cleaner.

## Interview quick check
Why is composition often easier to test and change than deep inheritance?
