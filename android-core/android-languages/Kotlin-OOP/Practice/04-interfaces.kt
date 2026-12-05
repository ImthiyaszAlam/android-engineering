// Practice file: Interfaces
//
// What to practice:
// - Declaring abstract members and default members
// - Implementing multiple interfaces
// - Resolving a conflict when two interfaces provide the same default

interface Clickable {
    fun click()
    fun hint(): String = "Tap to activate"
}

interface Focusable {
    fun focus()
    fun hint(): String = "Press tab to focus"
}

class Button : Clickable {
    override fun click() = println("Button clicked")
    override fun hint(): String = super.hint()
}

// TASK 1 (Basic): Create class Link that implements Clickable only.
// Implement click() to print "Link opened".

// TASK 2 (Intermediate): Create class TextField implementing both Clickable and Focusable.
// Implement click() and focus(). Both interfaces define hint(), so you must override hint()
// and return something of your choice.

// TASK 3 (Intermediate): Inside TextField.hint(), call the Clickable default using
// super<Clickable>.hint() and combine it with the Focusable one.

// TASK 4 (Interview): Explain why an interface cannot have a backing field
// and how that limits what you can store in it.

fun main() {
    Button().click()
}
