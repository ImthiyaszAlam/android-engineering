
# Part 2: References and Garbage Collection

## 1. Understanding References

In Part 1, we learned that objects are generally created in heap memory and references allow us to access those objects.

Now let's understand how references affect Garbage Collection.

Consider:

```kotlin
class User {
    val name = "Alex"
}

fun main() {
    val user = User()
}
```

Here:

- `User()` creates an object.
- `user` holds a reference to that object.
- The object remains reachable while a valid reference to it exists.

### Multiple References to the Same Object

Consider:

```kotlin
fun main() {

    val user1 = User()

    val user2 = user1

}
```

What happens?

Both variables point to the same object.

```text
       user1
         |
         |
         v
      +--------+
      |        |
      |  User  |
      | Object |
      |        |
      +--------+
         ^
         |
         |
       user2
```

Important:

`user2 = user1` does not create another User object.

It copies the reference.

Therefore, both variables reference the same object.

---

## 2. What Is a Strong Reference?

A strong reference is the normal reference we use when working with objects in Kotlin and Java.

As long as an object is reachable through a strong reference from a GC Root, it cannot be garbage collected.

Example:

```kotlin
class User {
    val name = "Alex"
}

fun main() {

    val user = User()

}
```

The variable `user` holds a normal strong reference to the object.

As long as that reference is reachable, the object remains reachable.

### Another Example

```kotlin
object UserManager {

    var savedUser: User? = null

}

fun main() {

    val user = User()

    UserManager.savedUser = user

}
```

Even after the `main()` function finishes, the object can remain reachable.

Why?

Because `UserManager.savedUser` still holds a reference to it.

```text
       GC Root
          |
          v
    UserManager
          |
          v
      savedUser
          |
          v
      User Object
```

**Interview Point:**

A strong reference keeps an object reachable and prevents GC from collecting it while that reference remains reachable.

---

## 3. What Are GC Roots?

GC Roots are special starting points used by the garbage collector to determine which objects are reachable.

Think of GC Roots as the starting points of a search.

The garbage collector starts from these roots and follows references.

If an object can be reached from a GC Root, it is considered reachable.

### Common Examples of GC Roots

- References from active thread stacks.
- References held by running threads.
- Static fields.
- JNI references.
- Certain runtime-managed references.

The exact GC Root categories depend on the runtime implementation.

### Example

```kotlin
class User {
    val name = "Alex"
}

object UserManager {
    var user = User()
}
```

Here:

1. `UserManager` is a singleton.
2. It holds a reference to a User object.
3. The singleton is reachable from the runtime.
4. The User object is reachable through the singleton.

Therefore, GC cannot collect the User object.

### Visual Representation

```text
        GC Root
           |
           v
      UserManager
           |
           v
       User Object
```

### Important Concept

Garbage Collection does not check whether your application still logically needs an object.

It checks whether the object is reachable.

This explains why memory leaks happen.

An object may no longer be needed by the application but can remain reachable through an unwanted reference.

---

## 4. What Happens When a Reference Goes Out of Scope?

Consider:

```kotlin
class User

fun main() {

    val user1 = User()

    var user2 = User()

    UserManager.savedUser = user2

}
```

Let's understand the references.

### Object 1

`user1` references the first User object.

When `main()` finishes, its local reference goes out of scope.

If there are no other references, that object becomes eligible for GC.

### Object 2

`user2` references the second User object.

The same object is also stored in `UserManager.savedUser`.

When `main()` finishes, the local reference disappears, but the singleton reference remains.

Therefore, the second object remains reachable.

```text
After main() finishes:

User Object 1
      ^
      |
 No reachable reference
      |
 Eligible for GC


User Object 2
      ^
      |
      |
UserManager.savedUser
      |
      v
   GC Root
```

**Remember:**

A local variable going out of scope does not guarantee that its object becomes unreachable.

Other references may still exist.

---

## 5. What Is a Weak Reference?

A WeakReference is a special type of reference that does not prevent its referenced object from being garbage collected.

