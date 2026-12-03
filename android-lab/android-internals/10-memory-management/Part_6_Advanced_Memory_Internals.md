
# Part 6: Advanced Android Memory Internals

## 1. How Android Memory Management Works Internally

So far, we have learned:

- Heap memory
- Objects and references
- Garbage Collection
- Memory leaks
- Native and graphics memory
- OutOfMemoryError
- Memory optimization

Now let's understand what happens internally when an Android application allocates memory.

Android uses ART (Android Runtime) to execute applications and manage managed memory.

ART is responsible for several runtime operations, including:

- Executing application code
- Managing object allocation
- Garbage Collection
- Runtime memory management

### High-Level Architecture

```text
          Android Application
                  |
                  v
             Kotlin / Java
                  |
                  v
          Android Runtime (ART)
                  |
          +-------+-------+
          |               |
          v               v
     Object Allocation  Garbage Collection
          |               |
          v               v
       Managed Heap   Reclaim Memory
```

**Important:** ART manages Kotlin/Java objects. Native allocations and graphics resources also contribute to application memory, but they are not all managed by the Java/Kotlin garbage collector.

---

## 2. What Is ART?

ART stands for Android Runtime.

It is the runtime environment used to execute Android applications.

When you write Kotlin code, it is compiled through the Android build toolchain into DEX bytecode.

ART executes that code.

### Basic Compilation Flow

```text
Kotlin Source Code
        |
        v
     Compiler
        |
        v
      DEX
     Bytecode
        |
        v
      ART
        |
        v
 Application Runs
```

ART uses runtime execution techniques such as:

- Interpretation
- Just-In-Time (JIT) compilation
- Ahead-Of-Time (AOT) compilation

The exact execution strategy depends on Android version, runtime configuration, and profile information.

### Why Is ART Important for Memory Management?

ART:

1. Allocates managed objects.
2. Tracks object references.
3. Performs garbage collection.
4. Reclaims memory occupied by unreachable objects.
5. Manages runtime heap behavior.

**Interview Point:**

ART is Android's runtime environment. It executes application code and manages managed-memory operations such as object allocation and garbage collection.

---

## 3. How Does Object Allocation Happen?

Consider:

```kotlin
class User {
    val name = "Alex"
}

fun main() {

    val user = User()

}
```

When this code executes:

1. The application requests a new User object.
2. ART allocates memory for the object in the managed heap.
3. The object is initialized.
4. The variable `user` receives a reference to the object.

### Simplified Internal Flow

```text
User()
  |
  v
Request Object Memory
  |
  v
ART Allocates Memory
  |
  v
Initialize Object
  |
  v
Return Reference
  |
  v
user References Object
```

### What Happens If There Is Not Enough Space?

The runtime may attempt memory-management operations, including garbage collection.

If the allocation still cannot be satisfied, an OutOfMemoryError may occur.

The exact behavior depends on the allocation, runtime state, and available memory.

---

## 4. What Is the Managed Heap?

The managed heap is the memory area used for managed objects.

Examples:

```kotlin
val name = "Alex"

val users = ArrayList<User>()

val user = User()
```

These are examples of objects or references involved in managed memory.

ART manages the lifecycle of these objects through garbage collection.

### Does the Heap Have Unlimited Memory?

No.

Android applications operate under memory constraints.

The available memory depends on factors such as:

- Device memory
- Android version
- Runtime configuration
- Application process memory usage
- System memory pressure

An application cannot assume that it can allocate unlimited objects.

---

## 5. What Is Heap Growth and Heap Limit?

The managed heap is not unlimited.

ART manages heap capacity and may allow the heap to grow as the application needs more memory.

However, the application is subject to runtime and device-specific memory constraints.

### Example

Imagine an application starts with a relatively small amount of heap memory.

It loads more data.

```text
Application Starts
        |
        v
Initial Heap
        |
        v
More Objects Allocated
        |
        v
Heap May Grow
        |
        v
Memory Pressure / Runtime Limits
        |
        v
GC or Allocation Failure
```

### Important

Do not assume every Android device has the same heap limit.

The available heap size and runtime behavior can vary.

Also, the managed heap limit is not the same thing as the total RAM available to the application process.

