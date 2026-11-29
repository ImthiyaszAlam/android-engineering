

class SecondLargestElement {

    fun findSecondLargest(arr:IntArray):Int? {
       var largest  = Int.MIN_VALUE
       var secondLargest = Int.MIN_VALUE

       for(num in arr){
        if(num > largest){
            secondLargest = largest
            largest = num
        }else if(num > secondLargest && num < largest){
            secondLargest = num
        }
       }

     return if (secondLargest == Int.MIN_VALUE) null else secondLargest
    }

    fun secondLargest(arr:IntArray):Int?{
      var  largest = Int.MIN_VALUE
      var secondLargest = Int.MIN_VALUE

      //1,0,2,4,3
      for(element in arr){

        if(element > largest){
            secondLargest = largest
            largest = element
        }else if(element>secondLargest && element < largest )
        
        { secondLargest=element}
      }

      return secondLargest
    }
}

fun main() {
    val soln = SecondLargestElement()

    val arr = intArrayOf(1,2,8,3,4,5,6,7,9)
    soln.findSecondLargest(arr)
    print(soln.secondLargest(arr))
}
