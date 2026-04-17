package com.kishan.kotlin_programming.variable
/*
    ### **Exercise 1: Temperature Converter (Beginner)**

    Create a program that converts temperatures between Celsius and Fahrenheit.

    **Requirements:**

    - Store the original temperature as a `val`
    - Use appropriate types (Double for temperatures)
    - Calculate both conversions (C to F and F to C)
    - Use type inference where possible but explicit types where it improves clarity
    - Display results with descriptive messages

    **Think about:** Which values should be `val` vs `var`? What types make sense for temperature values?
*/

fun main() {
    //original temperature
    val originalTemperature : Double =  19.00

// converting celsius to fahrenheit
    var temperatureInCelsius = ((originalTemperature - 32) * 5/9)

// converting fahrenheit to celsius
    var temperatureInFahrenheit = (originalTemperature * 9/5) + 32;



    println("Temperature in Celsius : ${"%.2f".format(temperatureInCelsius)} Temperature in Fahrenheit : $temperatureInFahrenheit" )
}