# Interfaces

## Concept
An interface defines a contract: a set of functions and properties a class must provide. A class can implement **many** interfaces, which is how Kotlin gets multiple type inheritance.

## Key rules
- Interfaces can have abstract members and members with default implementations.
- Interfaces cannot store state in a backing field. A property in an interface must be abstract or have a getter that does not use a backing field.
- When two interfaces give the same default method, the implementing class must override it and can choose `super<Interface>.method()`.

## Example
```kotlin
interface Clickable {
    fun click()
    fun hint(): String = "Tap to activate"
}

class Button : Clickable {
    override fun click() = println("Button clicked")
}
```

## Common pitfalls
- Two interfaces with the same default method and no override. The compiler reports a conflict.
- Expecting an interface property to hold a value. It has no backing field.

## Interview quick check
Why does Kotlin allow multiple interfaces but only one superclass?
