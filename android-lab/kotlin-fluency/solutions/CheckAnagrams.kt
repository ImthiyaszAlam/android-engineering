class CheckAnagrams {

    fun isAnagram(s1:String,s2:String):Boolean{

        if(s1.length!=s2.length)return false
        val used = BooleanArray(s2.length) 


        for (i in s1.indices) {
            var found = false


            for(j in s2.indices){
                if(s1[i]==s2[j] && !used[j]){
                    used[j] = true
                    found = true
                    break
                }
            }

            if(!found) return false
            
        }
        return true
    }

}


    fun main(){

        val ang = CheckAnagrams()

      val s1 = "alam"
      val s2 = "malm"

      val result = ang.isAnagram(s1, s2)
      println(result)

    }