Normally, references are strong references.

But sometimes we want to refer to an object without keeping it alive.

That is where WeakReference is useful.

### Example

```kotlin
import java.lang.ref.WeakReference

class User

fun main() {

    val user = User()

    val weakUser = WeakReference(user)

}
```

Here:

- `user` is a strong reference.
- `weakUser` is a weak reference.

As long as `user` exists, the object remains strongly reachable.

The weak reference does not prevent collection.

### What Happens When the Strong Reference Is Removed?

```kotlin
import java.lang.ref.WeakReference

class User

fun main() {

    var user: User? = User()

    val weakUser = WeakReference(user)

    user = null

    val result = weakUser.get()

}
```

Let's understand:

1. A User object is created.
2. `user` holds a strong reference.
3. `weakUser` holds a weak reference.
4. `user` is assigned null.
5. If no other strong references exist, the object becomes eligible for GC.
6. After GC collects it, `weakUser.get()` returns null.

### Visual Representation

Before removing the strong reference:

```text
user (Strong Reference)
          |
          v
      User Object
          ^
          |
weakUser (Weak Reference)
```

After removing the strong reference:

```text
user = null

weakUser (Weak Reference)
          |
          v
      User Object

Object is eligible for GC.
```

After the object is collected:

```text
weakUser.get() = null
```

### Important

`weakUser.get()` may return the object before GC collects it.

It returns null after the object has been collected.

Never assume that a weakly referenced object will remain available.

Example:

```kotlin
val user = weakUser.get()

if (user != null) {
    println(user)
} else {
    println("User object was collected")
}
```

---

## 6. Strong Reference vs Weak Reference

| Feature | Strong Reference | Weak Reference |
|---|---|---|
| Keeps object reachable | Yes | No |
| Prevents GC | While reachable | No |
| Object can be collected | When no strong path remains | Even while weak reference exists |
| Typical usage | Normal object access | Optional references |

### Simple Analogy

Imagine an object is a person in a room.

- Strong reference: Someone is holding that person and preventing them from leaving.
- Weak reference: Someone only knows where that person is. They are free to leave.

The weak reference does not keep the object alive.

---

## 7. What Is a Soft Reference?

Java also provides SoftReference.

A soft reference allows an object to remain available until the runtime decides to reclaim it, typically under memory pressure.

Example:

```kotlin
import java.lang.ref.SoftReference

class User

fun main() {

    val user = User()

    val softUser = SoftReference(user)

}
```

Unlike a weak reference, a softly referenced object may remain available longer.

However, collection timing is not guaranteed.

### WeakReference vs SoftReference

| Feature | WeakReference | SoftReference |
|---|---|---|
| Prevents GC | No | No |
| Collection behavior | Can be collected when no strong references remain | Runtime may retain it until memory pressure |
| Predictable lifetime | No | No |

### Should We Use SoftReference for Android Caching?

Generally, no.

SoftReference is not a dependable caching strategy.

For image or object caching, prefer a bounded cache such as `LruCache`.

A bounded cache gives you control over how much memory the cache can use.

---

## 8. How a Singleton Can Cause a Memory Leak

Consider:

```kotlin
object MyManager {

    var activity: Activity? = null

}
```

Now:

```kotlin
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        MyManager.activity = this
    }

}
```

What happens?

1. Activity is created.
2. Singleton stores the Activity reference.
3. Activity is destroyed.
4. Singleton still holds the old Activity.
5. Old Activity remains reachable.
6. GC cannot collect it.

### Visual Representation

```text
GC Root
   |
   v
MyManager (Singleton)
   |
   v
Old MainActivity
   |
   v
View Hierarchy
```

This can retain the Activity and many objects associated with its UI.

### Better Approach

Avoid storing Activity references in application-wide singletons.

If you only need application-level information or services, use an application context where appropriate.

If a temporary reference is unavoidable, manage its lifecycle carefully.

---

## 9. How Does Android Decide Which Objects to Collect?

