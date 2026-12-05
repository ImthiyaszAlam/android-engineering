data class Address(val city: String?)
data class Person(val name: String, val address: Address?)

fun cityOf(p: Person?): String = p?.address?.city?.uppercase() ?: "UNKNOWN"

fun main() {
    val people = listOf(
        Person("Anu", Address("Pune")),
        Person("Ben", Address(null)),
        Person("Cy", null),
    )

    people.forEach { println("${it.name}: ${cityOf(it)}") }
    println(cityOf(null))

    val lengths = people.map { it.address?.city?.length }
    println(lengths)
    println(lengths.filterNotNull().sum())
}
