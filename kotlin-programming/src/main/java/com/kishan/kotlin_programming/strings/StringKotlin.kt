package com.kishan.kotlin_programming.strings

import kotlin.math.log

fun main() {
    // Simple variable templates

    val name = "Alice"
    val age = 28
    val city = "New York"

    // Using $ for simply variables
    println("Name: $name")
    println("Age: $age")
    println("$name lives in $city")

    // Compare with concatenation (harder to read)
    println("Name: " + name)
    println(name + " lives in " + city)

    //=================== Expression templates ===============================

    //Arithmetic expressions
    val price = 19.99
    val quantity = 3
    println("Total: $${price*quantity}")

    //Function Calls
    val text = "krishan verma"
    println("Uppercase: ${text.uppercase()}")
    println("Length: ${text.length}")

    val user = mapOf(
        "name" to "Bob",
        "age" to 25,
    )
    println("User: ${user["name"]}")

    // Conditional expression
    val score = 85
    val result = "Grade: ${if (score >= 90) "A" else if (score >=80) "B" else "C"}"
    println(result)

    // when expressions
    val status = 404
    val message = "Status: ${when (status) {
        200 -> "OK"
        404 -> "Not Found"
        500 -> "Server Error"
        else -> "Unknown"
    }}"

    println(message)

    //Collection operations
    val numbers = listOf(1,2,3,4,5,6)
    println("Sum: ${numbers.sum()}")
    println("Average: ${numbers.average()}")
    println("Max: ${numbers.maxOrNull()}")

    // Property Access
    data class Person(val name:String?, val age:Int?, val email:String?)

    val person = Person("Charlie", 35, "charlie@example.com")

    println("Name: ${person.name}")
    println("Age: ${person.age}")
    println("Email: ${person.email}")

    // Safe call in templates
    val noEmail = Person("Dave", 40, null)
    println("Email: ${noEmail.email ?: "Not Provided"}")

    // Nested templates
    val items2 = listOf("apple", "banana", "cherry")
    println("Items: ${items2.joinToString(", ")}")

    //Complex nested expression
    val cart = mapOf(
        "apple" to 2,
        "banana" to 5,
        "cherry" to 3
    )
    println("Total items: ${cart.values.sum()}")
    println("Products: ${cart.keys.joinToString()}")


    //Multiline Strings with templates
    val username = "admin"
    val loginTime = "2024-01-15 10:30:00"
    val ipAddress = "192.168.1.100"

    val logMessage = """
        ==================Login Event===================
        User: $username
        Time: $loginTime
        IP: $ipAddress
        Status: ${if(username == "admin") "Privileged" else "Standard"}
        ================================================================
    """.trimIndent()

    println(logMessage)

    //Escaping Dollar sign

    // To print actual $Symbol , use escaped string or raw string
    val amount = 50
    println("Price: $$amount")

    // In raw string , use ${'$'}
    val template = """
        Total: ${'$'}${amount}
    """.trimIndent()

    println(template)

    //practical examples
    val baseUrl = "https://api.example.com"
    val userId = 12345
    val endpoint = "users"
    val url = "$baseUrl/$endpoint/$userId"
    println(url)

    //Query parameters
    val page = 2
    val limit = 20
    val fullUrl = "$baseUrl/$endpoint?page=$page&limit=$limit"
    println(fullUrl)

    // Generating JSON-like string
    val product = "Laptop"
    val productPrice = 999.99
    val inStock = true
    val json = """
        {
            "name": "$product",
            "price": $productPrice,
            "inStock": $inStock
        }
    """.trimIndent()
    println(json)

    // Error messages with context
    fun divide(a: Int, b: Int): String {
        return if (b == 0) {
            "Error: Cannot divide $a by zero"
        } else {
            "Result: ${a / b}"
        }
    }
    println(divide(10, 2))   // Output: Result: 5
//    println(divide(10, 0))

    // Formatting reports
    val sales = listOf(100, 250, 175, 300, 425)
    val report = """
        ===== Sales Report =====
        Total Sales: ${sales.size}
        Revenue: $${sales.sum()}
        Average: $${sales.average()}
        Highest: $${sales.maxOrNull()}
        Lowest: $${sales.minOrNull()}
        ========================
    """.trimIndent()
    println(report)

    // Database-like queries (for learning - use prepared statements in real apps!)
    val tableName = "users"
    val condition = "age > 18"
    val query = "SELECT * FROM $tableName WHERE $condition"
    println(query)  // Output: SELECT * FROM users WHERE age > 18
}