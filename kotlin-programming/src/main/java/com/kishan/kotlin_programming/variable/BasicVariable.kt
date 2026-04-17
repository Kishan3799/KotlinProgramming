package com.kishan.kotlin_programming.variable

fun main() {
//    val immutable reference
    val pi = 3.14159                // type inference
    val appName : String = "MyApp"  // explicit type annotation
    val isActive = false            // type inference

    //pi = 3.14                     // Error : val cannot be reassigned

    //var mutable reference
    var score = 0                   // Type inferred as int
    score = 10                      // OK: var can be reassigned
    score = score + 10              // OK : can modify and reassign
    println("Score: $score")        // Output : Score : 20

    //score = "fifteen"               //Type mismatch (int vs string)

    // Type inference with different type
    val count = 42                  // Int
    val price = 19.99               // Double
    val initial = 'K'               // Char
    val message = "Hello"           // String
    val isValid = false             // Boolean

    //Explicit type when needed
    val percentage : Double = 5.0 // makes intention clear
    val largeNumber : Long = 9999999999L //L suffix  for long
    val smallNumber : Float = 3.14f     // f suffix for Float

    // Using calculation
    var total = 100
    val discount = 0.15
    total = (total * (1-discount)).toInt()
    println("Final Total : $total")

}