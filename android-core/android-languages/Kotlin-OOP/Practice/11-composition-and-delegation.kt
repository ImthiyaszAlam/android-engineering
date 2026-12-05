// Practice file: Composition and Delegation
//
// What to practice:
// - Building a class from other objects
// - Class delegation with by
// - Overriding a delegated member

interface Logger {
    fun log(message: String)
}

class ConsoleLogger : Logger {
    override fun log(message: String) = println("console: $message")
}

class Service(logger: Logger) : Logger by logger

// TASK 1 (Basic): Create a Service with a ConsoleLogger and call log("started").

// TASK 2 (Intermediate): Create class PrefixedLogger(private val inner: Logger) : Logger
// that adds "[app] " before every message and forwards to inner.
// Do not use by delegation; write it manually.

// TASK 3 (Intermediate): Create class QuietService(logger: Logger) : Logger by logger
// that overrides log() so that it prints nothing.

// TASK 4 (Interview): Explain why composition would be preferred over inheritance for a
// Service that needs logging behaviour from several different logger types.

fun main() {
    val service = Service(ConsoleLogger())
    service.log("started")
}