An application can consume native and graphics memory in addition to managed heap memory.

---

## 6. How Does Garbage Collection Work Internally?

In Part 1, we learned that GC identifies unreachable objects and reclaims their memory.

Now let's understand the basic internal idea.

### Step 1: Identify GC Roots

The garbage collector starts from GC Roots.

Examples include:

- Active thread references
- Static references
- JNI references
- Runtime-managed references

### Step 2: Follow References

The garbage collector follows references from those roots.

### Step 3: Identify Reachable Objects

Objects that can be reached from the roots are considered reachable.

### Step 4: Identify Unreachable Objects

Objects that cannot be reached are eligible for collection.

### Step 5: Reclaim Memory

The garbage collector reclaims memory occupied by collectible objects.

### Visual Representation

```text
              GC Root
                 |
                 v
              Object A
              /      \
             v        v
         Object B   Object C
             |
             v
         Object D


          Object E
             |
             v
         Object F
```

In this example:

- A, B, C, and D are reachable.
- E and F are not reachable from the GC Root.

Therefore, E and F are eligible for garbage collection.

**Important:** Eligibility does not mean immediate collection.

---

## 7. What Is Mark and Sweep?

Mark and Sweep is a garbage collection technique.

It has two main conceptual phases.

### Phase 1: Mark

The garbage collector identifies reachable objects.

It starts from GC Roots and marks objects it can reach.

```text
GC Root
   |
   v
 Object A  [Marked]
   |
   v
 Object B  [Marked]

 Object C  [Not Marked]
```

### Phase 2: Sweep

The collector reclaims memory occupied by objects that were not marked as reachable.

```text
Before Sweep:

Object A  [Marked]
Object B  [Marked]
Object C  [Unreachable]

After Sweep:

Object A
Object B

Object C's memory is reclaimed.
```

### Important

Mark and Sweep is a conceptual garbage collection approach.

Modern ART uses different collectors and implementation techniques depending on Android version and runtime configuration.

Do not assume every ART garbage collection cycle is a simple stop-the-world Mark and Sweep operation.

---

## 8. What Is Stop-the-World GC?

Stop-the-World means application threads are temporarily paused while the garbage collector performs certain operations.

Why?

Because the collector sometimes needs a consistent view of object references.

If application threads keep changing references during a particular operation, the collector must coordinate with them.

### Example

Imagine an application is running:

```text
Main Thread
     |
     v
Executing UI Code

Background Thread
     |
     v
Processing Data
```

During a stop-the-world phase:

```text
Main Thread       Paused

Background Thread Paused

Garbage Collector
       |
       v
 Performs Required Work
```

After the pause:

```text
Main Thread       Resumes

Background Thread Resumes
```

### Does Android Pause the App for Every GC?

No.

Modern ART collectors are designed to perform much of their work concurrently with application execution.

Some operations can still require short pauses.

### Why Does It Matter?

Long pauses or excessive GC-related CPU work can affect responsiveness.

If important work misses a frame deadline, the user may notice UI jank.

---

## 9. What Is Concurrent Garbage Collection?

Concurrent Garbage Collection means the garbage collector performs some of its work while application threads continue running.

This reduces the amount of time application threads need to remain paused.

### Comparison

| Stop-the-World Work | Concurrent Work |
|---|---|
| Application threads are temporarily paused | Application threads can continue executing |
| Used for operations that require coordination | GC work overlaps with application execution |
| Long pauses can affect responsiveness | Helps reduce pause time |

Modern ART garbage collectors use concurrent techniques to reduce application interruption.

However, concurrent collection still consumes CPU resources and can affect performance.

---

## 10. What Is Generational Garbage Collection?

The generational hypothesis is based on a common observation:

Many objects are short-lived, while fewer objects survive for a long time.

For example:

```kotlin
fun calculateTotal(products: List<Product>) {

    val temporaryResult = products.sumOf {
        it.price
    }

}
```

The temporary result is only needed during the function's execution.

Other objects, such as application-level data, may remain alive much longer.

### Conceptual Generations

```text
        Newly Created Objects
                 |
                 v
           Young Objects
                 |
          +------+------+
          |             |
          v             v
     Collected      Survive GC
                        |
                        v
                  Older Objects
```

