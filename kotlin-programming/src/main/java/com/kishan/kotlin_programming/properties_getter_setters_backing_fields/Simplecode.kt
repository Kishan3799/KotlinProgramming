package com.kishan.kotlin_programming.properties_getter_setters_backing_fields

class Temperature {
    var celsius: Double = 0.0
        set(value) {
            if (value < -273.15) {
                println("Temperature cannot below absolute zero!")
                field = -273.15
            } else {
                field = value
            }
        }

    val fahrenheit:Double
        get() = celsius * 9/5 + 32

    var name: String = ""
        get() = field.uppercase()
        set(value) {
            field = value.trim()
        }



}

fun main() {
    val temp = Temperature()
    temp.celsius = 25.0
    println("${temp.celsius}°C = ${temp.fahrenheit}°F")

    temp.celsius = -300.0
    println("Celsius: ${temp.celsius}")

    temp.name = "  room temperature  "
    println("Name : ${temp.name}")


}