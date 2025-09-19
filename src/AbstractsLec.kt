import javax.imageio.ImageTypeSpecifier

fun main(){

}
abstract class Animal{
        // concrete property
        val name : String ="unknown"
        // abstract property (must be implimented)
        abstract val species : String
        //abstract method (must be implimented)
    abstract fun makeSound()
   // concrete method
    fun sleep(){
        println("$name is sleeping")
    }
        //method with default implementation that can be overrden
        open fun move (){
            println("$name is moving")
        }
}
class Dog(override val species: String="Canine"): Animal(){
    override fun makeSound(){
        println("Woof!")
       }
    override fun move(){
        println("$name is running")
    }
}