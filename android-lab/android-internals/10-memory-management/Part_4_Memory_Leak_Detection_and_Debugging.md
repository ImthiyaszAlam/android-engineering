
# Part 4: Memory Leak Detection and Debugging

## 1. Why Do We Need Memory Leak Detection?

In the previous parts, we learned:

- What memory leaks are.
- How objects remain reachable.
- How references prevent garbage collection.
- How memory usage can increase.
- How memory problems affect Android applications.

Now let's learn how Android developers identify and debug memory leaks.

Imagine this situation:

You open a Profile screen.

You navigate back.

You open the Profile screen again.

You navigate back again.

After repeating this process several times, your application starts consuming more memory.

Why?

One possibility is that old Profile screens are still being retained in memory.

We need tools to investigate this.

The two important tools are:

1. LeakCanary
2. Android Studio Memory Profiler

---

## 2. What Is LeakCanary?

LeakCanary is an Android library used to detect memory leaks.

It automatically watches certain objects that are expected to become eligible for garbage collection.

For example:

- Destroyed Activities
- Destroyed Fragments
- Destroyed Fragment Views

If an object remains retained unexpectedly, LeakCanary can analyze the reference path and generate a leak trace.

### How Does LeakCanary Work?

Let's understand the basic process.

```text
Activity is Destroyed
         |
         v
LeakCanary Watches It
         |
         v
GC Gets an Opportunity
         |
         v
Is Object Still Retained?
         |
      +--+--+
      |     |
     No    Yes
      |     |
      v     v
   No Leak  Analyze
            References
               |
               v
           Leak Trace
```

### Step-by-Step Explanation

1. An Activity is destroyed.
2. LeakCanary watches the Activity.
3. It gives garbage collection an opportunity to reclaim the object.
4. It checks whether the Activity is still retained.
5. If it remains retained unexpectedly, LeakCanary analyzes why.
6. It can produce a leak trace showing the reference path.

### Important

LeakCanary detects potential leaks.

A retained object is not automatically proof of a bug.

Developers must inspect the reference path and determine whether the retention is actually unwanted.

---

## 3. How to Add LeakCanary to an Android Project

Add the dependency to your app-level Gradle file.

```kotlin
dependencies {

    debugImplementation(
        "com.squareup.leakcanary:leakcanary-android:2.14"
    )

}
```

The version is an example. Use a current compatible release.

### Why debugImplementation?

We generally need leak detection during development and debugging.

`debugImplementation` includes the dependency in debug builds rather than production release builds.

### How to Use It?

After adding the dependency:

1. Run the application using a debug build.
2. Open different screens.
3. Navigate back and forth.
4. Destroy Activities or Fragment Views.
5. Reproduce the suspected leak.
6. Wait for LeakCanary to analyze retained objects.
7. Inspect the leak trace.

LeakCanary provides notifications and a UI for inspecting detected leaks.

---

## 4. Understanding a Leak Trace

A leak trace explains how an object remains reachable.

Consider this example:

```text
GC Root: System class
       |
       v
   MyManager
       |
       v
   activity
       |
       v
  MainActivity
       |
       v
   DecorView
       |
       v
   TextView
```

Let's understand it.

### Step 1: GC Root

The garbage collector starts reachability analysis from a GC Root.

### Step 2: MyManager

A singleton object is reachable.

### Step 3: Activity Reference

The singleton stores a reference to an Activity.

### Step 4: MainActivity

The Activity remains reachable through the singleton.

### Step 5: View Hierarchy

The Activity retains its View hierarchy.

### What Is the Actual Problem?

The Activity was already destroyed, but the singleton still references it.

Therefore, the Activity and its associated UI objects may remain in memory.

### How to Fix It?

Avoid storing Activity references in long-lived singletons.

Remove unwanted references and verify that the old Activity can be collected.

**Interview Point:**

A LeakCanary leak trace helps developers identify the reference path that prevents an object from being garbage collected.

---

## 5. What Is Android Studio Memory Profiler?

Android Studio Memory Profiler is a tool used to inspect an application's memory usage.

It helps developers understand:

- How much memory the app is using.
- When memory allocations happen.
- Whether memory usage keeps increasing.
- Which objects are allocated.
- Which objects remain in the heap.

### How to Open Memory Profiler

1. Run your application.
2. Open Android Studio.
3. Go to View → Tool Windows → Profiler.
4. Select your running application process.
5. Open the Memory profiler.

You can inspect the memory graph and perform memory analysis.

### What Can You Observe?

For example:

