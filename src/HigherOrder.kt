 class HigherOrder {


    fun HigherOrderFun(a:Int ,b:Int , operation:(Int ,Int)-> Int ): Int{
        return  operation(a,b)
    }
}

 fun main(){
     val obj = HigherOrder()

     val result = obj.HigherOrderFun(5, 5)
     {x,y -> x+y}
     println("the value of the higherOrder will be $result")
 }