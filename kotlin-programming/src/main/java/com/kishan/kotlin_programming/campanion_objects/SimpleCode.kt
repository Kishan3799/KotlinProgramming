package com.kishan.kotlin_programming.campanion_objects

import javax.management.monitor.StringMonitor

class User private constructor(
    val id: String,
    val username: String,
    val email: String
) {
    companion object {
        const val MIN_USERNAME_LENGTH = 3

        private var userCount = 0

        fun create(username: String, email:String): User? {
            if(username.length < MIN_USERNAME_LENGTH) {
                println("Username too short!")
                return null
            }
            userCount++
            return  User(
                id = "User_$userCount",
                username = username,
                email = email
            )
        }

        fun isValidEmail(email: String): Boolean {
            return email.contains("@") && email.contains(".")
        }

        fun getTotalUser(): Int = userCount
    }

    override fun toString(): String {
        return "User(id='$id'. username='$username'. email='$email')"
    }
}

fun main() {
    println("Minimum username length: ${User.MIN_USERNAME_LENGTH}")

    val user1 = User.create("alice", "alice@example.com")
    val user2 = User.create("bob", "bob@example.com")
    println(user1)
    println(user2)

    println("Valid email? ${User.isValidEmail("test@test.com")}")

    println("Total user account created: ${User.getTotalUser()}")

}
