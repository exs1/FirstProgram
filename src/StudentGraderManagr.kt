import jdk.jfr.Threshold
import kotlin.concurrent.thread

fun main() {
var studentGrade = listOf<Int>(85 , 92 , 78 , 65 , 88 , 95 , 72 , 45 , 90 , 83)
    println("Student Grades")
      println("Now print Individual Students Grades")
    for(g in studentGrade) {
        val name = getLetterGrade(g)

        val letter = getLetterGrade(g)
        val  status = if(isPassing(g)) "Passing" else "Failing"
        println("Grade: $g $letter $status")
    }

}
fun averageCalculator (grade: List<Int>): Double {
   return if(grade.isNotEmpty()) grade.sum().toDouble()/grade.size else 0.0

}
fun getLetterGrade (grade: Int): String {
    return if(grade >=90 && grade <=100) "A"
    else if (grade >=80 && grade <90) "B"
    else if(grade >=70 && grade <80)  "C"
    else if(grade>=60 && grade <70) "D"
    else "F"
}

fun isPassing(grade: Int): Boolean{
    return grade >=60
}

fun gradeAbove (grade:List<Int> , threshold: Int): Int{
    var count =0
    for( g in grade ){
        if (g> threshold){
            count++
        }

    }
    return count
}
