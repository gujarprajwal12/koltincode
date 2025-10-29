class Code {

    fun countVowels(input : String) :Int{

        return  input.count{ it in "aeiouAEIOU"}
    }

    // remove dupliacte  number

    fun removeDuplicate(number: List<Int>): List<Int>{
        return number.distinct()
    }

    //Prime number

    fun isPrime(n : Int): Boolean{
        if(n<=1) return false
        for (i in 2 ..Math.sqrt(n.toDouble()).toInt()){
            if(n % i ==0) return  false
        }
        return  true
    }
}



fun main() {

    var O = Code()

    var result = O.countVowels("  HELLO WORLD HOW ARE YOU")
    println(result)

    var dupicate = O.removeDuplicate(listOf(1,1,2))
    println(dupicate)


    var isprimeresult = O.isPrime(7)
    println(isprimeresult)
}