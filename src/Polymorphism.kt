fun main(){
//var rect :Shape = Rectangle()
//    rect.draw()
    val array = arrayOf(Rectangle(),Square(), Circle())
    for(shape in array){
        shape.draw()
    }
}
open class Shape{
   open fun draw(){
        println("Drawing the Shape")
    }
}
class Rectangle:Shape(){
    override fun draw(){
        println("Drawing the Rectangle")
    }
}
class Circle:Shape(){
    override fun draw(){
        println("Drawing the Cricle")
    }
}
class Square:Shape(){
    override fun draw(){
        println("Drawing the Square")
    }
}
