fun main() {
//    var s1 = Student("Ahmed")
//    println("the name of the student is ${s1.name}")
// var s1 = Person()
//    println("Enter the name of first person")
//    s1.name = readLine()!!
//    println("Enter the age of first person")
//    s1.age = readLine()!!.toInt()
//s1.introduce()
//    var s2 = Person()
//    println("enter the name of the person1")
//    s2.name = readLine()!!
//    println("enter the age of the person2")
//    s2.age = readLine()!!.toInt()
//        s2.introduce()
/* quiz tomorrow
    classes
    constructor
    Int Block
    Attributes
    methods
 */
    var s1=Person("Usman")
    var s2=Person("akbar" , 10 )
    println("s1.Name is ${s1.name}")
    println("s2.age is ${s2.age}")
    println("s2.Name is ${s2.name} and s1.age is ${s1.age}")

}
//class Person{
//var name: String=" "
//var age: Int=0
//////fun introduce(){
////println("Hi,I'm $name and I'm $age year old")
////}
////    init {
////        println("Object Initialized")
////    }
////}
//
//class Student(var name:String){
//    init {
//        println("Object Initialized")
//    }
// }


class Person(var name: String){
    var age: Int = 0
    var email : String = ""
    constructor(name: String, age: Int): this(name){
        this.age = age
        println("the age is $age")
        }
    constructor(name: String, age: Int, email: String): this(name,age) {
        this.email = email
        println("the email is $email")
    }

}
