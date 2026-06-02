package com.kishan.kotlin_programming.collection_operation

data class Student(val name:String, val age:Int, val grade:Double)

fun main() {
    val student = listOf(
        Student("Alice", 20, 85.5),
        Student("Bob", 19, 92.0),
        Student("Charlie", 21, 78.5),
        Student("Diana", 20, 88.0)
    )

    //filter: get student with grade 20
    val topStudents = student.filter { it.grade > 80 }
    println("To student: ${topStudents.map { it.name }}")

    // map: Extract just the name
    val names = student.map{it.name}
    println("All names: $names")

    //forEach: Print  each student's info
    student.forEach { student ->
        println("${student.name} is ${student.age} years old.")
    }

    //any : check if any student is under 20
    val hasTeenager = student.any { it.age < 20}
    println("Has teenager: $hasTeenager")

    //all : Check if all students passed (grade>70)
    val allPassed = student.all { it.grade > 70}
    println("All passed: $allPassed")

    //find: Find first student aged 20
    val firstTwentyYearsOld = student.find { it.age == 20 }
    println("First 20-Year-Old: ${firstTwentyYearsOld?.name}")
}