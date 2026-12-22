class TwoSum {

    fun addTwoSum(arr: IntArray, target: Int): IntArray {

        for (i in arr.indices) {

            for (j in i + 1 until arr.size) {

                var iElement: Int = arr[i]
                var jElement: Int = arr[j]

                var currentSum: Int = iElement + jElement
                if (currentSum == target) {
                    return intArrayOf(i, j)
                }
            }
        }
        return intArrayOf()
    }
}

fun main() {

    val sum = TwoSum()
    val arr: IntArray = intArrayOf(1, 2, 3, 4, 5, 6, 7, 8)
    val target = 8
    val result = sum.addTwoSum(arr, target)
    for (i in result.indices) {

        if(i < result.size){
print("${result[i]}, ")
        }
  


        
    }
}
