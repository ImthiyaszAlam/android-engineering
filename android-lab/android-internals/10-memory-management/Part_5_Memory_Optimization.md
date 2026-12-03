
# Part 5: Android Memory Optimization

## 1. What Is Memory Optimization?

Memory optimization means reducing unnecessary memory usage while keeping an application responsive and reliable.

Imagine a shopping application displaying 100 products.

Each product has:

- Product details
- An image
- A price
- A description

If the application loads and retains everything unnecessarily, memory usage can increase.

Memory optimization helps us avoid that.

### Why Is Memory Optimization Important?

Poor memory management can cause:

- OutOfMemoryError
- Application crashes
- Slow UI performance
- Garbage Collection overhead
- Increased memory pressure
- Background process termination

### Main Memory Optimization Techniques

1. Use bounded caches.
2. Load images at the required size.
3. Use pagination for large data sets.
4. Avoid unnecessary object creation.
5. Release references when they are no longer needed.
6. Avoid unnecessary UI recompositions and allocations.
7. Profile memory usage regularly.

---

## 2. What Is Caching?

Caching means temporarily storing data so it can be accessed faster without repeating expensive operations.

For example, imagine a product listing screen.

The application loads product images from the network.

If the same images are requested again, a cache can help avoid downloading or decoding them again.

### Without Caching

```text
Open Product Screen
        |
        v
Download Image
        |
        v
Display Image

Open Screen Again
        |
        v
Download Image Again
```

### With Caching

```text
Open Product Screen
        |
        v
Check Cache
        |
    +---+---+
    |       |
  Found   Not Found
    |       |
    v       v
Display   Download
Image     Image
            |
            v
         Store in
          Cache
```

Caching improves performance, but an unlimited cache can consume too much memory.

That is why we need bounded caching.

---

## 3. What Is LruCache?

`LruCache` is a cache implementation that removes the least recently used entries when the cache exceeds its configured size.

LRU stands for Least Recently Used.

Let's understand it with an example.

Imagine a cache can store only three images.

Initially:

```text
Cache:

Image A
Image B
Image C
```

Now the application accesses Image A.

Image A becomes recently used.

Then the application adds Image D.

The cache is full, so it removes the least recently used entry.

```text
Before adding D:

A (Recently Used)
B
C (Least Recently Used)

After adding D:

A
D
B

C is removed.
```

The exact eviction order depends on the access history.

### Why Use LruCache?

- Prevents unlimited cache growth.
- Keeps frequently used items available.
- Removes less recently used entries automatically.
- Gives developers control over cache size.

### Kotlin Example

```kotlin
import android.graphics.Bitmap
import android.util.LruCache

class BitmapCache {

    private val cache = object : LruCache<String, Bitmap>(
        10 * 1024
    ) {

        override fun sizeOf(
            key: String,
            bitmap: Bitmap
        ): Int {
            return bitmap.allocationByteCount / 1024
        }

    }

    fun put(key: String, bitmap: Bitmap) {
        cache.put(key, bitmap)
    }

    fun get(key: String): Bitmap? {
        return cache.get(key)
    }

}
```

Here:

- The cache size is configured in KB.
- `sizeOf()` tells LruCache how much memory each bitmap consumes.
- `put()` adds an image.
- `get()` retrieves an image.
- LruCache evicts entries when its configured size is exceeded.

### Important

The cache limit is a policy for the entries managed by that cache. It is not a limit on the entire application's memory.

Also, removing a bitmap from the cache does not guarantee immediate memory reclamation if another reference still holds it.

---

## 4. Why WeakReference Is Not a Good Cache Strategy

In Part 2, we learned about WeakReference.

A weak reference does not prevent its object from being garbage collected.

Consider:

```kotlin
val weakBitmap = WeakReference(bitmap)
```

The bitmap may be collected when no strong references remain.

That means:

- You cannot control how long it stays available.
- The runtime may collect it even when you would prefer to reuse it.
- Cache behavior becomes unpredictable.

### Better Approach

Use a bounded cache such as `LruCache`.

It gives you control over:

- Cache capacity
- Entry insertion
- Entry retrieval
- Eviction policy

**Interview Point:**

WeakReference is not a reliable caching strategy because it does not guarantee object retention. A bounded cache provides more predictable memory usage.

---

## 5. Bitmap Optimization

Images are one of the common causes of high memory usage in Android applications.

Let's understand why.

An image file may be small on disk but require much more memory after decoding.

### Example

