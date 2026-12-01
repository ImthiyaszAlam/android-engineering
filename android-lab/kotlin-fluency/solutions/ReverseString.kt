class ReverseString {

    fun reverseString(input: String): String {
        var reversedString = ""
        for (i in input.length - 1 downTo 0) {
            reversedString += input[i]
        }
        return reversedString
    }

    fun reverseString1(str: String):String {
        var reversed = ""

        for (i in str.length - 1 downTo 0) {
            reversed += str[i]
        }
        return reversed
    }
}

fun main() {
    val soln: ReverseString = ReverseString()
    val input: String = "alam"
    
    println(soln.reverseString1(input))
}