Generational garbage collection uses the idea that young objects are more likely to become unreachable quickly.

It can focus collection work on areas where short-lived objects are concentrated.

### Why Is This Useful?

It can improve collection efficiency because the runtime does not always need to treat all objects as equally likely to be garbage.

### Important

Generational collection is an implementation strategy, not a guarantee that every object moves through fixed generations in the same way on every Android version.

---

## 11. What Is Heap Compaction?

Heap compaction is a process that reorganizes objects in memory to reduce fragmentation.

### What Is Fragmentation?

Imagine free memory exists in several small gaps.

```text
+---------+------+---------+------+---------+
| Object A| Free | Object B| Free | Object C|
+---------+------+---------+------+---------+
```

There may be enough total free memory, but it may not be arranged in one suitable contiguous region for a particular allocation.

This is a simplified illustration of fragmentation.

### After Compaction

A collector that supports moving or compacting objects can reorganize memory:

```text
+---------+---------+---------+--------------+
| Object A| Object B| Object C|    Free      |
+---------+---------+---------+--------------+
```

Now free space is more consolidated.

### Why Is It Useful?

- Reduces fragmentation.
- Can make heap space more usable.
- Helps manage memory layout.

### Important

Not every garbage collection cycle performs compaction.

Moving objects requires updating references and coordinating with the runtime.

The exact behavior depends on the collector and Android version.

---

## 12. What Is Memory Fragmentation?

Memory fragmentation means free memory is split into separate regions rather than being available in one suitable contiguous block.

There are two common conceptual types:

### Internal Fragmentation

Memory is allocated in a block that is larger than the actual requested data.

The unused portion inside the allocated block is wasted.

### External Fragmentation

Free memory exists, but it is divided into smaller separated regions.

### Simple Comparison

```text
Internal Fragmentation:

+-----------------------+
| Allocated Block       |
| Used Data | Unused    |
+-----------------------+


External Fragmentation:

+------+-----+------+-----+------+
| Used |Free | Used |Free | Used |
+------+-----+------+-----+------+
```

### Why Does It Matter?

Fragmentation can make memory allocation less efficient.

However, modern runtime memory management uses allocation and collection strategies to manage fragmentation.

Do not assume every OutOfMemoryError is caused by fragmentation.

---

## 13. What Are RSS, PSS and USS?

These terms are used when analyzing process memory.

They are especially useful when investigating total Android application memory usage.

### RSS: Resident Set Size

RSS represents the amount of a process's memory currently resident in physical RAM.

It can include:

- Private resident pages
- Shared resident pages

Shared pages are counted in the RSS of each process that maps them.

Therefore, adding RSS values across processes can count shared memory multiple times.

### PSS: Proportional Set Size

PSS includes private resident memory and a proportional share of shared resident memory.

For example:

Imagine two processes share a 10 MB memory region equally.

Each process receives approximately:

```text
10 MB / 2 = 5 MB
```

of that shared region in its PSS.

### USS: Unique Set Size

USS represents memory unique to a process.

It generally includes private resident pages that are not shared with other processes.

### Comparison

| Metric | Meaning |
|---|---|
| RSS | All resident pages mapped by the process, including shared pages |
| PSS | Private resident pages plus proportional share of shared pages |
| USS | Private resident pages unique to the process |

### Simple Example

Imagine:

```text
Private Memory = 20 MB
Shared Memory  = 10 MB

Two processes share the 10 MB equally.
```

Process A:

```text
RSS = 30 MB
PSS = 25 MB
USS = 20 MB
```

Process B:

```text
RSS = 30 MB
PSS = 25 MB
USS = 20 MB
```

These are simplified example values.

### Why Is PSS Useful?

PSS helps estimate how much physical memory should be attributed to a process when shared memory is involved.

Android memory tools commonly use proportional accounting when reporting process memory.

---

## 14. What Is the Zygote Process?

Zygote is an Android system process involved in starting application processes.

It preloads commonly used classes and resources.

When Android needs to start an application process, it can create that process from Zygote using a fork-based mechanism.

### Simplified Process

```text
       Zygote Process
              |
              v
        Fork Process
              |
       +------+------+
       |             |
       v             v
    App A          App B
```

