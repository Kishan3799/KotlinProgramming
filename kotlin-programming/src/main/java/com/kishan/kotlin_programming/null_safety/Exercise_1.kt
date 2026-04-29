package com.kishan.kotlin_programming.null_safety

/*
### **Exercise 1: Contact Information Validator (Beginner)**

Create a function that validates and formats contact information.

**Requirements:**

- Accept nullable parameters: `name`, `email`, and `phone`
- Use safe calls to check if each field is not empty after trimming
- Use Elvis operator to provide default values: "No name", "No email", "No phone"
- Return a formatted string showing all contact info
- If email is provided, validate it contains "@" symbol (use safe call)
- If phone is provided, format it to remove spaces and dashes (use safe call)
- Count how many fields are actually provided (not null and not empty)

**Think about:** When do you need `?.` vs `?:` vs `!!`? Can you solve this without using `!!` at all?*/

fun main() {
    val name : String?= "Kishan"
    val email : String? = "Kishan@123gmail.com"
    val phone : String?= "91-8130905701"

   println(createContactInfo(name, email, phone))
}

fun createContactInfo(name:String?, email:String?, phone:String?) : String {

    val validName = name?.trim()?.takeIf { it.isNotEmpty() }
    val validEmail = email?.trim()?.takeIf { it.isNotEmpty() }?.takeIf { it.contains("@") }
    val validPhone = phone?.trim()?.takeIf { it.isNotEmpty() }

    val userName = validName ?: "No Name"
    val userEmail = validEmail ?: "No Email"
    val userPhone = validPhone?.replace("-", "")?.replace(" ", "") ?: "No Phone"

    val fieldCount = listOf(validName, validEmail, validPhone).count { it != null }

    return "User Name : $userName \n User Email : $userEmail \n User Phone : $userPhone \n FieldCount : $fieldCount"

}


