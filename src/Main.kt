//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.awt.Color
import javax.swing.Spring.height
import kotlin.math.sqrt
fun main() {
    val name = "Kotlin"
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.


    /*   val number : Int = 8;
    if (number % 2 == 0) {
        println("Even");
    }
    else{
        println("Odd");
    }
    val marks : Int = 70;
    if (marks >= 90 && marks <100){
        println("Mark is A")
    }
    else if (marks >= 80 && marks <90){
        println("Mark is B")
    }
    else if (marks >= 70 && marks <80){
        println("Mark is C")
    }
    else if (marks >= 60 && marks <70){
        println("Mark is D")
    }
    else if (marks >= 50 && marks <60){
        println("Mark is E")
    }
    else
        println("Mark is F")
    val marks = 101;
    if (marks > 90 && marks < 100) {
        println("Marks less than 101!")
    }
    if (marks > 80 && marks < 90) {
        println("Marks greater than 101!")
    }
    val marks = readln()!!.toInt()
    if (marks > 90 && marks < 100) {
        println("Marks are between 90 and 101")
    }
    if (marks > 80 && marks < 90) {
        println("Marks are between 80 and 90")
    }
    */
    /*
    println("Enter Year:")
    val year = readLine()!!.toInt()
    if (year %4==0  && year % 100 != 0 || year % 400 == 0) {
        println("Your year is $year")
    }

    else {
        println("not a leap year $year")
    }
    */

    /*
    println("enter the age of person:")
    val age = readLine()!!.toInt()
    println("enter the category of person:")
    var category = readLine()!!
       if(age>=1 && age<=12 && category=="child"){
        finalPrice  = price -(price*50/100)
        println("the payable ticket for $category is:$finalPrice")
    }
    else if( age>=13 && age <=25 && category=="adult"){
        finalPrice  = price - (price*25/100)
        println("the payable ticket $category is:$finalPrice")
    }
    else if( age>=26 && age <=65 && category=="Senior Citien"){
        finalPrice  = price -(price*75/100)
        println("the payable ticket for $category is :$finalPrice")
    }
    else {
        println("enter a valid age")
    }*/
    /*
    println("Temperature Converter:")
    println("press 1 for CtoF and press 2 for FtoC")
    val press = readLine()!!.toInt()
    println("Enter Temperature")
    val tem =readLine()!!.toInt()
    if(press==1) {
        val f = (9 / 5) * tem + 32
        println("the temperature in Fahrenhiet is : $f")
    }
    else if(press==2) {
        val c = 5/9 *(tem - 32)
        println("the temperature in Celsius is : $c")
    }
    else {
        println("Enter the valid temperature")
    }
*/

    /*
    println("Read an integer and give out put as even or odd ")
    println("Enter any integer")
    val integer = readLine()!!.toInt()
    if(integer % 2 == 0) {
        println("The even number is even")
    }
    else if(integer % 2 == 1) {
        println("The odd is odd")
    }
    else {
        println("Enter valid integer")
    }*/
    /*
    println("Enter any number")
    val number = readLine()!!.toInt()
    if (number >0){
        println("Enter a positive number")
    }
    else if (number <0){
        println("Enter a negative number")
    }
    else if (number == 0){
        println("the number is zero")
    }
    else {
        println("this is not a number")
    }*/
    /*
    println("Enter the age")
    val age = readLine()!!.toInt()
    if( age >=0 && age <=12){
        println("Your are child")
    }
    else if(age >=12 && age <=19){
        println("Your are teenager")
    }
    else if(age >=20 && age <=59){
        println("Your are Adult")
    }
    else if(age >59 ){
        println("Your are senior")
    }
    else {
        println("invalid age")
    }*/
    /*
    println("Enter a Score")
    val score = readLine()!!.toInt()
    if(score >=0 && score <= 100) {
        if (score > 60 ){
            println("Your Score is $score so you are pass")
        }
        else{
            println("Your Score is $score so you are fail")
        }
    }
    else {
        println("not a valid Score")
    }*/
    /*
    println("Enter one Number")
    val num1 = readLine()!!.toInt()
    println("Enter 2nd Number")
    val num2 = readLine()!!.toInt()
    if (num1 > num2) {
        println("$num1 is greater than $num2")
    }

    else if(num2>num1){
        println("$num2 is greater than $num1")
    }

    else if(num1 == num2){
        println("$num1 is is equal than $num2")
    }
    else {
        println("enter a number")
    }*/
    /*
    vowel missing
     */
    /*
    println("Enter the Score")
    val score = readLine()!!.toInt()
    if(score >= 90 && score<= 100) {
        println("Your score is A")
    }
    else if(score >= 80 && score <= 89) {
        println("Your score is B")
    }
    else if(score >= 70 && score < 79) {
        println("Your score is C")
    }
    else if(score >= 60 && score <= 69) {
        println("Your score is D")
    }
    else if(score >= 0 && score <= 59) {
        println("your score is F")
    }
    else    {
        println("Enter a valid score")
    }*/
    /*
    println("Enter number from 1 to 7")
    val number = readLine()!!.toInt()
    if (number == 1) {
        println("The day is Monday")
    }
    else if (number == 2) {
        println("The day is Tuesday")
    }
    else if (number == 3) {
        println("The day is Wednesday")
    }
    else if (number == 4) {
        println("The day is Thursday")
    }
    else if (number == 5) {
        println("The day is Friday")
    }
    else if (number == 6) {
        println("The day is Saturday")
    }
    else if (number == 7) {
        println("The day is Sunday")
    }
    else {
        println("invalid day")
    }*/
    /*
    println("Enter 1 for sum, 2 for subtract, 3 for multiplication, 4 for division")
    val number = readLine()!!.toInt()
    println("Enter first value")
    val num1 = readLine()!!.toInt()
    println("Enter second value")
    val num2 = readLine()!!.toDouble()
    if (number == 1) {
        val sum = num1 + num2
        println("The sum is = $sum")
    }
    else if (number == 2) {
        val sub= num1 - num2
        println("The sub is = $sub")
    }
    else if (number == 3) {
        val multiply = num1 * num2
    }
    else if (number == 4 && num2 !=0) {
        val divide = num1 / num2
        println("The divisor is $divide")
    }
    else{
        println("Invalid number")
    }*/
    /* println("Discount Calculator")
    println("Enter the purchase amount:")
    val purchaseAmount = readLine()!!.toDouble()
    if(purchaseAmount >0 && purchaseAmount <= 100){
        println("you don't have Discount so Amount is: $purchaseAmount")
    }
    else if(purchaseAmount > 100 && purchaseAmount <= 499.99){
        val discount = purchaseAmount - purchaseAmount*10/100
        println("You have 10% discount of $purchaseAmount and final price is: $discount% ")
    }
    else if (purchaseAmount > 500 && purchaseAmount <= 999.99){
        val discount = purchaseAmount - purchaseAmount*20/100
        println("You have 20%  discount of $purchaseAmount and final price is: $discount% ")
    }
    else if(purchaseAmount > 1000 ){
        val discount = purchaseAmount - purchaseAmount*30/100
        println("You have 30% discount of $purchaseAmount and final price is: $discount% ")
    }
else {
    println("enter a valid amount")
    }*/
    /* println("Note: Enter the Weight in kg and height in meter")
    println("Enter the Weight")
    val weight = readLine()!!.toInt()
    println("Your Height ")
    val height = readLine()!!.toDouble()
    val h = height * height
    val bmi = weight / h
    if(bmi < 18.5) {
        val category = "Under Weight"
        println("the BMI = $bmi and Category = $category")
    }
    else if(bmi >= 18.5 && bmi <= 24.9) {
        val category = "Normal"
        println("the BMI = $bmi and Category = $category")
    }
    else if(bmi >= 25 && bmi <= 29.9) {
        val category = "overWeight"
        println("the BMI = $bmi and Category = $category")
    }
    else if(bmi >= 30 ) {
        val category = "Obses"
        println("the BMI = $bmi and Category = $category")
    }
    else{
        println("Invalid number")
    }*/
    /* println("enter first number")
    val num1 = readLine()!!.toInt()
    println("Enter the second number")
    val num2 = readLine()!!.toInt()
    println("Enter the third number")
    val num3 = readLine()!!.toInt()
    if (num1 > num2 && num1 > num3) {
        println("$num1 is greater than $num2 and $num3")
    }
    else if (num2 > num3 && num2 > num1) {
        println("$num2 is greater than $num1 and $num3")
    }
    else if (num2 > num3 && num2 > num1) {
        println("$num2 is greater than $num1 and $num3")
    }
    else {
        println("Enter Valid numbers")
    }*/
    /*

        println("Enter coefficients a:")

        val a = readLine()!!.toDouble()
    println("Enter coefficients b:")
        val b = readLine()!!.toDouble()
    println("Enter coefficients c:")
        val c = readLine()!!.toDouble()

        if (a == 0.0) {
            // Linear equation bx + c = 0
            if (b == 0.0) {
                println("No solution (invalid equation)")
            } else {
                val root = -c / b
                println("Linear equation. Root = $root")
            }
        } else {
            val discriminant = b * b - 4 * a * c

            if (discriminant < 0) {
                println("No real roots")
            } else if (discriminant == 0.0) {
                val root = -b / (2 * a)
                println("One real root: $root")
            } else {
                val root1 = (-b + sqrt(discriminant)) / (2 * a)
                val root2 = (-b - sqrt(discriminant)) / (2 * a)
                println("Two real roots: $root1 and $root2")
            }
        }
    */
    /*
    println("Enter a password:")
    val password = readLine()!!

    val hasDigit = password.any { it.isDigit() }
    val hasUppercase = password.any { it.isUpperCase() }
    val hasSpecial = password.any { !it.isLetterOrDigit() }

    val isStrong = password.length >= 8 &&
            hasDigit &&
            (hasUppercase || hasSpecial)

    if (isStrong) {
        println("Password is STRONG ")
    } else {
        println("Password is WEAK ")
    }*/
    /*
    println("Enter your annual income:")
    val income = readLine()!!.toDouble()
    var tax = 0.0

    if (income >=0 && income <= 10000) {
        tax = 0.0
        println("Your tax on income is $tax")
    }
    else if(income >= 100001 && income <= 40000) {
            tax = (income - 10000) * 0.12
        println("Your tax on income is $tax")
        }
    else if(income >= 40001 && income <= 85000) {
                tax = (30000 * 0.12) + (income - 40000) * 0.22
        println("Your income tax is $tax")
            }
     else if(income >= 85000){
                tax = (30000 * 0.12) + (45000 * 0.22) + (income - 85000) * 0.24
            }
    else {
        println("Enter Valid income")
        }
    */
    /* println("Enter temperature in °C:")
    val temp = readLine()!!.toDouble()

    println("Enter humidity (%):")
    val humidity = readLine()!!.toDouble()

    var advisory = ""

    if (temp > 35) {
        advisory += "Heat warning! "
    }
    if (temp < 0) {
        advisory += "Cold warning! "
    }
    if (humidity > 80) {
        advisory += "High humidity alert! "
    }

    if (advisory.isEmpty()) {
        println("Weather is normal. No warnings.")
    } else {
        println("Advisory: $advisory")
    }*/
    // Block expression
    /*var number= readLine()!!.toInt()
    val result  : String = if (number >0){
        println("Positive number")
       "Positive"
    }
    else if(number <0){
        println("Negative number")
        "Negative"
    }
    else {
        println("zero")
      "zero"
    }*/
    /*
    val a =readLine()!!.toInt();
    if(a>0){
        return
        print(a)
    }
    else {
        println("ERROR")
    }
  print(a)*/
    /*val dayNumber = 3
    val dayName =when(dayNumber) {
        1 -> "Monday"
        2 -> "Tuesday"
        3 -> "Wednesday"
        4 -> "Thursday"
        5 -> "Friday"
        6 -> "Saturday"
        7 -> "Sunday"
        else -> "???"
    }
    println(dayName)*/
    /* Create a calculator program using when that that takes two numbers (user input)
     and an operator character (+,-,*,/) and return result.
     */
    /*
    println("Enter first Number")
    val num1 = readLine()!!.toInt()
    println("Enter second Number")
    val num2 = readLine()!!.toInt()
    println("Enter Operator(+,-,*,/)")
    val operator = readLine()!!

    val result = when (operator) {
        "+" -> num1 + num2
        "-" -> num1 - num2
        "*" -> num1 * num2
        "/" -> if(num2!=0){ num1 / num2} else { "invalid number" }
        else -> "Enter valide Numbers"
    }
    println("Result : $result")
*/
    /* var empty = emptyList<Int>()
    empty[0]
    println(empty)
*/
    /* var fruit = listOf< String>("mango", "bannana", "orange","peach")
    var find = fruit.indexOf("tomato")
    println(fruit.size)
    println(fruit.isEmpty())
    println(fruit.isNotEmpty())

        println(find)
    var number = listOf<Int>(1,1,1,1,2,3,4,5)
    println( "the count is" + number.count {it > 5} )
   var toFind = number.indexOf(3)
    println(toFind)
    println(number)
    if("mango" in fruit){
        print("mango is available")
    }
    else{
        print("mango is unavailable")
    }
    val fruits = mutableListOf("Apple", "Banana", "Pear")
    fruits.add("orange")
    fruits.add(0,"grapes")
    fruits.addAll(listOf("kiwi", "mango", "peach"))
    println(fruits)

    val mutableColors = mutableSetOf("red","green")
   var addEd = mutableColors.add("blue")
    println(addEd)
    val primaryColors = setOf("Red", "Green", "Blue")
    val warmColors = setOf("Red", "Orange", "Yellow")
    val allColors = primaryColors union warmColors
    println(allColors)
    val common = primaryColors intersect warmColors
    println(common)
    val difference = primaryColors subtract warmColors
    println(difference)
    val symmetric = (primaryColors - warmColors) union (warmColors-primaryColors)
    println(symmetric)
*/
    // Assignment String Methods.
    /*var user="usman"
    var text = user.uppercase()
    println(text)
    text = user.lowercase()
    println(text)
    text = text.replaceFirstChar {it.uppercase()}
    println(text)
    text = text.replaceFirstChar {it.lowercase()}
    println(text)
    var user2 = "Muhammad Usman"
    println(user2 + " " + user)
    println(user2.plus(" ").plus(user))
    val age = 25
    println("my name is $user2 $user and age is $age")
    println(user.substring(0,3))
    println(user2.drop(7))
    println(user.drop(2))
    println(user2.indexOf("Usman"))
    println(user2.startsWith("mad "))
    println(user2.endsWith("Us"))
    println(user2.get(9))
    println(user2.first())
    println(user2.last())*/
    /*
    var config = mapOf(
        "host"  to "localhost",
        "port"  to "8080",
        "ssl"   to "false"
    )
    val  host = config["host"]
    val port = config.getOrDefault("port", "8080")
    val timeout = config.getOrElse("timeout"){"30"}
    val ssl = config.getValue("ssl")
    println("keys are "+ config.keys)
    println("entries are "+config.entries)
    println("values are" + config.values)
    println(config.getOrDefault("host", "localhost"))
    println(config.getOrDefault("port", "80"))
    println(config.containsKey("host"))
    println(config.contains("host"))


    if("database" in config) {
        println("Database config found")
    }
    else{
        println("using default database")
    }*/
    /*
    var productPrices = mapOf(
        "laptop" to 999.9,
        "mouse"  to 29.99,
        "keyboard" to 79.9,
        "monitor" to 299.9,
    )
    val discountPrices = productPrices.mapValues {(_, price) -> price*0.9     }

val  expensiveItems =productPrices.filterValues {it>100.0}
    val upperCaseKeys = productPrices.mapKeys { (a,_) -> a.uppercase() }
    println("Discounted: $discountPrices")
    println("Expensive: $expensiveItems")
    println("UpperCase: $upperCaseKeys")
*/

    /*
    for(i in 5.. 10 step 2) {
        print(i)
    }
    println(" ")
    for (i in 10 downTo 0 step 3) {
        print("$i ")
    }
    var num =2
    var a = ++num
    print("$a ")
    var b = num++
    print("$num")*/
    /* var row =5
    for(i in 1 ..5 ){
        for(j in 1 ..10){
            println("the result is  $i * $j = ${i*j}")
        }
    }*/
    /*
    var row =5
    for(i in 1 .. row ) {
        for (j in 1..i) {
            print("*")

        }
        println()
    }*/
    /*
    var matrix = arrayOf(
        intArrayOf(1, 2, 3),
        intArrayOf(4, 5, 6),
        intArrayOf(7, 8, 9)
    )
    println("matrix:")
    for( row in matrix) {
        for( value in row) {
            print("$value")
        }
        println()
    }
var sum =0
    for(i in matrix.indices) {
        for (j in matrix[i].indices) {
            sum += matrix[i][j]
        }
    }
    println("the sum of matrics:$sum") */
    // hello("usman")
    // power(a = 7)
    println("enter length")
    var lenght = readLine()!!.toDouble()
    println("Enter Width")
    var width = readLine()!!.toDouble()
    var result = area(width, lenght)
    if (width < 0.0 || lenght < 0.0) {
        println(" Enter the correct value")
    } else {
        println("  the area of rectangle is $result")
    }
}
/*fun hello (name: String){
    println("Hello $name")
    println("Enter any number")
   val number = readLine()!!.toInt()
    val result = power (number)

    println("the power of Number is $result")
}
fun power(a: Int): Int{ return a*a }*/
fun area (l: Double, w: Double): Double {
    return l*w
}