Applications can initially share some memory pages inherited from Zygote.

### Why Is This Useful?

- Reduces application startup overhead.
- Allows sharing of preloaded memory pages.
- Avoids independently loading some common resources into every process.

### Important

Sharing does not mean every application has exactly the same memory usage.

As processes run and modify memory, private memory usage can change.

---

## 15. What Is Copy-on-Write (COW)?

Copy-on-Write is a memory optimization technique.

It allows processes to share memory pages until one of them needs to modify a shared page.

Instead of immediately copying every page, the operating system can initially share it.

### Example

Imagine two processes share the same memory page.

```text
Process A       Process B
    |               |
    +-------+-------+
            |
            v
       Shared Page
```

Now Process A modifies that page.

The operating system creates a private copy for Process A.

```text
Process A              Process B
    |                      |
    v                      v
 Private Copy          Shared Page
```

Process B continues using the original page.

### Why Is COW Useful in Android?

Android application processes created from Zygote can share inherited pages.

Copy-on-Write helps avoid copying all those pages immediately.

This saves memory when pages remain unchanged.

---

## 16. Managed Heap vs Total Process Memory

This is an important interview concept.

Developers sometimes look only at Java/Kotlin heap usage and assume that it represents the application's complete memory usage.

That is incorrect.

### Example

Imagine an application has:

```text
Managed Heap       = 80 MB
Native Allocations = 30 MB
Graphics Resources = 40 MB
Other Memory       = 20 MB
```

The application's overall memory footprint is not simply 80 MB.

Other memory categories also contribute.

### Why Does This Matter?

Suppose:

- Managed heap usage is stable.
- The application loads many images.
- Native or graphics memory increases.
- Total process memory increases.

Looking only at the managed heap would not explain the entire problem.

### Interview Answer

Managed heap usage represents only part of application memory.

An Android process also uses native allocations, graphics resources, mapped pages, and other resources.

Therefore, developers should investigate total process memory instead of relying only on managed heap measurements.

---

## 17. How to Inspect Memory Internals in Android

Android provides several tools for memory investigation.

### Android Studio Memory Profiler

Useful for:

- Monitoring memory usage.
- Inspecting managed heap objects.
- Recording allocations.
- Capturing heap dumps.
- Investigating retained objects.

### LeakCanary

Useful for:

- Detecting potential memory leaks.
- Inspecting retained Activities and Fragments.
- Understanding reference paths.

### Android Debugging Commands

For example:

```bash
adb shell dumpsys meminfo <package_name>
```

This command displays memory information for the specified process or package.

It can provide information about:

- Total memory usage
- Managed heap
- Native heap
- Graphics-related memory categories
- Other process memory statistics

The exact output and categories depend on the Android version.

### Why Use dumpsys meminfo?

It helps investigate memory usage beyond the managed heap.

For example, if Android Studio's managed heap view looks healthy but the process consumes a lot of memory, `dumpsys meminfo` can provide additional clues.

---

## 18. Complete Memory Management Flow

Let's connect everything we learned.

```text
          Android App Starts
                  |
                  v
             ART Executes
             App Code
                  |
                  v
          Objects Allocated
                  |
                  v
            Managed Heap
                  |
                  v
          References Created
                  |
                  v
           Objects Used
                  |
                  v
         Some References Lost
                  |
                  v
        Objects Become Unreachable
                  |
                  v
          Garbage Collection
                  |
                  v
          Memory Reclaimed
```

Meanwhile, the application can also allocate:

```text
Native Memory
Graphics Resources
Mapped Memory
```

All these contribute to overall process memory usage.

When memory pressure becomes high, Android may terminate eligible application processes.

---

## 19. Quick Revision

### Important Terms

| Term | Meaning |
|---|---|
| ART | Android Runtime |
| DEX | Dalvik Executable bytecode format used by Android |
| Managed Heap | Memory for managed objects |
| GC Roots | Starting points for reachability analysis |
| Mark and Sweep | Conceptual garbage collection technique |
| Stop-the-World | Temporary pause of application threads for GC work |
| Concurrent GC | GC work that overlaps with application execution |
| Generational GC | GC strategy based on object lifetime patterns |
| Compaction | Reorganizing objects to reduce fragmentation |
| Fragmentation | Free memory divided into less useful regions |
| RSS | Resident Set Size |
| PSS | Proportional Set Size |
| USS | Unique Set Size |
| Zygote | Android process used to start application processes |
| Copy-on-Write | Sharing memory pages until modification requires a private copy |

