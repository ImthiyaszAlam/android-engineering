// Practice file: Classes and Constructors
//
// What to practice:
// - Primary constructor with val and var properties
// - Parameters that are not properties
// - Secondary constructors delegating with : this(...)
// - Default parameter values as an alternative to many constructors

class Person(val name: String, var age: Int) {
    // TASK 1 (Basic): Add a secondary constructor that takes only a name.
    // It should set age to 0 by delegating to the primary constructor.
    // Hint: no hints here, use the concept file.
}

class Product(val title: String, val price: Double) {
    // TASK 2 (Intermediate): Add a secondary constructor that takes only a title
    // and sets price to 0.0.
}

class Config(val host: String, val port: Int = 8080, val secure: Boolean = false)
// TASK 3 (Intermediate): Without adding any constructors, create a Config with
// only a host, and another with host and secure = true. Print both in main.

// TASK 4 (Interview): Create a class User with a private primary constructor and a
// companion object function create(name: String) that returns the User.
// Explain why callers cannot use User(...) directly.

fun main() {
    // Write code in main that creates Person, Product and Config objects and prints their fields.
    val p = Person("Asha", 30)
    println("${p.name} is ${p.age}")
}
