class FindDuplicates {

    fun findDeps(nums: List<Int>): List<Int> {
        val duplicates = mutableListOf<Int>()
        val unique = mutableListOf<Int>()

        for (i in nums.indices) {

            var count = 0

            for (j in nums.indices) {

                if (nums[i] == nums[j]) {
                    count++
                }

          }

          if(count==1){
            unique.add(nums[i])
          }

        }

    
          
        

        //  return duplicates
        return unique
    }
}

fun main() {

    val duplicates = FindDuplicates()
    val nums = listOf(1, 2, 3, 1, 4, 5, 6, 4)
    val reult: List<Int> = duplicates.findDeps(nums)
    println(reult)
  
}