```text
Memory Usage

  ^
  |
  |                     /
  |                  /
  |              /
  |          /
  |      /
  |_____/
  |
  +------------------------> Time
```

If memory usage keeps increasing, investigate what is being retained.

However, increasing memory usage alone does not prove a memory leak.

The application may be allocating objects normally or filling a cache.

---

## 6. What Is a Heap Dump?

A heap dump is a snapshot of objects in the managed heap at a particular moment.

It helps developers inspect:

- Which objects exist.
- How many instances exist.
- How much memory objects occupy.
- Which objects reference other objects.
- Why certain objects remain reachable.

### Example

Imagine you open ProfileActivity five times.

You expect old Activity instances to become collectible after destruction.

But the heap dump shows:

```text
MainActivity
ProfileActivity
ProfileActivity
ProfileActivity
ProfileActivity
ProfileActivity
```

There are several retained ProfileActivity instances.

This could indicate a memory leak.

You should inspect their reference paths to understand why they remain reachable.

### How to Capture a Heap Dump

1. Run your application.
2. Open Android Studio Profiler.
3. Select the Memory profiler.
4. Trigger the suspected memory issue.
5. Capture a heap dump.
6. Inspect the objects and references.

### Practical Debugging Tip

Capture heap dumps at different stages.

For example:

```text
Heap Dump 1
Open Profile Screen
Navigate Back
Open Profile Screen
Navigate Back
Open Profile Screen
Navigate Back
Heap Dump 2
```

Compare the dumps.

If destroyed Activity instances continue accumulating, inspect their retaining references.

---

## 7. Shallow Size vs Retained Size

These are important concepts when analyzing heap dumps.

### Shallow Size

Shallow size is the memory occupied by an object itself.

It does not include the memory of other objects referenced by it.

Example:

```kotlin
class User {

    val name = "Alex"

    val products = ArrayList<Product>()

}

class Product {

    val title = "Laptop"

}
```

The User object references a list.

The list references Product objects.

```text
User
 |
 +------> name
 |
 +------> ArrayList
             |
             +------> Product 1
             |
             +------> Product 2
```

The shallow size of User only represents the memory occupied by the User object itself.

It does not include the list or Product objects.

### Retained Size

Retained size represents the memory that would become reclaimable if an object were removed, including objects exclusively retained through it.

Example:

```text
User
 |
 v
ArrayList
 |
 +-----> Product 1
 |
 +-----> Product 2
```

If these objects are reachable only through User, removing User may make the entire object graph reclaimable.

Illustrative values:

```text
User Shallow Size = 40 bytes

ArrayList + Products = 10 KB

User Retained Size ≈ 10 KB
```

These numbers are examples, not actual JVM object sizes.

### Comparison

| Shallow Size | Retained Size |
|---|---|
| Memory occupied by the object itself | Memory that becomes reclaimable when the object and its exclusively retained objects are removed |
| Does not include referenced objects | Includes exclusively retained objects |
| Usually smaller | Can be much larger |

**Interview Point:**

Shallow size measures the object itself. Retained size estimates the memory that would become reclaimable if the object were removed.

---

## 8. What Is a Dominator?

A dominator is an object that every path from a GC Root to another object must pass through.

Let's understand with an example.

```text
        GC Root
           |
           v
        Manager
           |
           v
        Activity
           |
           v
          View
           |
           v
        TextView
```

In this example, every path from the GC Root to the View and TextView passes through Activity.

Therefore, Activity dominates those objects.

### Why Is Dominator Important?

It helps developers understand which objects retain other objects.

If a destroyed Activity is retaining a large View hierarchy, its retained size can help estimate how much memory may become reclaimable when the leak is fixed.

### Interview Point

A dominator is an object that lies on every path from a GC Root to another object.

---

## 9. Practical Example: Fragment Binding Memory Leak

This is a common Android interview topic.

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

What is the problem?

The Fragment holds a reference to its binding.

The binding holds references to the View hierarchy.

When the Fragment's View is destroyed, the Fragment may still remain alive.

If binding is not cleared, the old View hierarchy remains reachable.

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

Because the View lifecycle ends before the Fragment lifecycle necessarily ends.

The binding should be released when the View is destroyed.

---

## 10. Practical Memory Leak Debugging Scenario

Imagine you are working on a production Android application.

The Profile screen has a memory leak.

How would you investigate it?

### Step 1: Reproduce the Problem

Open Profile screen.

Navigate back.

Open it again.

Repeat the process.

### Step 2: Observe Memory Usage

Open Android Studio Memory Profiler.

Check whether memory usage keeps increasing.

