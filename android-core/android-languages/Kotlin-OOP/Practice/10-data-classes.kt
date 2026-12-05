// Practice file: Data Classes
//
// What to practice:
// - Generated equals, toString, copy and componentN
// - Which properties take part in equality
// - Destructuring

data class Book(val title: String, val pages: Int)

data class Member(val id: Int, val name: String) {
    var lastLogin: String = "never"
}

// TASK 1 (Basic): Create two Book objects with the same title and pages.
// Print whether they are == and whether they are ===.

// TASK 2 (Intermediate): Use copy to create a Book with the same title but 500 pages.
// Print the original and the copy.

// TASK 3 (Intermediate): Create two Member objects with the same id and name, but set lastLogin
// differently on one of them. Predict whether they are equal, then check by printing.

// TASK 4 (Interview): Write an explanation of why a mutable data class used as a HashMap key
// can break lookups after it is modified.

fun main() {
    val (title, pages) = Book("Kotlin", 400)
    println("$title has $pages pages")
}
