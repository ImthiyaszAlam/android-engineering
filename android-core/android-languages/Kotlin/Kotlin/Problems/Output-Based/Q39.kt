import kotlin.reflect.KProperty

class Tracked(private val compute: () -> Int) {
    private var cached: Int? = null

    operator fun getValue(thisRef: Any?, property: KProperty<*>): Int {
        println("reading ${property.name}")
        return cached ?: compute().also { cached = it }
    }
}

class Report {
    val total: Int by Tracked {
        println("computing")
        42
    }
}

fun main() {
    val r = Report()
    println(r.total)
    println(r.total + 1)
}
