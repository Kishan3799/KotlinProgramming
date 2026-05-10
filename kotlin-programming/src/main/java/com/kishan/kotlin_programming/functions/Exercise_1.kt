package com.kishan.kotlin_programming.functions

/*
### **Exercise 1: Flexible Logging System (Beginner)**

Create a logging function that can handle various logging scenarios.

**Requirements:**

- Write a `log` function with these parameters:
- `message: String` (required)
- `level: String` with default value "INFO" (can be "DEBUG", "INFO", "WARN", "ERROR")
- `timestamp: Boolean` with default value `true`
- `includeThreadId: Boolean` with default value `false`
- `prefix: String` with default value `"[LOG]"`
- The function should print formatted log messages
- If `timestamp` is true, prepend current time (use `System.currentTimeMillis()`)
- If `includeThreadId` is true, include thread info (use `Thread.currentThread().id`)
- Create at least 5 different log calls using various combinations of defaults and named arguments
- Create 3 single-expression helper functions:
- `isError(level: String)` - returns true if level is "ERROR"
- `shouldAlert(level: String)` - returns true if level is "ERROR" or "WARN"
- `formatLevel(level: String)` - returns uppercase padded level (e.g., "INFO ", "ERROR")

**Think about:** Which parameters need defaults? When should callers use named arguments?*/

//fun log(
//    message:String,
//    level: String = "INFO",
//    timestamp: Boolean = true,
//    includeThreadId: Boolean = false,
//    prefix:String = "[LOG]"
//){
//
//    val currentTime = if (timestamp) System.currentTimeMillis() else "NO time"
//    val threadId = if(includeThreadId) Thread.currentThread().threadId() else "Not current thread"
//
//    println("============ LOG MESSAGE =================")
//    println(prefix)
//    println("LEVEL : ${formatLevel(level)}")
//    if(shouldAlert(level)) println("\"\uD83D\uDEA8 ALERT: This requires attention!\"")
//    if(isError(level)) println("ERROR: $message")
//    println("Message: $message")
//    println("Current Time: $currentTime")
//    println("Thread ID: $threadId")
//    println("============ END ===========================")
//}

fun log(
    message: String,
    level: String = "INFO",
    timestamp: Boolean = true,
    includeThreadId: Boolean = false,
    prefix: String = "[LOG]"
) {
    val currentTime = if (timestamp) System.currentTimeMillis() else null
    val threadId    = if (includeThreadId) Thread.currentThread().threadId() else null

    println("============ LOG MESSAGE =================")
    println("$prefix [${formatLevel(level)}]")
    currentTime?.let { println("Timestamp : $it") }
    threadId?.let    { println("Thread ID : $it") }
    println("Message   : $message")
    if (shouldAlert(level)) println("🚨 ALERT: This requires attention!")
    if (isError(level))     println("❌ ERROR: Immediate action required!")
    println("==========================================")
}

fun isError(level: String) = level == "ERROR"
fun shouldAlert(level: String) = level == "ERROR" || level == "WARN"
fun formatLevel(level: String) = level.uppercase().padEnd(5)

fun main() {
//    log("App started")                                    // all defaults
//    log("User login failed", level = "ERROR")             // named argument
//    log("Debug info", level = "DEBUG", timestamp = false) // multiple named
//    log("Server warning", level = "WARN", includeThreadId = true)        // add
    log("Custom prefix", level = "INFO", prefix = "[MYAPP]", timestamp = false)
}