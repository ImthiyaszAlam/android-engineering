
# Part 1: Android Memory Management Basics

## 1. What Is Memory?

When an Android application runs, it needs memory to store information and perform operations.

For example, imagine a shopping application.

It needs memory to store:

- User information
- Product details
- Shopping cart items
- Images
- API responses
- Screen state

Memory is the space where this information is stored while the application is running.

### What is RAM?

RAM stands for Random Access Memory.

It is the device's temporary working memory.

When an application runs, its process uses RAM to store the data it needs.

For example:

```kotlin
data class User(
    val name: String,
    val age: Int
)

fun main() {
    val user = User("Alex", 25)
}
```

When `User` is created, memory is needed to store that object.

**Important:** RAM is temporary. When an application process is terminated, its in-memory data is lost unless it was persisted somewhere.

---

## 2. What Is Heap Memory?

The heap is a memory area where objects are generally allocated.

In Kotlin and Java, objects created at runtime are typically allocated on the managed heap.

Consider this example:

```kotlin
class User {
    val name = "Imthiyas"
}

fun main() {
    val user = User()
}
```

Let's understand what happens.

### Step 1: Create an object

```kotlin
val user = User()
```

`User()` creates a new `User` object.

The object is stored in heap memory.

### Step 2: Store its reference

The variable `user` holds a reference that allows us to access that object.

Think of it this way:

```text
          Stack
    +----------------+
    |                |
    | user           |
    |   |            |
    +---|------------+
        |
        | Reference
        v
          Heap
    +----------------+
    |                |
    | User Object    |
    |                |
    | name =         |
    | "Imthiyas"     |
    +----------------+
```

Here:

- `user` is a reference variable.
- `User()` creates the actual object.
- The object lives in heap memory.

**Remember:**

An object is the actual data stored in memory.

A reference is what allows code to access that object.

---

## 3. What Happens When a Reference Becomes Null?

Consider:

```kotlin
class User {
    val name = "Imthiyas"
}

fun main() {

    var user: User? = User()

    user = null
}
```

Let's understand this step by step.

### Step 1: Object creation

```kotlin
var user: User? = User()
```

A `User` object is created in heap memory.

The `user` variable holds its reference.

```text
user ───────────> User Object
```

### Step 2: Assign null

```kotlin
user = null
```

Now the `user` variable no longer references the object.

```text
user = null

Heap:
+----------------+
| User Object    |
|                |
| name =         |
| "Imthiyas"     |
+----------------+
```

The object may still exist in heap memory temporarily.

However, if no other references point to it, it becomes **eligible for Garbage Collection**.

### Important

Setting a reference to `null` does not immediately delete the object.

It only removes that particular reference.

If another reference still points to the object, it remains reachable.

Example:

```kotlin
class User

fun main() {

    var user1: User? = User()

    val user2 = user1

    user1 = null
}
```

Here:

- `user1` no longer references the object.
- `user2` still references the same object.
- Therefore, the object is still reachable.

```text
user1 = null

user2 ───────────> User Object
```

---

## 4. What Is Garbage Collection (GC)?

Garbage Collection is the process of identifying objects that are no longer reachable and reclaiming their memory.

Android uses ART (Android Runtime), which manages the execution of Android applications and provides garbage collection for managed objects.

### Why Do We Need Garbage Collection?

Imagine an application that creates thousands of objects.

Some objects are no longer needed.

If memory occupied by those objects is never reclaimed, the application can consume more and more memory.

Garbage Collection helps reclaim memory occupied by unreachable objects.

### Example

```kotlin
class User {
    val name = "Alex"
}

fun createUser() {

    val user = User()

}
```

What happens?

1. `createUser()` starts.
2. A `User` object is created.
3. The local variable `user` references that object.
4. `createUser()` finishes.
5. Its local reference goes out of scope.
6. If no other references exist, the object becomes eligible for GC.

### Visual Representation

```text
While function is running:

user ───────────> User Object


After function finishes:

No reachable reference

                  User Object
                       |
                       v
                Eligible for GC
```

### Does GC Run Immediately?

No.

Becoming eligible for GC does not mean the object is collected immediately.

The runtime decides when garbage collection should happen.

You should never depend on GC running at a specific time.

**Interview Point:**

Garbage Collection identifies unreachable objects and reclaims their memory. It does not simply delete every object whose function has finished.

---

## 5. What Is a Memory Leak?

A memory leak occurs when an application unintentionally keeps objects in memory even though they are no longer needed.

The important concept is that an object can become unnecessary but still remain reachable.

If an object is reachable, GC generally cannot collect it.

### Example: Activity Memory Leak

Consider this code:

```kotlin
object MyManager {

    var activity: Activity? = null

}
```

