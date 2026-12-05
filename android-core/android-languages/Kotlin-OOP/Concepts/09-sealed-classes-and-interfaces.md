# Sealed Classes and Interfaces

## Concept
A sealed class or sealed interface restricts which classes can extend it. All direct subtypes are known to the compiler, so a `when` expression over them can be exhaustive without an `else` branch. They are used to model closed sets of states or results.

## Key rules
- Direct subclasses must be declared in the same package and module (since Kotlin 1.5).
- Sealed classes can have subclasses that are regular classes, data classes, or objects.
- Because the hierarchy is closed, adding a new subclass makes exhaustive `when` expressions fail to compile, which is a useful safety net.

## Example
```kotlin
sealed interface Payment
data class Card(val last4: String) : Payment
data class Cash(val amount: Int) : Payment
object Unknown : Payment

fun fee(p: Payment): Int = when (p) {
    is Card -> 2
    is Cash -> 0
    Unknown -> 0
}
```

## Common pitfalls
- Adding `else` anyway, which hides the safety of exhaustiveness.
- Putting a subclass in another file of a different package, which is not allowed.

## Interview quick check
How does a sealed hierarchy help when modelling UI state such as Loading, Success and Error?
