package com.kishan.kotlin_programming.kotlin_data_class

data class User(val id:Int, val name:String, val email:String)

fun main() {
    val user1 = User(1, "Alice", "alice@example.com")
    val user2 = User(1, "Alice", "alice@example.com")
    val user3 = User(2, "Bob", "bob@example.com")

    // toString() - automatically generated
    println(user1)  // Output: User(id=1, name=Alice, email=alice@example.com)


    // equals() - compares property values
    println(user1 == user2)  // Output: true (same values)
    println(user1 == user3)  // Output: false (different values)
    println(user1 === user2) // Output: false (different objects in memory)

    // hashCode() - consistent with equals()
    println(user1.hashCode() == user2.hashCode())  // Output: true

    // copy() - create a modified copy
    val user4 = user1.copy(name = "Alicia")
    println(user4)
    println(user1)

    // Using in collections (hashCode() matters here)
    val userSet = setOf(user1, user2, user3)
    println(userSet.size)  // Output: 2 (user1 and user2 are considered equal)

}