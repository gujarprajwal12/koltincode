import org.intellij.lang.annotations.Language

object SingleTone {

    var them : String = "Light"
    var Language : String = "English"


    fun showConfig(){
        println("Them : $them")
    }
}