Suppose an image has:

```text
Width  = 4000 pixels
Height = 3000 pixels
Format = ARGB_8888
```

ARGB_8888 generally requires four bytes per pixel.

Calculation:

```text
4000 × 3000 × 4

= 48,000,000 bytes

≈ 45.8 MiB
```

The decoded image can consume approximately 45.8 MiB for pixel data.

### Technique 1: Downsampling

Downsampling means decoding an image at smaller dimensions.

Suppose the UI needs only:

```text
400 × 300 pixels
```

Then:

```text
400 × 300 × 4

= 480,000 bytes

≈ 0.46 MiB
```

This is approximately 100 times less pixel memory than the original dimensions.

### Technique 2: Use Image Loading Libraries

Use libraries such as:

- Coil
- Glide

They help manage:

- Image loading
- Image decoding
- Resizing
- Memory caching
- Request cancellation

Jetpack Compose example:

```kotlin
@Composable
fun ProductImage(imageUrl: String) {

    AsyncImage(
        model = imageUrl,
        contentDescription = "Product image",
        modifier = Modifier.size(120.dp)
    )

}
```

Use the library's request configuration when you need specific size, caching, or decoding behavior.

### Technique 3: Avoid Keeping Unnecessary Bitmap References

Problem:

```kotlin
object ImageManager {

    val images = mutableListOf<Bitmap>()

}
```

If images keep getting added and never removed, the list retains all those bitmaps.

Better:

- Keep only required images.
- Use a bounded cache.
- Remove entries when they are no longer useful.
- Avoid long-lived references to screen-specific images.

---

## 6. Pagination for Large Data Sets

Imagine an API returns 10,000 products.

Loading all products into memory at once is usually unnecessary.

Instead, use pagination.

Pagination means loading data in smaller chunks.

### Without Pagination

```text
API
 |
 v
10,000 Products
 |
 v
Load Everything
 |
 v
Large Memory Usage
```

### With Pagination

```text
Initial Request
      |
      v
Load 20 Products
      |
      v
Display Products
      |
      v
User Scrolls
      |
      v
Load Next 20
      |
      v
Display More
```

### Why Is Pagination Useful?

- Reduces the amount of data loaded at once.
- Reduces unnecessary object retention.
- Improves initial loading time.
- Makes large lists easier to manage.

### Android Paging Library

Android provides the Paging library for loading large data sets incrementally.

A common dependency is:

```kotlin
implementation("androidx.paging:paging-runtime:<version>")
```

For Jetpack Compose:

```kotlin
implementation("androidx.paging:paging-compose:<version>")
```

Use versions compatible with your project.

### Compose Example

```kotlin
@Composable
fun ProductList(
    products: LazyPagingItems<Product>
) {

    LazyColumn {

        items(
            count = products.itemCount
        ) { index ->

            val product = products[index]

            if (product != null) {
                Text(text = product.name)
            }

        }

    }

}
```

`LazyPagingItems` provides access to paged data.

The Paging library handles loading more data according to its configuration.

**Important:**

Pagination reduces how much data you need to load at once. It does not automatically guarantee low memory usage if your application keeps every loaded page or object indefinitely.

---

## 7. What Is Allocation Churn?

Allocation churn means creating and discarding many temporary objects in a short period.

For example:

```kotlin
fun calculateTotal(products: List<Product>) {

    for (product in products) {

        val result = product.price * 2

        println(result)

    }

}
```

This example is simple, but real applications may repeatedly create temporary:

- Strings
- Collections
- Data objects
- Arrays
- Intermediate results

When many temporary objects are created, the garbage collector may need to work more frequently.

### Example: Repeated String Creation

```kotlin
var result = ""

for (i in 1..1000) {

    result += i

}
```

Repeated string concatenation creates intermediate String objects because Strings are immutable.

A more suitable approach for building strings is:

```kotlin
val result = buildString {

    for (i in 1..1000) {
        append(i)
    }

}
```

### Why Does Allocation Churn Matter?

Excessive temporary allocations can:

- Increase GC activity.
- Add CPU overhead.
- Cause allocation-related UI jank.
- Increase memory pressure.

**Important:**

Not every allocation is bad.

Kotlin and Android applications naturally create objects.

The goal is to avoid unnecessary allocation in performance-sensitive code.

---

## 8. What Is GC Jank?

Jank means visible UI stuttering or missed frame deadlines.

For example, an animation should appear smooth.

But if the main thread cannot complete its work in time, frames may be delayed.

