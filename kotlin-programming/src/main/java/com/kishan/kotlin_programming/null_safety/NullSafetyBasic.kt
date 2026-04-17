package com.kishan.kotlin_programming.null_safety

fun main() {

    // NULLABLE TYPES
    var username : String = "Kishan"
    //username = null // Error: Type mismatch

    var userEmail: String? = "kishan123@gmail.com"
    userEmail = null // OK : userEmail variable can hold the null value

//    print(userEmail)

    // SAFE CALL OPERATOR (?.)
    val email1: String? = "abcd123@gmail.com"
    val email2: String? = null

    println(email1?.uppercase())
    println(email2?.uppercase())

    // chaining safe call
    val length1 = email1?.trim()?.length
    val length2 = email2?.trim()?.length

    println(length1)
    println(length2)

    //Elvis operator
    val name1 : String? = "Bob"
    val name2 : String? = null

    val displayName1 = name1 ?: "Guest"
    val displayName2 = name2 ?: "Guest"
    println(displayName1)
    println(displayName2)

    //Combining safe call with elvis operator
    val emailLength1 = email1?.length ?: 0
    val emailLength2 = email2?.length ?: 0

    println("EmailL Length 1:  $emailLength1")
    println("EmailL Length 2:  $emailLength2")

    // NON-NULL Assertion (!!)
    val certainlyNotNull: String? = "Definitely has a value"

    // forcing non-null throws NPE if wrong
    val length = certainlyNotNull!!.length // Risky!
    println(length)

//     val nullValue: String? = null
//     val crashLength = nullValue!!.length  // CRASH: NullPointerException
//    println(crashLength)

    // Practical Example
    fun processUser(name:String?, age:Int?, email:String?){
        val userName = name?.trim() ?: "Anonymous"
        val userAge = age ?: 0
        val userEmail = email?.lowercase() ?: "no-email@example.com"

        println("Processing: $userName, Age: $userAge, Email: $userEmail ")

        //safe call for conditional logic
        if(name?.isNotEmpty() == true){
            println("Valid name provided")
        }

        //Combining operators
        val emailDomain = email?.substringAfter("@") ?: "Unknown"
        println("Email domain: $emailDomain")
    }

    processUser("  Charlie  ", 30, "charlie123@gmail.com")

    processUser(null, null , null)

    // let function with safe call
    val nullableString: String? = "Hello"

    //only executes if not null
    nullableString?.let {
        println("String length is ${it.length}")
        println("Uppercase : ${it.uppercase()}")
    }

    val nullString: String? = null
    nullString?.let {
        println("This won't print")
    }

}