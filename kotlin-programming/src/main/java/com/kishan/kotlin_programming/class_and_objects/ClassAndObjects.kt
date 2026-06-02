package com.kishan.kotlin_programming.class_and_objects

// Basic class with primary constructor
class Person(val name: String, var age: Int) {
    // Property with custom getter
    val isAdult: Boolean
        get() = age >= 18

    // Secondary constructor
    constructor(name: String) : this(name, 0)

    // Method
    fun introduce() {
        println("Hi, I'm $name and I'm $age years old.")
    }
}

// Usage
fun main() {
    val person1 = Person("Alice", 25)
    person1.introduce()  // Hi, I'm Alice and I'm 25 years old.
    println(person1.isAdult)  // true

    val person2 = Person("Bob")
    person2.age = 17
    person2.introduce()  // Hi, I'm Bob and I'm 17 years old.
    println(person2.isAdult)  // false
}
