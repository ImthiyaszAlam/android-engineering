# Abstract Classes

## Concept
An `abstract` class cannot be instantiated. It can declare **abstract members** that subclasses must implement, and it can also provide concrete code. Use it when classes share state or behaviour and some steps must be customised.

## Key rules
- `abstract class` cannot be created directly with a constructor call.
- Abstract members have no body and must be overridden in a non-abstract subclass.
- Abstract members are implicitly `open`, so you do not write `open` on them.
- An abstract class may hold state (properties with backing fields), unlike an interface.

## Example
```kotlin
abstract class Shape(val name: String) {
    abstract fun area(): Double

    fun info(): String = "$name with area ${area()}"
}

class Square(private val side: Double) : Shape("Square") {
    override fun area(): Double = side * side
}
```

## Common pitfalls
- Calling an abstract function from the abstract class's `init` block. The subclass state is not ready yet.
- Using an abstract class when only a contract is needed. An interface is usually enough.

## Interview quick check
When would you choose an abstract class over an interface?