The garbage collector uses reachability.

It does not simply collect objects based on their age or whether a function has finished.

### Example

```kotlin
class User

object UserManager {
    var savedUser: User? = null
}

fun main() {

    var user1: User? = User()

    val user2 = User()

    UserManager.savedUser = user2

    user1 = null

}
```

Let's examine both objects.

| Object | Reference Status | GC Eligible? |
|---|---|---|
| User 1 | No remaining strong reference | Yes |
| User 2 | Referenced by UserManager | No |

GC can collect User 1 when it performs collection.

User 2 remains reachable through the singleton.

### Key Rule

GC collects based on reachability, not based on whether an object is useful.

---

## 10. Quick Revision

### Important Terms

| Term | Meaning |
|---|---|
| Strong Reference | Normal reference that keeps an object reachable |
| Weak Reference | Reference that does not prevent GC |
| Soft Reference | Reference that may allow an object to remain until memory pressure |
| GC Root | Starting point for reachability analysis |
| Reachable Object | Object accessible from a GC Root |
| Unreachable Object | Object with no path from a GC Root |
| WeakReference.get() | Returns the object if it has not been collected; otherwise null |

### Remember These Five Rules

1. Normal Kotlin and Java references are strong references.
2. GC Roots are starting points for reachability analysis.
3. Objects reachable from GC Roots are not collected.
4. WeakReference does not prevent garbage collection.
5. A singleton can keep an object alive longer than intended.

---

## 11. Interview Questions and Answers

### Q1. What is a strong reference?

A strong reference is a normal reference to an object.

As long as the object remains reachable through a strong reference from a GC Root, GC cannot collect it.

### Q2. What are GC Roots?

GC Roots are starting points used by the garbage collector to determine object reachability.

Examples include active thread stacks, static fields, JNI references, and runtime-managed references.

### Q3. What happens when a local variable goes out of scope?

The local reference is no longer available from that scope.

If no other reachable references point to the object, it becomes eligible for garbage collection.

### Q4. What is a WeakReference?

A WeakReference refers to an object without preventing it from being garbage collected.

If no strong references remain, the object can be collected.

### Q5. What does WeakReference.get() return?

It returns the referenced object if it is still available.

It returns null after the object has been collected.

### Q6. What is the difference between strong and weak references?

A strong reference keeps an object reachable.

A weak reference does not prevent the object from being garbage collected.

### Q7. What is a SoftReference?

A SoftReference is a reference that allows the runtime to retain an object until it decides to reclaim it, typically under memory pressure.

Its lifetime is not guaranteed.

### Q8. Can a singleton cause a memory leak?

Yes.

A singleton can live throughout the application process.

If it stores an Activity reference, it may prevent the destroyed Activity from being garbage collected.

### Q9. Does GC check whether an object is still needed by the application?

No.

GC checks reachability, not the application's logical need for the object.

### Q10. Should we use WeakReference for caching?

Generally, no.

WeakReference does not provide predictable cache retention.

For Android caching, a bounded cache such as `LruCache` is usually a better choice.

---

## 12. Practice Questions

Try answering these without looking at the explanations.

### Question 1

What happens here?

```kotlin
val user1 = User()
val user2 = user1
```

Are two User objects created?

### Question 2

Can GC collect this object after `main()` finishes?

```kotlin
object UserManager {
    var user: User? = null
}

fun main() {
    val user = User()
    UserManager.user = user
}
```

Why?

### Question 3

What is the difference between a strong reference and a weak reference?

### Question 4

What does `WeakReference.get()` return after the referenced object has been collected?

### Question 5

Why is storing an Activity in a singleton dangerous?

### Question 6

Why is WeakReference not a reliable caching solution?

---

## Part 2 Complete

You should now understand:

- Strong references
- Weak references
- Soft references
- GC Roots
- Reachability analysis
- How objects become eligible for GC
- How singleton references can cause memory leaks
- Why GC checks reachability instead of application-level usefulness
