# Inheritance and Override

## Concept
Inheritance lets a class reuse and extend another class. In Kotlin, classes are **final by default**. To allow inheritance you mark the class `open`, and to allow a member to be overridden you mark it `open` too.

## Key rules
- `open class Base` allows `class Derived : Base()`.
- A member must be `open` (or `abstract`) in the base class to be overridden.
- An overriding member is always `open` by default, unless you add `final override`.
- `super.member()` calls the base implementation.
- Kotlin has single class inheritance; use interfaces for multiple types.

## Example
```kotlin
open class Vehicle(val wheels: Int) {
    open fun describe(): String = "Vehicle with $wheels wheels"
}

class Car : Vehicle(4) {
    override fun describe(): String = "Car: ${super.describe()}"
}
```

## Common pitfalls
- Forgetting `open`, which gives a compile error when you try to override.
- Calling an overridable method from a constructor of the base class, because the subclass's properties are not initialised yet.
- Using inheritance just to reuse code. Often composition is a better fit (see topic 11).

## Interview quick check
What is the difference between `final override fun` and `override fun` in a subclass?
