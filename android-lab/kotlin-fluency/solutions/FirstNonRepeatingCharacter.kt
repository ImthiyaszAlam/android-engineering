class FirstNonRepeatingCharacter {

    fun findFirstChar(input:String):Char?{

        val frequency = mutableMapOf<Char,Int>()

        for(char in input){
            frequency[char] = frequency.getOrDefault(char,0)+1
        }

        for(char in input){
            if(frequency[char]==1){
                return char
            }
        }


        return null
    }

}

fun main() {
    val input = "alam"
    val char = FirstNonRepeatingCharacter()
    val charR = char.findFirstChar(input)
    println(charR)
}