### Remember These Ten Rules

1. ART executes Android application code and manages managed memory.
2. Objects are allocated in the managed heap.
3. GC uses reachability to identify collectible objects.
4. Mark and Sweep is a conceptual GC approach.
5. Modern ART uses concurrent techniques to reduce application pauses.
6. Generational GC takes advantage of object lifetime patterns.
7. Compaction can help reduce fragmentation.
8. RSS includes shared resident pages in full.
9. PSS proportionally accounts for shared resident pages.
10. Managed heap usage is not the same as total process memory.

---

## 20. Interview Questions and Answers

### Q1. What is ART?

ART stands for Android Runtime.

It executes Android application code and manages runtime operations such as managed object allocation and garbage collection.

### Q2. How does ART allocate objects?

When application code creates an object, ART allocates memory for that object in the managed heap, initializes it, and returns a reference.

### Q3. What is Mark and Sweep?

Mark and Sweep is a conceptual garbage collection technique.

The collector marks reachable objects and reclaims memory occupied by unmarked objects.

### Q4. What is Stop-the-World GC?

It is a garbage collection phase during which application threads are temporarily paused so the collector can perform operations that require coordination.

### Q5. What is Concurrent GC?

Concurrent GC performs some garbage collection work while application threads continue executing.

This helps reduce application interruption.

### Q6. What is Generational GC?

Generational GC uses the observation that many objects are short-lived.

It separates objects based on their lifetime or age-related characteristics to improve collection efficiency.

### Q7. What is heap compaction?

Heap compaction reorganizes objects in memory to reduce fragmentation and make free space more usable.

### Q8. What is memory fragmentation?

Fragmentation occurs when free memory is divided into smaller regions instead of being available in a suitable contiguous region.

### Q9. What is the difference between RSS and PSS?

RSS counts all resident pages mapped by a process, including shared pages.

PSS includes private resident pages and a proportional share of shared resident pages.

### Q10. What is USS?

USS represents memory uniquely owned by a process, generally its private resident pages.

### Q11. What is Zygote?

Zygote is an Android system process that preloads common classes and resources and is used to start application processes.

### Q12. What is Copy-on-Write?

Copy-on-Write allows processes to share memory pages until a process modifies a shared page.

A private copy is then created for the modifying process.

### Q13. Can managed heap usage be low while total process memory is high?

Yes.

Native allocations, graphics resources, mapped pages, and other process memory can increase total memory usage independently of managed heap usage.

### Q14. How would you inspect total application memory usage?

I would use Android Studio Memory Profiler for managed heap analysis and tools such as `adb shell dumpsys meminfo` for broader process memory information.

### Q15. Why does Android use Zygote?

Zygote preloads common classes and resources and allows application processes to start efficiently while sharing inherited memory pages where possible.

---

## 21. Practice Questions

### Question 1

What is ART, and what role does it play in memory management?

### Question 2

Explain how an object is allocated in the managed heap.

### Question 3

What are the Mark and Sweep phases?

### Question 4

What is the difference between Stop-the-World and Concurrent GC?

### Question 5

Why is Generational GC useful?

### Question 6

What is heap compaction?

### Question 7

Explain internal and external fragmentation.

### Question 8

What is the difference between RSS, PSS, and USS?

### Question 9

What is Zygote, and why does Android use it?

### Question 10

Explain Copy-on-Write with an example.

### Question 11

Why is managed heap usage not equal to total application memory?

### Question 12

Which Android tools would you use to investigate high process memory usage?

---

## Part 6 Complete

You should now understand:

- ART internals
- Object allocation
- Managed heap behavior
- Heap growth and limits
- Garbage Collection internals
- Mark and Sweep
- Stop-the-World GC
- Concurrent GC
- Generational GC
- Heap compaction
- Memory fragmentation
- RSS, PSS and USS
- Zygote
- Copy-on-Write
- Total process memory
- Android memory debugging commands
