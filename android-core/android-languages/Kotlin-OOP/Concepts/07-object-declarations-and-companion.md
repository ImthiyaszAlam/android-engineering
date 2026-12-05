# Object Declarations and Companion Objects

## Concept
- An `object` declaration creates a **singleton**: one instance, created lazily on first access.
- A `companion object` is an object tied to a class. Its members are accessed with the class name, similar to static members in Java.

## Key rules
- `object` has no constructor call and cannot be instantiated.
- A companion object can have a name, and it can implement interfaces.
- Companion members are shared by all instances of the class.
- Use `@JvmStatic` if Java code must call a companion function as a real static method.

## Example
```kotlin
object Logger {
    fun log(message: String) = println("[LOG] $message")
}

class User(val name: String) {
    companion object {
        fun guest(): User = User("Guest")
    }
}

fun main() {
    Logger.log("start")
    val u = User.guest()
    println(u.name)
}
```

## Common pitfalls
- Storing mutable state in a singleton without thinking about thread safety.
- Using a companion object as a place to put all helper functions when a top-level function would be simpler.

## Interview quick check
How does an `object` differ from a class with a private constructor and a companion holding one instance?
