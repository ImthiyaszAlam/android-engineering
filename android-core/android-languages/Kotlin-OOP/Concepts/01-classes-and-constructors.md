# Classes and Constructors

## Concept
A class is a blueprint for objects. In Kotlin a class can have one **primary constructor**, declared in the class header, and any number of **secondary constructors**, declared in the body with `constructor`.

## Key rules
- Properties declared with `val` or `var` in the primary constructor are created and initialised automatically.
- Parameters without `val` or `var` are only available during initialisation (in `init` blocks and property initialisers).
- A secondary constructor must delegate to the primary constructor with `: this(...)`, directly or indirectly.
- If a class has no primary constructor, every secondary constructor must call `super(...)` if the superclass needs arguments.

## Example
```kotlin
class Person(val name: String, var age: Int) {
    constructor(name: String) : this(name, 0)
}

val p1 = Person("Asha", 30)
val p2 = Person("Ravi")   // age defaults to 0 through the secondary constructor
```

## Common pitfalls
- Confusing a constructor parameter with a property. `class A(x: Int)` does not create a property `x`.
- Putting logic in a secondary constructor that belongs in the primary one. Prefer default parameter values instead of many constructors.
- Forgetting that `private constructor` blocks outside creation, which is useful with factory functions.

## Interview quick check
Why would you use `class User private constructor(val id: Int)` with a companion `create` function?
