import kotlin.Array

class Array {


    fun findMax(arr : Array<Int>): Int?{
        return  arr.maxOrNull()
    }

    //distince use to revoce dupalcite number

    //sorted use to sort the list and the number


    // mearge the sorted arrays

    fun mergeSortedArray(arr1 : Array<Int> ,arr2 : Array<Int>):Array<Int>{
        return (arr1 + arr2).distinct().sorted().toTypedArray()
    }

    // count occurance

    fun countCharacterOccurrence(input: String): Map<Char ,Int >{
        return  input.groupingBy { it }.eachCount()

    }

}


fun main(){
    var obj = Array()


    var findmaxnumber =  obj.findMax(arrayOf(1,2,3,99))
    println(findmaxnumber)


    var meage = obj.mergeSortedArray(arrayOf(1,1,2,30) ,arrayOf(1,2,3,4,5,6,9))

    println(meage.joinToString())


    var resultcount = obj.countCharacterOccurrence("prajwal guajr")
    println(resultcount)
}
