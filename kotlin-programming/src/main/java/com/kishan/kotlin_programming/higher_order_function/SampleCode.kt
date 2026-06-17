package com.kishan.kotlin_programming.higher_order_function

fun calculate(x:Int, y:Int, operation:(Int, Int) -> Int) : Int {
    return operation(x, y)
}

fun main() {
    val sum = calculate(5,4) {a,b -> a+b}
    val product = calculate(5,3) {a,b -> a * b}

    println("Sum: $sum")
    println("Product: $product")

    fun createMultiplier(factor:Int): (Int) -> Int {
        return {number -> number * factor}
    }

    val double = createMultiplier(2)
    val triple = createMultiplier(3)

    println(double(5))  // Output: 10
    println(triple(5))  // Output: 15

    val numbers = listOf(1, 2, 3, 4, 5)
    val doubled = numbers.map { it * 2 }
    val evens = numbers.filter { it % 2 == 0 }

    println("Doubled: $doubled") // Output: Doubled: [2, 4, 6, 8, 10]
    println("Evens: $evens")     // Output: Evens: [2, 4]
}