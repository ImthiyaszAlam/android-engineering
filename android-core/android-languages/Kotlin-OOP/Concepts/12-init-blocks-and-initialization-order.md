# Init Blocks and Initialisation Order

## Concept
When an object is created, Kotlin runs the superclass constructor first, then the subclass property initialisers and `init` blocks in the order they appear in the class body.

## Key rules
- `init` blocks and property initialisers run in textual order within a class.
- The superclass is fully initialised before the subclass starts.
- Calling an `open` member from a superclass initialiser can see uninitialised subclass fields.
- Multiple `init` blocks are allowed.

## Example
```kotlin
open class Parent {
    init {
        println("Parent init")
    }
}

class Child : Parent() {
    val label: String = "child".also { println("Child property") }

    init {
        println("Child init")
    }
}

fun main() {
    Child()
}
```

Output order: `Parent init`, `Child property`, `Child init`.

## Common pitfalls
- Using a property declared below an `init` block that reads it. It will be `null` or default because it is not yet assigned.
- Calling overridable functions from constructors.

## Interview quick check
What is printed if a superclass `init` calls an `open` function that the subclass overrides and reads a `val` initialised in the subclass?
