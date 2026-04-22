package com.kishan.kotlin_programming.variable

/*
### **Exercise 3: Grade Calculator with Multiple Conditions (Advanced)**

Create a grading system that processes student scores and determines letter grades with additional logic.

**Requirements:**

- Store multiple test scores (use appropriate types)
- Calculate an average score
- Determine letter grade based on average (A, B, C, D, F)
- Apply a curve: add 5 points to the average if the class average is below 70
- Check if student is passing (>= 60%)
- Determine if student gets honors (>= 90%)
- Track whether any curve was applied (Boolean)
- Use a mix of `val` and `var` appropriately - justify each choice in comments
- Some values should be computed once and never change, others might need updates

**Challenge:** Can you solve this using MORE `val` declarations and FEWER `var` declarations? Think about how to structure your logic to favor immutability.
*/

fun main() {
    val testScore1 = 80
    val testScore2 = 75
    val testScore3 = 90
    val testScore4 = 85
    val testScore5 = 60

    val averageScore = ((testScore1 + testScore2 + testScore3 + testScore4 + testScore5) / 5.0).toInt()
    println(averageScore)




    val curvePoint = 5
    val isCurveApplied = averageScore < 70
    val finalScore = if(isCurveApplied) averageScore + curvePoint else averageScore

    val isPassing = finalScore >= 60
    val isHonours = finalScore >= 90

    val grade = when {
        finalScore >= 90 -> "Grade A"
        finalScore >= 80 -> "Grade B"
        finalScore >= 70 -> "Grade C"
        finalScore >= 60 -> "Grade D"
        else -> "Grade F"
    }

    println(grade)
    if (isPassing){
        println("Student is Passing")
    }
    if (isHonours){
        println("Student is Honours")
    }

//    // 🎯 SENIOR REFERENCE VERSION
//    fun main() {
//        // val — scores never change after entry
//        val testScore1 = 80
//        val testScore2 = 75
//        val testScore3 = 90
//        val testScore4 = 85
//        val testScore5 = 60
//
//        // val — computed once, pure calculation
//        val averageScore = (testScore1 + testScore2 + testScore3 + testScore4 + testScore5) / 5.0
//
//        // val — fixed rule, never changes
//        val curveThreshold = 70.0
//        val curvePoint = 5
//
//        // val — outcome is determined once based on averageScore
//        val isCurveApplied = averageScore < curveThreshold
//        val finalScore = if (isCurveApplied) averageScore + curvePoint else averageScore
//
//        // val — all derived from finalScore, evaluated after curve
//        val isPassing = finalScore >= 60
//        val isHonours = finalScore >= 90
//        val grade = when {
//            finalScore >= 90 -> "A"
//            finalScore >= 80 -> "B"
//            finalScore >= 70 -> "C"
//            finalScore >= 60 -> "D"
//            else -> "F"
//        }
//
//        // Output
//        println("Average Score : $averageScore")
//        println("Curve Applied : $isCurveApplied")
//        println("Final Score   : $finalScore")
//        println("Grade         : $grade")
//        println("Passing       : $isPassing")
//        println("Honours       : $isHonours")
//    }

}