Remember: increasing memory usage alone does not prove a leak.

### Step 3: Use LeakCanary

Check whether destroyed Profile screens are being retained.

### Step 4: Inspect Leak Trace

Look for the reference path.

For example:

```text
GC Root
   |
   v
SingletonManager
   |
   v
ProfileActivity
   |
   v
View Hierarchy
```

This suggests the singleton is retaining the Activity.

### Step 5: Find the Cause

Inspect:

- Singleton references
- Fragment binding
- Listeners
- Callbacks
- Long-running tasks
- Static references
- Unreleased resources

### Step 6: Fix the Issue

Remove the unwanted reference or release it at the correct lifecycle point.

### Step 7: Verify the Fix

Repeat the same navigation steps.

Check LeakCanary again.

Capture another heap dump if needed.

The old Activity instances should no longer accumulate.

### Interview Answer

If asked how you debug a memory leak:

"I first reproduce the issue and observe memory usage through Android Studio Memory Profiler. Then I use LeakCanary to identify retained objects and inspect the leak trace. I find the unwanted reference, fix its lifecycle or cleanup logic, and repeat the same scenario to verify that the leak is resolved."

---

## 11. Quick Revision

### Important Terms

| Term | Meaning |
|---|---|
| LeakCanary | Library for detecting potential memory leaks |
| Memory Profiler | Android Studio tool for inspecting memory usage |
| Heap Dump | Snapshot of managed heap objects |
| Shallow Size | Memory occupied by an object itself |
| Retained Size | Memory that becomes reclaimable when an object and its exclusively retained objects are removed |
| Dominator | Object that every path from a GC Root to another object must pass through |
| Leak Trace | Reference path showing why an object remains retained |

### Remember These Seven Rules

1. LeakCanary helps detect potential memory leaks.
2. Memory Profiler helps inspect memory usage and allocations.
3. Heap dumps provide snapshots of managed heap objects.
4. Shallow size measures the object itself.
5. Retained size estimates reclaimable memory.
6. Dominators help identify objects retaining other objects.
7. Always verify a suspected leak after fixing it.

---

## 12. Interview Questions and Answers

### Q1. What is LeakCanary?

LeakCanary is an Android library that detects potential memory leaks by monitoring objects expected to become collectible.

It can generate leak traces showing why objects remain retained.

### Q2. What is Android Studio Memory Profiler?

It is a development tool used to inspect application memory usage, allocations, and heap dumps.

### Q3. What is a heap dump?

A heap dump is a snapshot of objects in the managed heap at a particular moment.

It helps developers inspect objects and their references.

### Q4. What is shallow size?

Shallow size is the memory occupied by an object itself, excluding the memory of objects it references.

### Q5. What is retained size?

Retained size estimates the memory that becomes reclaimable when an object and the objects exclusively retained through it are removed.

### Q6. What is a dominator?

A dominator is an object that every path from a GC Root to another object must pass through.

### Q7. Does increasing memory usage always mean a memory leak?

No.

Memory usage can increase because of normal object allocation, caching, or other application operations.

A leak investigation requires checking whether unnecessary objects remain retained.

### Q8. How do you detect an Activity memory leak?

Use LeakCanary to monitor destroyed Activities.

Inspect the leak trace to identify the reference retaining the Activity.

Use Android Studio Memory Profiler and heap dumps for deeper analysis.

### Q9. Why should Fragment binding be cleared in onDestroyView()?

Because a Fragment can outlive its View.

If binding remains referenced, it can retain the destroyed View hierarchy.

### Q10. How do you verify that a memory leak is fixed?

Reproduce the same scenario after applying the fix.

Check LeakCanary and compare memory behavior or heap dumps.

Confirm that destroyed objects are no longer being retained unexpectedly.

---

## 13. Practice Questions

### Question 1

What is the purpose of LeakCanary?

### Question 2

What information does a heap dump provide?

### Question 3

What is the difference between shallow size and retained size?

### Question 4

What is a dominator?

### Question 5

Why does a Fragment binding cause a potential memory leak?

### Question 6

Does increasing memory usage always indicate a memory leak?

### Question 7

You open and close ProfileActivity five times.

Afterward, the heap dump shows five retained ProfileActivity instances.

What would you investigate?

### Question 8

How would you explain your memory leak debugging process in an Android interview?

---

## Part 4 Complete

You should now understand:

- LeakCanary
- Android Studio Memory Profiler
- Leak traces
- Heap dumps
- Shallow size
- Retained size
- Dominators
- Fragment binding leaks
- Practical memory leak debugging
- How to verify a memory leak fix
