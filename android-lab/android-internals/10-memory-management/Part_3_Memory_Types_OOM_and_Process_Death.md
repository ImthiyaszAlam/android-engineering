
# Part 3: Android Memory Types, OOM and Process Death

## 1. Understanding Android App Memory

When an Android application runs, it uses different types of memory.

Many developers think all application memory is Java/Kotlin heap memory.

That is incorrect.

An Android process can use memory for:

- Kotlin and Java objects
- Native code allocations
- Images and graphics
- Memory-mapped files
- Runtime and other process resources

Let's understand these categories.

### Main Memory Categories

```text
          Android App Process
                  |
       +----------+----------+
       |          |          |
       v          v          v
  Managed Heap  Native    Graphics
                Heap       Memory
       |
       v
  Kotlin/Java
    Objects

       +----------------+
       |                |
       v                v
   Mapped Memory   Other Process
                   Allocations
```

These are conceptual categories. Actual Android memory accounting can overlap, and implementation details vary by Android version and device.

---

## 2. Managed Heap Memory

Managed Heap is the memory used for Kotlin and Java objects managed by ART.

Examples:

- User objects
- Product objects
- Strings
- Lists
- Arrays
- ViewModels
- Many Android application objects

### Example

```kotlin
data class Product(
    val id: Int,
    val name: String,
    val price: Double
)

fun main() {

    val product = Product(
        id = 1,
        name = "Laptop",
        price = 50000.0
    )

}
```

When `Product()` is created, an object is generally allocated in the managed heap.

ART manages these objects and performs garbage collection.

### Important

The managed heap is not the only memory used by an Android application.

Even if your Kotlin objects are under control, your app can still experience memory pressure from native or graphics allocations.

---

## 3. Native Heap Memory

Android applications can also use native code written in C or C++.

Native code can allocate memory outside the managed Java/Kotlin heap.

This memory is commonly called Native Heap.

### Example

```cpp
int* numbers = new int[1000];
```

Here:

- `new` allocates memory for an integer array.
- The memory is allocated through native memory management.
- The allocation must be released appropriately.

```cpp
delete[] numbers;
```

If native allocations are not released when no longer needed, native memory usage can grow.

### Where Is Native Memory Used?

Examples include:

- C/C++ libraries
- Image processing libraries
- Media processing
- Game engines
- Native SDKs

### Important Interview Point

An Android application can experience memory pressure even when its managed heap looks healthy.

Why?

Because native allocations also consume process memory.

---

## 4. Graphics Memory

Android applications display images, animations, and UI elements.

These operations require graphics-related resources.

Examples:

- Bitmap pixel data
- GPU textures
- Rendering buffers
- Surface resources

### Understanding Bitmap Memory

A bitmap represents image pixel data.

Consider an image:

```text
Width  = 4000 pixels
Height = 3000 pixels
Format = ARGB_8888
```

ARGB_8888 generally requires approximately 4 bytes per pixel.

Calculation:

```text
4000 × 3000 × 4

= 48,000,000 bytes

≈ 45.8 MiB
```

That is a large amount of memory for one image.

If an application loads ten such images, the pixel data alone could require approximately:

```text
45.8 × 10 = 458 MiB
```

This is why image optimization matters.

### How to Reduce Image Memory Usage?

1. Load images at the size required by the UI.
2. Downsample large images.
3. Avoid loading unnecessary images.
4. Use Coil or Glide.
5. Avoid retaining bitmap references unnecessarily.
6. Keep caches bounded.

### Example: Jetpack Compose with Coil

```kotlin
AsyncImage(
    model = imageUrl,
    contentDescription = "Product image",
    modifier = Modifier.size(120.dp)
)
```

An image-loading library can manage fetching, decoding, resizing, and caching based on the request configuration.

### What Is Downsampling?

Downsampling means reducing an image's dimensions before or during decoding.

Suppose the original image is:

```text
4000 × 3000
```

But the UI only needs:

```text
400 × 300
```

The approximate pixel memory becomes:

```text
400 × 300 × 4

= 480,000 bytes

≈ 0.46 MiB
```

The smaller image uses roughly 100 times less pixel memory.

**Interview Point:**

Downsampling reduces bitmap memory by decoding an image closer to the size actually required by the UI.

---

## 5. Mapped Memory

Mapped memory allows a process to access file contents through a region of its virtual address space.

Instead of manually loading an entire file into a large byte array, a program can map the file and access its contents through a buffer.

### Example in Kotlin

```kotlin
val file = RandomAccessFile("data.txt", "r")

val channel = file.channel

val mappedBuffer = channel.map(
    FileChannel.MapMode.READ_ONLY,
    0,
    channel.size()
)
```

Here:

- A file is opened.
- A FileChannel is created.
- The file is mapped into memory.
- The application can read the mapped contents through the buffer.