Garbage Collection can contribute to jank through CPU usage and pauses.

### Example

Imagine a screen that creates thousands of temporary objects while scrolling.

```text
User Scrolls
     |
     v
Many Temporary Objects
     |
     v
More GC Work
     |
     v
CPU / Pause Overhead
     |
     v
Frame Deadline Missed
     |
     v
UI Jank
```

Modern ART garbage collectors are designed to reduce application pauses, but GC still has CPU and memory-management costs.

### How to Reduce Allocation-Related Jank?

- Avoid unnecessary object creation in frequently executed code.
- Avoid expensive operations on the main thread.
- Reuse objects only when it makes sense.
- Avoid excessive temporary collections.
- Profile allocations instead of guessing.

---

## 9. What Is Object Pooling?

Object pooling means creating a group of reusable objects and taking objects from the pool when needed.

Instead of repeatedly creating and discarding objects, the application reuses existing instances.

### Simple Example

Imagine a game repeatedly creates objects for particles.

Without pooling:

```text
Create Object
     |
     v
Use Object
     |
     v
Discard Object
     |
     v
Create Another Object
```

With pooling:

```text
        Object Pool
       /     |     \
   Object A Object B Object C
       |
       v
     Reuse
       |
       v
     Return
       |
       v
   Object Pool
```

### Simple Kotlin Example

```kotlin
class UserBufferPool(
    private val maxSize: Int
) {

    private val pool = ArrayDeque<UserBuffer>()

    fun acquire(): UserBuffer {

        return if (pool.isEmpty()) {
            UserBuffer()
        } else {
            pool.removeFirst()
        }

    }

    fun release(buffer: UserBuffer) {

        if (pool.size < maxSize) {
            buffer.clear()
            pool.addLast(buffer)
        }

    }

}

class UserBuffer {

    fun clear() {
        // Reset reusable state
    }

}
```

This example illustrates the basic concept of a bounded pool.

### Advantages

- Can reduce repeated allocations.
- Can help in allocation-heavy workloads.
- May reduce GC work in specific scenarios.

### Disadvantages

- More complex code.
- Objects remain in memory while pooled.
- Incorrect cleanup can retain unnecessary data.
- Pooling can increase memory usage.

### Should We Pool Every Object?

No.

Modern ART is efficient at allocating many ordinary short-lived objects.

Object pooling should only be considered after profiling shows that repeated allocations are a real performance problem.

**Interview Point:**

Object pooling can reduce repeated allocations, but unnecessary pooling can increase memory usage and complexity. Profile before introducing it.

---

## 10. Memory Optimization in Jetpack Compose

Compose applications also need memory optimization.

Let's look at practical techniques.

### Technique 1: Use LazyColumn Instead of Column for Large Lists

Problem:

```kotlin
Column {

    products.forEach { product ->

        ProductItem(product)

    }

}
```

This creates composition content for every product.

For large lists, this can be expensive.

Better:

```kotlin
LazyColumn {

    items(
        items = products,
        key = { product -> product.id }
    ) { product ->

        ProductItem(product)

    }

}
```

LazyColumn composes and lays out items as needed instead of creating the entire list's UI at once.

### Technique 2: Use Stable Keys

```kotlin
LazyColumn {

    items(
        items = products,
        key = { it.id }
    ) { product ->

        ProductItem(product)

    }

}
```

Stable keys help Compose identify items across changes.

They improve state preservation and item identity.

### Technique 3: Avoid Unnecessary State Updates

Problem:

Repeatedly updating state with equivalent values can cause unnecessary work.

Prefer updating state only when the value actually changes.

### Technique 4: Use remember for Expensive Calculations

Consider:

```kotlin
@Composable
fun ProductScreen(products: List<Product>) {

    val total = products.sumOf {
        it.price
    }

    Text(text = "Total: $total")

}
```

The calculation runs when the composable executes.

If the calculation is expensive and its inputs have not changed, use `remember`:

```kotlin
@Composable
fun ProductScreen(products: List<Product>) {

    val total = remember(products) {
        products.sumOf { it.price }
    }

    Text(text = "Total: $total")

}
```

The calculation is reused while the `products` key remains unchanged.

### Technique 5: Avoid Unnecessary Large State Objects

Do not keep large data sets in UI state if the screen only needs a small portion.

Use appropriate data loading and paging strategies.

### Technique 6: Avoid Retaining Activity or View References in Long-Lived State

