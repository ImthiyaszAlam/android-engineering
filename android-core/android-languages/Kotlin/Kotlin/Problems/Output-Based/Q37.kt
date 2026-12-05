class Bag(val items: MutableList<String> = mutableListOf()) {
    operator fun plusAssign(item: String) {
        items.add(item)
    }

    operator fun plus(item: String) = Bag((items + item).toMutableList())
}

fun main() {
    val bag = Bag()
    bag += "apple"

    val newBag = bag + "pear"

    bag += "plum"

    println(bag.items)
    println(newBag.items)
}