`MyManager` is a singleton.

A singleton is an object that has one shared instance throughout the application process.

Now consider:

```kotlin
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        MyManager.activity = this
    }
}
```

Let's understand the problem.

### Step 1: Activity is created

```kotlin
MyManager.activity = this
```

`this` refers to the current `MainActivity`.

The singleton stores a reference to it.

```text
MyManager (Singleton)
       |
       v
   MainActivity
```

### Step 2: Activity is destroyed

Suppose the user rotates the device.

The old Activity is destroyed, and Android creates a new Activity instance.

However, `MyManager.activity` still points to the old Activity.

```text
MyManager (Singleton)
       |
       v
 Old MainActivity
 (Destroyed)
```

### Step 3: Why can't GC collect it?

The old Activity is still reachable through the singleton.

Therefore, GC cannot collect it.

The old Activity and potentially its entire View hierarchy remain in memory.

This is a memory leak.

### How to Fix It?

The best approach is to avoid storing Activity references in application-wide singletons.

If a reference is temporarily necessary, ensure it is released when no longer needed.

For example:

```kotlin
override fun onDestroy() {
    super.onDestroy()

    MyManager.activity = null
}
```

However, this cleanup approach is not a universal solution. Avoid retaining Activity references in long-lived objects in the first place.

### Important Difference

| Situation | Result |
|---|---|
| Object has no reachable references | Eligible for GC |
| Object is still reachable and needed | Remains in memory normally |
| Object is still reachable but no longer needed | Potential memory leak |

**Interview Point:**

A memory leak occurs when an object that is no longer needed remains reachable through an unwanted reference, preventing garbage collection.

---

## 6. Common Causes of Memory Leaks in Android

### 6.1 Static or Singleton References to Activities

Problem:

```kotlin
object AppManager {
    var activity: Activity? = null
}
```

A singleton can live as long as the application process.

If it retains an Activity, that Activity may remain in memory after destruction.

Solution:

Avoid storing Activity references in long-lived objects.

Use application context when an operation genuinely needs a context that can live for the application's lifetime.

### 6.2 Fragment View Binding Leak

Consider:

```kotlin
class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null

    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentHomeBinding.inflate(
            inflater,
            container,
            false
        )

        return binding.root
    }
}
```

The problem is that a Fragment can remain alive after its View is destroyed.

If the Fragment keeps its old binding reference, it also keeps the old View hierarchy in memory.

### Correct Implementation

```kotlin
class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null

    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentHomeBinding.inflate(
            inflater,
            container,
            false
        )

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()

        _binding = null
    }
}
```

### Why onDestroyView()?

Because the Fragment lifecycle and View lifecycle are different.

```text
Fragment Lifecycle:

onCreate()
    |
onCreateView()
    |
onViewCreated()
    |
onDestroyView()  <-- View is destroyed
    |
onDestroy()     <-- Fragment is destroyed
```

The Fragment may survive after `onDestroyView()`.

Therefore, clear the binding in `onDestroyView()`.

**Interview Point:**

Fragment binding should be cleared in `onDestroyView()` because the Fragment can outlive its View.

### 6.3 Listeners and Callbacks

Problem:

A long-lived object registers a listener that references an Activity.

If the listener is not removed, the Activity may remain reachable.

Example:

```kotlin
class MainActivity : AppCompatActivity() {

    private val listener = object : SomeListener {

        override fun onUpdate() {
            // Update UI
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        SomeManager.registerListener(listener)
    }
}
```

If `SomeManager` retains the listener after the Activity is destroyed, the Activity can leak.

Solution:

Unregister listeners when they are no longer needed.

```kotlin
override fun onDestroy() {
    SomeManager.unregisterListener(listener)

    super.onDestroy()
}
```

Choose the cleanup lifecycle event based on how long the listener is intended to remain active.

### 6.4 Large Images

Loading large images can consume significant memory.

For example, a bitmap with dimensions 4000 × 3000 using ARGB_8888 requires approximately:

```text
4000 × 3000 × 4 bytes

= 48,000,000 bytes

≈ 45.8 MiB
```

Loading multiple large images can create serious memory pressure.

Solutions:

- Load images at the size actually needed.
- Downsample images.
- Use image-loading libraries such as Coil or Glide.
- Avoid keeping unnecessary bitmap references.
- Use bounded image caches.

Example with Coil in Jetpack Compose:

```kotlin
AsyncImage(
    model = imageUrl,
    contentDescription = "Product image",
    modifier = Modifier.size(120.dp)
)
```

The image loader can handle image fetching, decoding, and caching based on the configured request and target size.

---

## 7. How to Prevent Memory Leaks

