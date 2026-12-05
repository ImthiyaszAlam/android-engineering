// Practice file: Polymorphism
//
// What to practice:
// - Dynamic dispatch through a supertype variable
// - Overriding vs overloading
// - Extension functions are not dispatched dynamically

open class Animal {
    open fun sound(): String = "..."
}

class Dog : Animal() {
    override fun sound(): String = "Woof"
}

class Cat : Animal() {
    override fun sound(): String = "Meow"
}

// TASK 1 (Basic): Add a class Cow extending Animal and override sound() to return "Moo".

// TASK 2 (Intermediate): Create a list of Animal containing one Dog, one Cat and one Cow.
// Print each sound through the Animal type.

// TASK 3 (Intermediate): Add an extension fun Animal.describe(): String = "Animal says ${sound()}".
// Then add a subclass-specific extension fun Dog.describe(): String = "Dog says ..." .
// In main, call describe() on a variable typed as Animal that holds a Dog. Predict which one
// runs and check it by running the code.

// TASK 4 (Interview): Write a comment explaining the difference between overriding a member
// and overloading a function with a different parameter type.

fun main() {
    val animal: Animal = Dog()
    println(animal.sound())
}
