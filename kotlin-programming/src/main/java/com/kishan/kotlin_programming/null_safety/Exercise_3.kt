package com.kishan.kotlin_programming.null_safety

/*
### **Exercise 3: Nested Data Processor with Multiple Null Checks (Advanced)**

Create a system that processes nested organizational data with many optional fields.

**Requirements:**

- Create these data classes:
- `Address` with: `street: String?`, `city: String?`, `state: String?`, `zipCode: String?`
- `Department` with: `name: String`, `manager: String?`, `location: Address?`
- `Employee` with: `id: String`, `name: String`, `email: String?`, `department: Department?`, `supervisor: Employee?` (nullable recursive reference!)
- Write a function `getEmployeeFullInfo(employee: Employee?): String` that returns a formatted string containing:
- Employee name or "Unknown Employee"
- Employee email or "No email on file"
- Department name or "No department"
- Department manager or "No manager assigned"
- Full address (all four fields) or "No address available"
- Supervisor's name or "No supervisor"
- Supervisor's department or "N/A"
- Handle the case where the employee itself might be null
- Use safe call chaining for deeply nested properties (e.g., `employee?.department?.location?.city`)
- Implement at least 3 different combinations of `?.`, `?:`, and `.let { }`
- CONSTRAINT: You may use `!!` ONLY ONCE in the entire function (if at all) and must justify it with a comment

**Think about:** How does nullability propagate through nested objects? What happens when you chain multiple safe calls?*/

data class Address(
    val street:String?,
    val city:String?,
    val state:String?,
    val zipCode:String?,
)

data class Department(
    val name:String?,
    val manager:String?,
    val location: Address?
)

data class Employee(
    val id:String?,
    val name:String?,
    val email:String?,
    val department: Department?,
    val supervisor: Employee?,
)

//fun getEmployeeFullInfo(employee: Employee?): String {
//
//    val nameOfEmployee = employee?.name ?: "Unknown Employee"
//    val emailOfEmployee = employee?.email ?: "No email on file"
//    val nameOfDepartment = employee?.department?.name ?: "NO Department"
//    val departmentManager = employee?.department?.manager ?: "No manager assigned"
//    val employeeFullAddress = employee?.department?.location?.let {addr->
//        "${addr.street ?: "N/A"}, ${addr.city ?: "N/A"}, ${addr.state ?: "N/A"} - ${addr.zipCode ?: "N/A"}"
//    } ?: "NO address available"
//    val supervisorName = employee?.supervisor?.let { sup ->
//        sup.name
//    } ?: "No supervisor"
//
//    val supervisorDepartment = employee?.supervisor?.department?.let { dept ->
//        dept.name
//    } ?: "N/A"
//
//    return """
//        ================== EMPLOYEE INFO =======================
//            Employee name               : $nameOfEmployee
//            Employee email              : $emailOfEmployee
//            Department name             : $nameOfDepartment
//            Department manager          : $departmentManager
//            Address                     : $employeeFullAddress
//            Supervisor's name           : $supervisorName
//            Supervisor's Department     : $supervisorDepartment
//        ========================================================
//
//    """.trimIndent()
//}

fun getEmployeeFullInfo(employee: Employee?): String {

    // Level 1 — direct fields with Elvis
    val name  = employee?.name  ?: "Unknown Employee"
    val email = employee?.email ?: "No email on file"

    // Level 2 — one hop deep chaining
    val departmentName    = employee?.department?.name    ?: "No department"
    val departmentManager = employee?.department?.manager ?: "No manager assigned"

    // Level 3 — deep chain + .let to unpack Address object
    val fullAddress = employee?.department?.location?.let { addr ->
        listOf(addr.street, addr.city, addr.state, addr.zipCode).joinToString(", ") { it ?: "N/A" }
    } ?: "No address available"

    // Level 4 — recursive reference (Employee inside Employee)
    val supervisorName = employee?.supervisor?.let { it.name } ?: "No supervisor"
    val supervisorDept = employee?.supervisor?.department?.let { it.name } ?: "N/A"

    return """
        ================== EMPLOYEE INFO =======================
        Employee Name        : $name
        Email                : $email
        Department           : $departmentName
        Manager              : $departmentManager
        Address              : $fullAddress
        Supervisor           : $supervisorName
        Supervisor's Dept    : $supervisorDept
        =========================================================
    """.trimIndent()
}

fun main() {
    // Address examples
    val address1 = Address(
        street = "123 Main Street",
        city = "New York",
        state = "NY",
        zipCode = "10001"
    )

    val address2 = Address(
        street = null,       // missing street
        city = "Delhi",
        state = "DL",
        zipCode = null       // missing zipcode
    )

// Department examples
    val department1 = Department(
        name = "Engineering",
        manager = "Rahul Sharma",
        location = address1
    )

    val department2 = Department(
        name = "Design",
        manager = null,      // no manager assigned
        location = null      // no address
    )

// Supervisor (is itself an Employee — recursive!)
    val supervisor = Employee(
        id = "EMP001",
        name = "Amit Verma",
        email = "amit@company.com",
        department = department1,
        supervisor = null    // supervisor has no supervisor
    )

// Full employee — everything provided
    val employee1 = Employee(
        id = "EMP002",
        name = "Kishan",
        email = "kishan@company.com",
        department = department1,
        supervisor = supervisor
    )

// Partial employee — many nulls
    val employee2 = Employee(
        id = "EMP003",
        name = "Priya",
        email = null,            // no email
        department = department2, // department with no manager/address
        supervisor = null         // no supervisor
    )

// Worst case — almost everything null
    val employee3 = Employee(
        id = "EMP004",
        name = "Rahul",
        email = null,
        department = null,   // no department at all
        supervisor = null
    )

// Nuclear case — employee itself is null
    val employee4: Employee? = null

    val employeeDetail = getEmployeeFullInfo(employee4)
    println(employeeDetail)
}