Here are practical Android development guidelines:

| Practice | Why It Helps |
|---|---|
| Avoid storing Activity references in singletons | Prevents Activities from being retained |
| Use application context when appropriate | Avoids unnecessary Activity retention |
| Clear Fragment binding in `onDestroyView()` | Releases the old View hierarchy |
| Unregister listeners | Prevents unwanted callback references |
| Cancel unnecessary callbacks and tasks | Prevents objects from being retained longer than needed |
| Use bounded caches | Prevents caches from growing without limits |
| Downsample images | Reduces bitmap memory usage |
| Use LeakCanary | Helps detect retained objects and memory leaks |

### What Is LeakCanary?

LeakCanary is an Android library that helps detect memory leaks.

It watches objects that should become eligible for garbage collection, such as destroyed Activities.

If an object remains retained unexpectedly, LeakCanary can generate a leak trace showing the reference path.

Example dependency:

```kotlin
dependencies {
    debugImplementation(
        "com.squareup.leakcanary:leakcanary-android:2.14"
    )
}
```

The version is an example. Use a current compatible release for your project.

---

## 8. Quick Revision

### Important Terms

| Term | Meaning |
|---|---|
| RAM | Temporary working memory used by running applications |
| Heap | Memory area where objects are generally allocated |
| Object | Actual instance created at runtime |
| Reference | Allows code to access an object |
| GC | Garbage Collection |
| ART | Android Runtime |
| Reachable Object | Object that can be accessed through references from GC roots |
| Unreachable Object | Object that cannot be reached from GC roots |
| Memory Leak | Unwanted object retention that prevents memory reclamation |

### Remember These Four Rules

1. Objects are generally allocated in heap memory.
2. References allow us to access objects.
3. GC can reclaim unreachable objects.
4. Objects that are no longer needed but remain reachable can cause memory leaks.

---

## 9. Interview Questions and Answers

### Q1. What is heap memory in Android?

Heap memory is the memory area where objects are generally allocated at runtime.

For example:

```kotlin
val user = User()
```

The `User` object is generally allocated in the managed heap.

### Q2. What is Garbage Collection?

Garbage Collection is the process of identifying unreachable objects and reclaiming their memory.

Android uses ART to manage garbage collection for managed objects.

### Q3. Does setting an object reference to null immediately destroy the object?

No.

Setting a reference to null removes that particular reference.

If no other reachable references point to the object, it becomes eligible for garbage collection.

GC decides when to reclaim it.

### Q4. What is the difference between an object and a reference?

An object is the actual instance stored in memory.

A reference is what allows code to access that object.

Example:

```kotlin
val user = User()
```

`User()` creates the object, and `user` holds its reference.

### Q5. What is a memory leak?

A memory leak occurs when an object that is no longer needed remains reachable through an unwanted reference.

Because it remains reachable, GC cannot reclaim it.

### Q6. How can an Activity cause a memory leak?

If a long-lived object such as a singleton stores a reference to an Activity, the Activity may remain reachable even after it is destroyed.

The singleton prevents GC from reclaiming it.

### Q7. Why should Fragment binding be cleared in onDestroyView()?

A Fragment can outlive its View.

If binding is not cleared, it can retain the destroyed View hierarchy.

Therefore, set the binding reference to null in `onDestroyView()`.

### Q8. Does garbage collection prevent all memory leaks?

No.

GC can reclaim unreachable objects.

However, it cannot reclaim objects that are still reachable, even if the application no longer needs them.

### Q9. What is ART?

ART stands for Android Runtime.

It provides the environment in which Android applications execute and manages services such as memory management and garbage collection.

### Q10. How do you detect memory leaks in Android?

Use LeakCanary to identify potential leaks and Android Studio Memory Profiler to inspect memory usage, allocations, and heap dumps.

---

## 10. Practice Questions

Try answering these without looking at the explanations.

### Question 1

What happens when this function finishes?

```kotlin
fun createUser() {
    val user = User()
}
```

Does the object get deleted immediately?

### Question 2

What happens here?

```kotlin
var user1: User? = User()

val user2 = user1

user1 = null
```

Can GC collect the object?

### Question 3

Why is this code dangerous?

```kotlin
object Manager {
    var activity: Activity? = null
}
```

### Question 4

Why do we clear Fragment binding inside `onDestroyView()` instead of `onDestroy()`?

### Question 5

What is the difference between an unreachable object and a memory leak?

---

## Part 1 Complete

You should now understand:

- What RAM is
- What heap memory is
- What objects and references are
- How Garbage Collection works
- What reachable and unreachable objects mean
- What memory leaks are
- Why Activities and Fragment bindings can leak
- How to prevent common Android memory leaks
