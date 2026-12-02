# Configuration Changes

## 1. What is it?
**Configuration Changes** is an important android fundamentals concept in Android development. Understand its contract, lifecycle, trade-offs, and how it fits into an app rather than memorising only a definition.

## 2. How does it work internally?
At runtime, the behaviour is governed by the Android platform, Kotlin/JVM runtime, and the relevant library implementation. Identify the owner of the work, the thread or coroutine context where it runs, the lifetime of the object, and how results or failures are delivered. These details explain most interview follow-ups.

Key points to be able to explain:
- **Ownership:** which component owns the object, state, or operation?
- **Lifetime:** when is it created, retained, and cleaned up?
- **Execution:** which thread, dispatcher, or platform process performs the work?
- **Failure path:** how are errors, cancellation, and unavailable resources handled?

## 3. When should you use it?
Use configuration changes when its responsibilities match the problem being solved. In a production app, keep UI work on the main thread, move blocking or expensive work off it, make lifecycle ownership explicit, and handle cancellation, errors, and configuration changes deliberately.

Typical Android examples include loading a screen from an API, retaining UI state across recreation, persisting user data, responding to system events, and keeping the interface responsive. Choose the simplest mechanism that satisfies the lifecycle and reliability requirements.

## 4. How do you implement it?
```kotlin
class DetailsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Restore transient UI state and initialise the screen.
    }

    override fun onStart() {
        super.onStart()
        // Screen becomes visible.
    }
}
```
Tie resources and observers to the correct lifecycle callback. Do not assume an Activity or process remains alive; persist important data and restore transient state through saved-state mechanisms.

## 5. Best practices and common mistakes
- Make lifecycle and ownership explicit; avoid leaking Activity, Fragment, View, or callback references.
- Avoid blocking the main thread. Use structured concurrency and cancel work when its owner is cleared.
- Handle loading, success, empty, and error states rather than assuming success.
- Prefer immutable data at module boundaries and expose read-only state where possible.
- Add tests for the behaviour and edge cases; do not test only the happy path.

## 6. Performance and edge cases
Consider repeated work, large data sets, memory retention, configuration changes, process death, cancellation, concurrent requests, and slow or unavailable networks. Measure performance rather than guessing. Document any trade-off introduced by the chosen implementation.

## 7. Interview questions and answers
**Q1. What problem does configuration changes solve?**  
It provides a defined way to handle the responsibility described above. Explain the problem first, then its lifecycle and trade-offs.

**Q2. What happens internally?**  
Describe the owner, execution context, state transitions, and cleanup. Tie the explanation to the Android/Kotlin runtime rather than giving only an API-level definition.

**Q3. What mistakes do developers commonly make?**  
Typical mistakes are incorrect lifecycle ownership, doing expensive work on the main thread, ignoring errors/cancellation, and using an abstraction without a clear need.

## 8. Advanced follow-up questions (3-year experience)
1. How would this behave during configuration change and process death?
2. What happens if two operations overlap or a previous operation is cancelled?
3. How would you test success, failure, and boundary conditions?
4. What are the performance and memory implications at scale?
5. What alternative would you choose under different product constraints, and why?

## 9. Quick revision
Be ready to define the concept, explain its internal lifecycle, show a Kotlin implementation, compare it with a related approach, and defend the trade-offs in a real application.
