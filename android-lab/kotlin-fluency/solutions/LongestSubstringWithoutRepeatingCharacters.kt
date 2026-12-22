class LongestSubstringWithoutRepeatingCharacters {

    fun longestSub(str: String): Int {

        val set = mutableSetOf<Char>()
        var left = 0
        var maxLength = 0

        for (right in str.indices) {

            while (str[right] in set) {
                set.remove(str[left])
                left++
            }

            set.add(str[right])
            maxLength = maxOf(maxLength, right - left + 1)
        }
        return maxLength
    }
}

fun main() {
    val obj = LongestSubstringWithoutRepeatingCharacters()
    val result = obj.longestSub("abcadfa")
    println(result)


    println("Enter your name")
        val name = readln()
    println("Enter your class")
        val class1 = readln()

        println("My name is $name & I study in class: $class1 ")

}
