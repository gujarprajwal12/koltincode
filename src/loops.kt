class loops {

//when  use for conditonal


    // Returns a string assigned to the
// text variable
    val x : Int ? = 0
    val text = when (x) {
        1 -> "x == 1"
        2 -> "x == 2"
        else -> "x is neither 1 nor 2"
    }

     val range = 1..10





}

fun main(){

    for (i in 1..5){
        println(i)
    }

    // array using loop
    val number = arrayOf(1,2,3,4,)

    for( num in number){
        if(num%2 ==0){
            println(num)
        }
    }

    // when we dont know how many time we need to  set the loops
    var count = 0
    while (count < 5) {
        println("Count: $count")
        count++
    }

    // when we need to run  loop at leat one
    var num = 0
    do {
        println("Number: $num")
        num++
    } while (num < 3)


}