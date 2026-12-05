sealed interface Event

data class Click(val x: Int) : Event
data class Drag(val dx: Int, val dy: Int) : Event
data object Reset : Event

fun handle(e: Event, state: Int): Int = when (e) {
    is Click -> state + e.x
    is Drag -> state + e.dx * e.dy
    Reset -> 0
}

fun main() {
    val events: List<Event> = listOf(Click(3), Drag(2, 5), Click(-1), Reset, Drag(4, 4), Click(10))

    val result = events.fold(100) { acc, e -> handle(e, acc) }
    println(result)
    println(events.filterIsInstance<Drag>().map { it.dx to it.dy })
    println(Reset.toString())
    println(Reset == Reset)
}
