# Data Classes

## Concept
A data class is a class whose main purpose is to hold data. The compiler generates `equals`, `hashCode`, `toString`, `copy` and `componentN` functions based on the primary constructor properties.

## Key rules
- A data class needs at least one primary constructor parameter, and every parameter must be `val` or `var`.
- Only properties in the primary constructor take part in the generated functions. Properties in the body do not.
- `copy` makes a new object with some values changed; the original is unchanged.
- A data class cannot be `abstract`, `open`, `sealed` or `inner`.

## Example
```kotlin
data class Book(val title: String, val pages: Int)

fun main() {
    val a = Book("Kotlin", 400)
    val b = a.copy(pages = 420)
    val (title, pages) = b
    println(a == Book("Kotlin", 400))  // structural equality
    println("$title $pages")
}
```

## Common pitfalls
- Mutable properties in a data class used as a `HashSet` or `HashMap` key. Changing them after insertion breaks lookups.
- Expecting body properties to appear in `toString` or `equals`.
- Using a data class with a shared mutable reference and assuming `copy` makes a deep copy. It is shallow.

## Interview quick check
Why are data classes usually made of `val` properties?
