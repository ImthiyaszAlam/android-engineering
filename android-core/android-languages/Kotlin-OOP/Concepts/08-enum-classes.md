# Enum Classes

## Concept
An enum class represents a fixed set of constants. Each entry is an object of the enum class, and it can have its own properties and methods.

## Key rules
- Every entry is a singleton instance.
- Each entry can pass arguments to the enum's constructor.
- Enums provide `name`, `ordinal`, `values()` (and `entries` in newer Kotlin), and `valueOf(name)`.
- An enum can implement interfaces, and each entry can override an abstract member.

## Example
```kotlin
enum class Planet(val massKg: Double) {
    EARTH(5.97e24),
    MARS(6.42e23);

    fun describe(): String = "$name has mass $massKg kg"
}

fun main() {
    println(Planet.EARTH.describe())
    println(Planet.valueOf("MARS").ordinal)
}
```

## Common pitfalls
- Relying on `ordinal` for stored data. Reordering entries breaks it. Store a stable value instead.
- Calling `valueOf` with an unknown name, which throws `IllegalArgumentException`.

## Interview quick check
When would you use an enum with abstract methods instead of a `when` expression inside a normal function?