Do not put Activity or View references into long-lived ViewModels or singletons without a specific, safe lifecycle design.

A ViewModel should generally hold UI-related data and business state, not retain an Activity or its View hierarchy.

---

## 11. Memory Optimization Checklist

Before releasing an Android application, consider these points:

| Area | Optimization |
|---|---|
| Images | Downsample and resize |
| Caching | Use bounded caches |
| Lists | Use LazyColumn or LazyRow |
| Large API data | Use pagination |
| Temporary objects | Reduce unnecessary allocations |
| Fragment | Clear View binding in onDestroyView() |
| Listeners | Unregister when no longer needed |
| Native resources | Release them correctly |
| Compose | Avoid unnecessary state and calculations |
| Profiling | Investigate actual allocation and retention patterns |

---

## 12. Quick Revision

### Important Terms

| Term | Meaning |
|---|---|
| Caching | Temporarily storing data for reuse |
| LruCache | Cache that evicts least recently used entries |
| Downsampling | Decoding an image at smaller dimensions |
| Pagination | Loading data in smaller chunks |
| Allocation Churn | Frequent creation and disposal of temporary objects |
| GC Jank | UI stuttering that can be contributed to by GC activity |
| Object Pooling | Reusing objects instead of repeatedly creating them |
| LazyColumn | Compose component that lazily displays list items |

### Remember These Eight Rules

1. Cache size should be bounded.
2. WeakReference is not a reliable caching strategy.
3. Decode images near their required display size.
4. Use pagination for large data sets.
5. Avoid unnecessary temporary allocations.
6. Do not introduce object pooling without evidence.
7. Use LazyColumn for large Compose lists.
8. Profile before optimizing.

---

## 13. Interview Questions and Answers

### Q1. What is memory optimization?

Memory optimization means reducing unnecessary memory consumption while maintaining application performance and functionality.

### Q2. What is LruCache?

LruCache is a bounded cache that removes the least recently used entries when its configured capacity is exceeded.

### Q3. Why should we not use WeakReference as a cache?

Because a weakly referenced object can be collected whenever no strong references remain.

Its retention is unpredictable.

### Q4. Why do images consume so much memory?

Decoded image pixel data can require much more memory than the compressed image file.

Memory depends on dimensions and pixel format.

### Q5. What is downsampling?

Downsampling reduces the dimensions of an image during or before decoding so it consumes less pixel memory.

### Q6. What is pagination?

Pagination loads large data sets in smaller chunks instead of loading everything at once.

### Q7. What is allocation churn?

Allocation churn means frequently creating and discarding temporary objects.

It can increase garbage collection activity and CPU overhead.

### Q8. What is GC jank?

GC-related work can contribute to UI stuttering when memory management adds CPU overhead or pauses that interfere with frame deadlines.

### Q9. What is object pooling?

Object pooling means reusing previously created objects instead of repeatedly allocating new ones.

### Q10. Should we use object pooling everywhere?

No.

Modern ART handles ordinary object allocation efficiently.

Pooling can increase memory usage and complexity, so it should be used only when profiling justifies it.

### Q11. How do you optimize memory usage in Jetpack Compose?

Use LazyColumn for large lists, avoid unnecessary state updates and expensive recalculations, use remember when appropriate, and avoid retaining unnecessary objects.

### Q12. How would you optimize a product listing screen with thousands of products?

I would use pagination, LazyColumn or LazyVerticalGrid, appropriately sized images through Coil or Glide, bounded caching, and profiling to identify unnecessary allocations or retained objects.

---

## 14. Practice Questions

### Question 1

What is LruCache, and how does it decide which item to remove?

### Question 2

Why is WeakReference not a reliable caching solution?

### Question 3

Why should an application downsample large images?

### Question 4

What is the difference between caching and pagination?

### Question 5

What is allocation churn?

### Question 6

How can frequent object allocations affect UI performance?

### Question 7

What is object pooling, and what are its disadvantages?

### Question 8

Why is LazyColumn preferable to Column for large lists?

### Question 9

How would you optimize an Android product listing screen containing thousands of products and images?

### Question 10

Should you introduce object pooling whenever you notice frequent allocations?

Explain your answer.

---

## Part 5 Complete

You should now understand:

- Memory optimization
- Caching
- LruCache
- WeakReference vs bounded cache
- Bitmap optimization
- Downsampling
- Pagination
- Allocation churn
- GC-related jank
- Object pooling
- Jetpack Compose memory optimization
- Practical optimization techniques
