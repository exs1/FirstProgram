fun main(){
 var derived = DerivedClass()
    println(derived.name1)
   // derived.method1()
    derived.method2()
}


open class BaseClass(){
 var name1 ="Base Class"
    fun method1(){

        println("I am Base Class ")
    }
}
// Note that Multiple Inheritance is not allowed in Kotlin
class DerivedClass : BaseClass(){
 var name2 = "Derived Class"
    fun method2(){
        println("i am $name1")
        println("I am Derived Class ")
    }
}