### Why Is It Useful?

Mapped memory can be useful for:

- Accessing large files
- Efficient file reading
- Shared memory scenarios
- Avoiding some extra copying into application-managed arrays

### Important

Mapped memory does not mean the entire file is immediately loaded into physical RAM.

The operating system manages the mapping and brings file-backed pages into physical memory as needed.

---

## 6. Difference Between Memory Types

| Memory Type | Used For | Examples |
|---|---|---|
| Managed Heap | Kotlin/Java objects | User, Product, String, ArrayList |
| Native Heap | Native allocations | C/C++ memory |
| Graphics Memory | Rendering resources | Bitmaps, textures, buffers |
| Mapped Memory | File-backed or shared mappings | Memory-mapped files |

### Interview Question

Can an Android app experience OutOfMemoryError even if its managed heap usage is low?

**Answer:**

Yes.

An Android process uses more than managed heap memory.

Native allocations, graphics resources, and other process memory can contribute to memory pressure.

The exact failure mechanism depends on the allocation type and system limits.

---

## 7. What Is OutOfMemoryError (OOM)?

OutOfMemoryError means a memory allocation could not be satisfied.

In Android, it can happen when the application cannot allocate the required memory.

Example:

```kotlin
val users = ArrayList<User>()

while (true) {
    users.add(User())
}
```

What happens?

1. The loop creates User objects.
2. Each object is added to the list.
3. The list retains references to all those objects.
4. The objects remain reachable.
5. Memory usage keeps increasing.
6. Eventually, an allocation may fail.

This can result in:

```text
java.lang.OutOfMemoryError
```

### Common Causes of OOM

1. Loading very large images.
2. Retaining too many objects.
3. Memory leaks.
4. Creating very large arrays or collections.
5. Excessive native allocations.
6. Holding large data sets in memory.
7. Unbounded caches.

### How to Prevent OOM

| Problem | Solution |
|---|---|
| Large images | Downsample images |
| Too many objects | Release unnecessary references |
| Memory leaks | Use LeakCanary and fix retention paths |
| Large API responses | Use pagination |
| Unbounded cache | Use a bounded cache |
| Native allocations | Manage native resources correctly |
| Large collections | Avoid retaining unnecessary data |

---

## 8. What Is Memory Pressure?

Memory pressure happens when the system has limited available memory relative to the demands of running processes.

Android manages memory across multiple applications and system components.

When memory becomes scarce, the system may reclaim memory or terminate eligible processes.

### Example

Imagine your device is running:

- A video streaming app
- A browser
- A shopping app
- A messaging app
- A game

All these processes use RAM.

When the device experiences memory pressure, Android may need to reclaim memory.

One possible action is terminating background processes.

---

## 9. What Is lmkd?

lmkd stands for Low Memory Killer Daemon.

It is an Android system component that helps manage memory pressure by terminating processes when necessary.

It considers process importance and memory pressure.

### Which Processes Are More Vulnerable?

Cached and background processes are generally more vulnerable than foreground processes.

However, there is no simple fixed order that applies in every situation.

The system considers factors such as process importance and current memory pressure.

### Important

lmkd does not necessarily wait until an app has a Java heap OutOfMemoryError.

It helps the operating system manage overall memory pressure across processes.

---

## 10. What Is Android Process Death?

Process death means the Android system terminates an application's process.

This can happen due to:

- Memory pressure
- System resource management
- User force-stop
- Application crashes
- Other system or device events

When the process is terminated, its in-memory objects are gone.

### Example

Consider:

```kotlin
class CartManager {

    val cartItems = mutableListOf<String>()

}
```

Suppose the user adds products:

```kotlin
cartItems.add("Laptop")
cartItems.add("Phone")
```

The cart data exists in memory.

Now imagine Android terminates the application process.

When the application process is recreated, the previous `CartManager` instance and its in-memory list no longer exist.

The list is not automatically restored.

### Important

Process death is not the same as Activity destruction.

An Activity can be destroyed and recreated while the application process remains alive.

Process death terminates the entire application process.

---

## 11. How to Handle Process Death

Important data should not exist only in memory.

Persist data that must survive process death.

### Use Room

Room is useful for storing structured application data locally.

Example:

```kotlin
@Entity
data class CartItem(
    @PrimaryKey val id: Int,
    val name: String,
    val price: Double
)
```

A shopping cart that must survive process death can be stored in Room.

### Use DataStore

DataStore is useful for storing small persistent settings and preferences.

Examples:

- Theme selection
- User preferences
- Small configuration values

### Use SavedStateHandle

SavedStateHandle helps preserve small pieces of UI-related state across system-initiated process recreation.

Example:

```kotlin
class SearchViewModel(
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    var query: String
        get() = savedStateHandle["query"] ?: ""
        set(value) {
            savedStateHandle["query"] = value
        }

}
```

### Which One Should You Use?

| Requirement | Suitable Solution |
|---|---|
| Structured persistent data | Room |
| Small preferences | DataStore |
| Small UI state restoration | SavedStateHandle |
| Temporary screen state | ViewModel while process remains alive |

**Important:**

SavedStateHandle is not a replacement for a database.

It is intended for small state needed to restore UI after system-initiated recreation.

Do not depend on it as the only storage for important application data.

---

## 12. Activity Destruction vs Process Death

These two concepts are different.

### Activity Destruction

An Activity can be destroyed because of:

- Configuration changes
- User navigation
- Finishing the Activity

The application process may continue running.

### Process Death

The entire application process is terminated.

All its in-memory objects disappear.

### Comparison

| Activity Destruction | Process Death |
|---|---|
| Activity instance is destroyed | Entire application process is terminated |
| Other app objects may remain alive | All process memory is lost |
| Process can continue running | Process no longer exists |
| Activity may be recreated | Application process must be recreated |

### Interview Point

An Activity being destroyed does not necessarily mean the application process is destroyed.

---

## 13. Quick Revision

### Important Terms

| Term | Meaning |
|---|---|
| Managed Heap | Memory for Kotlin/Java objects managed by ART |
| Native Heap | Memory used by native allocations |
| Graphics Memory | Resources used for rendering and graphics |
| Mapped Memory | File-backed or shared memory mappings |
| OOM | Memory allocation failure |
| Memory Pressure | System memory availability becomes constrained |
| lmkd | Android component that helps terminate processes under memory pressure |
| Process Death | Termination of the application process |
| Room | Local structured data persistence |
| DataStore | Persistent settings and preferences |
| SavedStateHandle | Small UI state restoration |

### Remember These Seven Rules

1. Android apps use more than managed heap memory.
2. Native code can allocate memory outside the managed heap.
3. Large images can consume significant memory.
4. Downsampling reduces bitmap pixel memory.
5. OOM happens when an allocation cannot be satisfied.
6. Android can terminate background processes under memory pressure.
7. Important data must be persisted if it needs to survive process death.

---

## 14. Interview Questions and Answers

### Q1. What are the different types of memory used by Android applications?

The main conceptual categories are managed heap, native heap, graphics memory, and mapped memory.

They serve different purposes within the application process.

### Q2. What is managed heap memory?

It is the memory used for Kotlin and Java objects managed by ART.

### Q3. What is native heap memory?

It is memory allocated by native code, commonly C or C++.

It is managed separately from the Kotlin/Java object heap.

### Q4. Why can images consume so much memory?

Decoded images require memory for their pixel data.

For example, an ARGB_8888 bitmap generally uses approximately four bytes per pixel.

Large dimensions can therefore consume significant memory.

### Q5. What is downsampling?

Downsampling means decoding or reducing an image to smaller dimensions so it uses less pixel memory.

### Q6. What is OutOfMemoryError?

It is an error that occurs when a requested memory allocation cannot be satisfied.

### Q7. What is lmkd?

lmkd is the Low Memory Killer Daemon.

It helps Android respond to memory pressure by terminating eligible processes.

### Q8. What is process death?

Process death occurs when Android or another system action terminates the application's process.

All ordinary in-memory objects belonging to that process are lost.

### Q9. How do you preserve data after process death?

Use persistent storage such as Room or DataStore for important data.

Use SavedStateHandle for small UI state that should be restored after system-initiated recreation.

### Q10. What is the difference between Activity destruction and process death?

Activity destruction removes an Activity instance.

Process death terminates the entire application process and removes all its in-memory objects.

### Q11. Can an application experience memory pressure even when its managed heap usage is low?

Yes.

Native allocations, graphics resources, mapped memory, and other process resources also contribute to memory usage.

---

## 15. Practice Questions

### Question 1

What is the difference between managed heap and native heap?

### Question 2

Why can loading ten high-resolution images cause memory problems?

### Question 3

An application uses very little Java heap memory but still experiences memory pressure.

What could be the reason?

### Question 4

What is the purpose of downsampling?

### Question 5

What happens to Kotlin objects when Android terminates the application process?

### Question 6

What is the difference between Activity destruction and process death?

### Question 7

Which would you use to persist a shopping cart: Room or SavedStateHandle?

Explain why.

### Question 8

What does lmkd do?

---

## Part 3 Complete

You should now understand:

- Managed Heap
- Native Heap
- Graphics Memory
- Mapped Memory
- Bitmap memory calculation
- Image downsampling
- OutOfMemoryError
- Memory pressure
- lmkd
- Android process death
- Activity destruction vs process death
- Room, DataStore and SavedStateHandle
