class Greeter {
    fun greet(name: String?): String = "member:${name ?: "anon"}"
}

fun Greeter.greet(name: String?): String = "extension:${name ?: "anon"}"

fun String?.orDefault(): String = this ?: "none"

fun Any?.describe(): String =
    if (this == null) "null value" else "value ${this::class.simpleName}"

fun main() {
    val g = Greeter()
    println(g.greet("Lee"))
    println(g.greet(null))

    val s: String? = null
    println(s.orDefault())
    println("hi".orDefault())

    println(null.describe())
    println(42.describe())
}
