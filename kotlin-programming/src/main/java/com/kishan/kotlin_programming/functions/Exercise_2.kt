package com.kishan.kotlin_programming.functions

import javax.swing.text.PasswordView
import kotlin.math.min

/*
* ### **Exercise 2: Form Validation Builder (Intermediate)**

Build a flexible form validation system using functions with default parameters.

**Requirements:**

- Create a `validate` function with these parameters:
    - `value: String` (required)
    - `fieldName: String` (required)
    - `minLength: Int` with default `0`
    - `maxLength: Int` with default `Int.MAX_VALUE`
    - `required: Boolean` with default `true`
    - `pattern: String?` with default `null` (regex pattern)
    - `customValidator: ((String) -> Boolean)?` with default `null`
- Function returns a `ValidationResult` data class with: `isValid: Boolean`, `errors: List<String>`
- Implement these as single-expression functions:
    - `isValidEmail(email: String)` - basic email validation
    - `isValidPhone(phone: String)` - checks if phone contains only digits and specific chars
    - `isStrongPassword(password: String)` - at least 8 chars, contains digit and letter
- Create a `validateForm` function that takes multiple field validations and returns combined results
- Test with at least 5 different validation scenarios:
    - Required field that can't be empty
    - Email with pattern validation
    - Password with custom validator
    - Optional field with length limits
    - Field with multiple validation rules

**Challenge:** Can you design the API so validation rules are easily composable?
* */

data class ValidationResult(
    val isValid: Boolean,
    val errors: List<String>
)


fun validate(
    value:String,
    fieldName:String,
    minLength:Int = 0,
    maxLength: Int = Int.MAX_VALUE,
    required: Boolean=true,
    pattern:String? = null,
    customValidator: ((String) -> Boolean)? = null
) : ValidationResult {
    val errors = mutableListOf<String>()

    if (required && value.isBlank())
        errors.add("$fieldName is required")
    if (value.length < minLength)
        errors.add("$fieldName is too short")
    if (value.length > maxLength)
        errors.add("$fieldName is too long")
    if (pattern != null && !value.matches(Regex(pattern)))
        errors.add("$fieldName has invalid format")
    if (customValidator != null && !customValidator(value))
        errors.add("$fieldName failed custom validation")

    return ValidationResult(isValid = errors.isEmpty(), errors = errors)


}

fun isValidEmail(email:String) = email.matches(regex = Regex("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$"))
fun isValidPhone(phone:String) = phone.matches(regex = Regex(pattern = "^\\+([0-9]{1,4})[-\\s]?([0-9]{7,15})$"))
fun isStrongPassword(password:String) = password.length > 8 && password.matches(regex = Regex("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@\$!%*?&])[A-Za-z\\d@\$!%*?&]{8,}\$"))

fun validateForm(vararg results: ValidationResult): ValidationResult{
    val allErrors = results.flatMap { it.errors }
    val isFormValid = results.all { it.isValid }
    return ValidationResult(isFormValid, allErrors)
}

fun main() {
    val nameResult = validate(
        value = "",
        fieldName = "Name",
        required = true
    )
    println("Test 1 - Empty Required Field")
    println("Valid: ${nameResult.isValid}")
    println("Errors: ${nameResult.errors}")
    println()

    val emailResult = validate(
        value = "kishan@gmail.com",
        fieldName = "Email",
        customValidator = { isValidEmail(it)}
    )
    println("Test 2 - Email Pattern Validation")
    println("Valid: ${emailResult.isValid}")
    println("Errors: ${emailResult.errors}")
    println()

    val passwordResult = validate(
        value = "kishan123",
        fieldName = "Password",
        customValidator = {isStrongPassword(it)}
    )
    println("Test 3 - Password Custom Validator")
    println("Valid: ${passwordResult.isValid}")
    println("Errors: ${passwordResult.errors}")
    println()

    val bioResult = validate(
        value = "Hi",
        fieldName = "Bio",
        required = false,
        minLength = 10,
        maxLength = 200
    )
    println("Test 4 - Optional Field Length Limits")
    println("Valid: ${bioResult.isValid}")
    println("Errors: ${bioResult.errors}")
    println()

    val phoneResult = validate(
        value = "+91-8130905701",
        fieldName = "Phone",
        required = true,
        customValidator = { isValidPhone(it)}
    )
    println("Test 5 - Phone Multiple Rules")
    println("Valid: ${phoneResult.isValid}")
    println("Errors: ${phoneResult.errors}")
    println()

    println("=============== Form Validation Result =======================")
    val formResult = validateForm(
        nameResult,
        emailResult,
        passwordResult,
        bioResult,
        phoneResult
    )
    println("Form Valid  : ${formResult.isValid}")
    println("All Errors  : ${formResult.errors}")
}