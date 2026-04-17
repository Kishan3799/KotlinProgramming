package com.kishan.kotlin_programming.functions

import java.sql.Timestamp

fun main() {
    // Basic function syntax

    //function with return type
    fun add(a:Int, b:Int):Int {
        return a+b
    }

    fun printSum(a:Int, b:Int) {
        println("Sum: ${a+b}")
    }

    println(add(5, 4))
    printSum(4, 9)

    // Default parameters
    fun formatedMessage(
        text:String,
        prefix:String = "[INFO]",
        timestamp: Boolean = true,
        uppercase: Boolean = false,
    ): String{
        var result = text
        if (uppercase) result = result.uppercase()
        if (timestamp) result = "${System.currentTimeMillis()}: $result"
        return "$prefix $result"
    }

    // Using all defaults
    println(formatedMessage("Server started"))

    //override some default
    println(formatedMessage("Error occurred", prefix = "[ERROR]"))

    println(formatedMessage("warning", uppercase = true, timestamp = false))

    //Named Arguments

    fun sendEmail(
        to: String,
        subject: String,
        body: String,
        cc: String = "",
        bcc: String = "",
        priority: String = "normal"
    ) {
        println("Sending email to : $to")
        println("Subject: $subject")
        println("Priority: $priority")
        if(cc.isNotEmpty()) println("CC :$cc")
    }

    sendEmail("alice@example.com", "Meeting", "See you at 3pm", "", "", "high")

    // With named arguments - much clearer!
    sendEmail(
        to = "alice@example.com",
        subject = "Meeting",
        body = "See you at 3pm",
        priority = "high"
        // cc and bcc use defaults
    )

    //Can reorder with name arguments
    sendEmail(
        body = "Important update",
        subject = "System Alert",
        to = "admin@example.com",
        priority = "urgent"
    )

    // single expression functions

    // Traditional syntax
    fun squareTraditional(x:Int): Int {
        return x*x
    }

    //  single expression with explicit return type
    fun squareExplicit(x:Int): Int = x*x

    // Single expression with inferred return type
    fun square(x:Int) = x * x

    print(square(5))

    //More example of single - expression function
    fun isEven(n:Int) = n % 2 == 0
    fun max(a:Int, b:Int) = if (a > b) a else b
    fun greet(name:String) = "Hello, $name!"
    fun celsius(fahrenheit:Double) = (fahrenheit - 32) * 5.0 / 9.0

    println(isEven(4))              // Output: true
    println(max(10, 20))            // Output: 20
    println(greet("Kotlin"))        // Output: Hello, Kotlin!
    println(celsius(98.6))          // Output: 37.0

    // combine all concepts

    fun calculatePrice(
        basePrice: Double,
        quantity: Int = 1,
        discountPercent:Double = 0.0,
        taxRate: Double = 0.08,
        includeShipping: Boolean = true,
        shippingCost: Double = 5.99,
    ) = (basePrice * quantity * (1 - discountPercent / 100) * (1 + taxRate)).let { if (includeShipping) it + shippingCost else it }

    // Use defaults
    println("Price 1: $${calculatePrice(29.99)}")

    // Override specific parameters with named arguments
    println("Price 2: $${calculatePrice(
        basePrice = 29.99,
        quantity = 3,
        discountPercent = 10.0
    )}")

    // Reorder parameters for clarity
    println("Price 3: $${calculatePrice(
        discountPercent = 15.0,
        quantity = 2,
        basePrice = 49.99,
        includeShipping = false
    )}")

    // Practical example

    //Configuration builder pattern with default parameters
    fun createDatabaseConnection(
        host:String = "localhost",
        port:Int = 5432,
        database: String,
        username: String = "admin",
        password: String,
        poolSize: Int = 10,
        timeout: Int = 30000,
        ssl:Boolean = true
    ) : String {
        return "Connecting to $database at $host:$port (SSL: $ssl)"
    }

    // minimal required parameters
    val conn1 = createDatabaseConnection(
        database = "myapp",
        password = "secret"
    )

    println(conn1)

    // Override specific configurations
    val conn2 = createDatabaseConnection(
        database = "production",
        password = "supersecret",
        host = "db.example.com",
        port = 3306,
        poolSize = 50,
        ssl = true
    )
    println(conn2)


    // ===== VALIDATION WITH SINGLE-EXPRESSION =====

    fun isValidEmail(email: String) =
        email.contains("@") && email.contains(".")

    fun isValidAge(age: Int) = age in 0..150

    fun isStrongPassword(password: String) =
        password.length >= 8 && password.any { it.isDigit() }

    println("Valid email: ${isValidEmail("test@example.com")}")  // true
    println("Valid age: ${isValidAge(25)}")                      // true
    println("Strong password: ${isStrongPassword("pass123fjalsdfkjalk")}")   // true

}