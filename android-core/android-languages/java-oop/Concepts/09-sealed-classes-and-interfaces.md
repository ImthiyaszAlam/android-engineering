# Sealed Classes and Interfaces

## Concept
A sealed class or interface restricts which types may extend or implement it, using the `permits` clause. Combined with records and pattern matching, sealed hierarchies model a closed set of states or results. Available from Java 17.

## Key rules
- `sealed` requires `permits` (unless the subclasses are in the same file, where it can be inferred).
- Each permitted subtype must be `final`, `sealed` or `non-sealed`. Records are implicitly final.
- Pattern matching with `switch` (Java 21) can be exhaustive over a sealed type, so no `default` is needed.
- Before Java 21, use `instanceof` checks for each subtype.

## Example
```java
sealed interface Payment permits Card, Cash {}

record Card(String last4) implements Payment {}
record Cash(int amount) implements Payment {}

static int fee(Payment p) {
    if (p instanceof Card c) {
        return 2;
    } else if (p instanceof Cash c) {
        return 0;
    }
    throw new IllegalStateException();
}
```

## Common pitfalls
- Forgetting `permits` when the subtypes are in other files.
- Adding a new permitted type and not updating the `switch` or `instanceof` chain.
- Making a permitted subtype non-final without marking it `non-sealed` or `sealed`.

## Interview quick check
What changes in the sealed hierarchy when you add a new permitted subtype?
