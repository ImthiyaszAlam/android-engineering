class ReverseString {

    fun reverseString(input: String): String {
        var reversedString = ""
        for (i in input.length - 1 downTo 0) {
            reversedString += input[i]
        }
        return reversedString
    }
}

fun main() {
    val soln: ReverseString = ReverseString()
    val input: String = "alam"
    println(soln.reverseString(input))
}
