# Visibility Modifiers

## Concept
Visibility controls who can access a declaration. Kotlin has four modifiers: `private`, `protected`, `internal` and `public`. `public` is the default.

## Key rules
- `private` at top level: visible only inside the same file. Inside a class: visible only inside that class.
- `protected`: visible inside the class and its subclasses. Not allowed for top-level declarations.
- `internal`: visible anywhere in the same module (for example, one Gradle module).
- `public`: visible everywhere.
- An overriding member cannot be more restrictive than the member it overrides.

## Example
```kotlin
class Account {
    private var balance = 0
    internal val id = "ACC-1"
    protected open fun audit() { }

    fun deposit(amount: Int) {
        balance += amount
    }
}
```

## Common pitfalls
- Thinking `protected` works at package level. It does not.
- Using `internal` for libraries and expecting other modules to see it.
- Making an override less visible, which is a compile error.

## Interview quick check
Which modifier would you use to hide a helper function that is shared across several files in one module?
