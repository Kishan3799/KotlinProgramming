package com.kishan.kotlin_programming.control_flow

fun main() {
    // If as an expression

    val score = 85
    //Traditional statement style
    val grade1: String
    if (score >= 90) {
        grade1 = "A"
    } else if (score >= 80) {
        grade1 = "B"
    } else {
        grade1 = "C"
    }
    println("Grade (statement): $grade1")

    val grade2 = if (score >= 90) "A" else if (score >= 80) "B" else "C"
    println("Grade (expression): $grade2")

    //Multiline blocks return last expression
    val message = if (score >= 60) {
        val status = "Pass"
        val emoji = "✓"
        "$emoji $status"
    } else {
        val status = "Fail"
        val emoji = "✗"
        "$emoji $status"
    }

    println(message)

    //REplacing ternary operator
    val age = 16
    val canVote = if (age >= 18) "Yes" else "No"
    println("Can vote: $canVote")

    val dayNumber = 3

    //basic when with values
    val dayName = when (dayNumber) {
        1 -> "Monday"
        2 -> "Tuesday"
        3 -> "Wednesday"
        4 -> "Thursday"
        5 -> "Friday"
        6 -> "Saturday"
        7 -> "Sunday"
        else -> "Invalid Day"
    }

    println("Day: $dayName")

    //Multiple value in one branch
    val dayType = when (dayNumber) {
        1, 2, 3, 4, 5 -> "Weekday"
        6, 7 -> "Weekend"
        else -> "Invalid day"
    }
    println("Type: $dayType")

    //when with ranges
    val temperature = 25
    val weather = when (temperature) {
        in -50..0 -> "Freezing"
        in 1..15 -> "Cold"
        in 16..25 -> "Moderate"
        in 26..35 -> "Hot"
        else -> "Extreme"
    }
    println("Weather: $weather")

    //When with type cheeking
    fun describe(obj: Any): String = when (obj) {
        is String -> "String of length ${obj.length}"
        is Int -> "Integer: $obj"
        is List<*> -> "List with ${obj.size} elements"
        is Boolean -> if (obj) "True" else "False"
        else -> "Unknown type"
    }

    println(describe("Hellow"))
    println(describe(78))
    println(describe(listOf(1, 2, 3)))

    //when  without argument  (replaces if else chain)
    val testScore = 75
    val result = when {
        testScore < 0 -> "Invalid score"
        testScore < 60 -> "Fail"
        testScore < 80 -> "Pass"
        testScore < 90 -> "Good"
        testScore <= 100 -> "Excellent"
        else -> "Invalid Score"
    }

    println("Result: $result")

    //When as statement (for side effects)
    val status = 404
    when (status) {
        200 -> println("Success")
        404 -> println("Not Found")
        500 -> println("Server error")
        else -> println("Unknown status: $status")
    }

    // RANGES
    // Basic ranges
    val range1 = 1..10
    val range2 = 1 until 10
    val range3 = 10 downTo 1
    val range4 = 1..20 step 5

    println("10 in range 1 : ${10 in range1}")
    println("10 in range 2 : ${10 in range2}")

    // character ranges
    val alphabet = 'a'..'z'
    println("m in alphabet: ${'m' in alphabet}")

    // Using range in loop
    print("Forward ")
    for (i in 1..5) {
        print("$i ")
    }
    println()

    print("Backword ")
    for (i in 5 downTo 1) {
        print("$i ")
    }
    println()

    print("Steps: ")
    for (i in 0..10 step 2) {
        print("$i ")
    }
    println()

    // Ranges with collections
    val items = listOf("a", "b", "c", "d", "e")
    print("Items at even indices: ")
    for (i in items.indices step 2) {
        print("${items[i]}")
    }
    println()

    //Using !in operator
    val number = 15
    if (number !in 1..10) {
        println("$number is outside the range 1-10")
    }

    //Combining all three
    fun getDiscount(age: Int): Double = when {
        age < 0 -> throw IllegalArgumentException("Age cannot be negative")
        age in 0..5 -> 1.0
        age in 6..17 -> 0.5
        age in 18..64 -> 0.0
        age >= 65 -> 0.3
        else -> 0.0
    }

    val customerAge = 25
    val discount = getDiscount(customerAge)
    val discountMessage = if (discount > 0) "${(discount * 100).toInt()}% discount appplied" else "No discount"
    println("Age $customerAge: $discountMessage")

    // ==========Practical Validation Example=================
    fun validateInput(input:String):String {
        // check if input is empty
        if(input.isEmpty()) return  "Input cannot be empty"

        //check length range
        val lengthCheck = when(input.length){
            in 1..2 -> "Too short (minimum 3 characters)"
            in 3..50 -> null // valid length
            else -> "Too long (maximum 50 characters)"
        }
        if(lengthCheck != null) return  lengthCheck

        //Check for invalid characters
        val hasInvalidChars = input.any {it !in 'a'..'z' && it !in 'A'..'Z' && it !in '0'..'9'}
        return if (hasInvalidChars)
            "Only letters and numbers allowed"
        else
            "Valid Input"
    }

    println(validateInput(" "))
    println(validateInput("ab"))
    println(validateInput("HelloWorld"))
    println(validateInput("Hellow@123"))

    fun handleHttpStatus(code:Int): String = when(code) {
        in 200..299 -> "Success : ${
            when(code) {
                200 -> "OK"
                201 -> "Created"
                204 -> "No Content"
                else -> "Successfull"
            }
        }"
        in 300..399 -> "Redirect"
        in 400..499 -> "Client Error ${
            when(code) {
                400 -> "Bad Request"
                401 -> "Unauthorized"
                403 -> "Forbidden"
                404 -> "Not Found"
                else -> "Clinet Error"
            }
        }"
        in 500..599 -> "Server Error"
        else -> "Unknown Status Code"
    }

    println(handleHttpStatus(200))
    println(handleHttpStatus(404))
    println(handleHttpStatus(500))
}