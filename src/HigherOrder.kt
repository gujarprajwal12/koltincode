 class HigherOrder {


    fun HigherOrderFun(a:Int ,b:Int , operation:(Int ,Int)-> Int ): Int{
        return  operation(a,b)
    }


     // fun for the reverd string

     fun   ReverString(input : String) : String{
         return  input.reversed()
     }

     // fun for palindorme

     fun isPalindrome(input: String): Boolean{
          val revered =  input.reversed()
          return  input == revered
     }

     // FIND THE MAX ARRAY

     fun maxArray( array: ArrayList<Int>): Int?{
         return    array.maxOrNull()
     }
}

 fun main(){
     val obj = HigherOrder()
     var txtname = "prajwal"
     var funchececk : String? = null

     val result = obj.HigherOrderFun(5, 5)
     {x,y -> x+y}
     println("the value of the higherOrder will be $result")



     var textreved = obj.ReverString(txtname)

     println(textreved)

     funchececk = obj.isPalindrome(txtname).toString()
      println(funchececk)

     var maxarray =  obj.maxArray(arrayListOf(1,2,3))
     println(maxarray)




 }





