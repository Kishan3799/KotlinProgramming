package com.kishan.kotlin_programming.collections_in_kotlin

fun main() {
    /* =========== List =================*/

    val fruits = listOf("apple", "banana", "cherry", "apple")
    println("Fruits: $fruits")
    println("First Fruits: ${fruits[0]}")
    println("Size: ${fruits.size}")

    //mutable List
    val mutableFruits = mutableListOf("apple", "banana")
    mutableFruits.add("cherry") //add element
    mutableFruits.add(0, "apricot") //insert at index
    mutableFruits[1] = "avocado" // modified by index
    mutableFruits.remove("banana")
    println("Mutable Fruit: $mutableFruits")

    //converting between types
    val readOnlyView:List<String> = mutableFruits

    //Upcast to read only
    //readOnlyView.add("x") gives error

    val newMutable = fruits.toMutableList()
    newMutable.add("date")
    println("Original unchanged: $fruits")
    println("New mutable : $newMutable")

    // ========== SETS: Unique element, no order guarantee ===========
    // Immutable set (automatically removes duplicates)
    val numbers = setOf(1,2,3,4,5,6,6,3,2)
    println("Numbers set: $numbers")

    println("Contains 3: ${3 in numbers}")
    println("Contains 7: ${7 in numbers}")

    // Mutable Set
    val mutableNumbers = mutableSetOf(1,2,3)
    val value = mutableNumbers.add(4)
    val value2 = mutableNumbers.add(2)
    mutableNumbers.remove(1)
    println("Mutable numbers: $mutableNumbers")

    // Set operation
    val setA = setOf(1,2,3,4)
    val setB = setOf(3,4,5,6)
    println("Union:  ${setA + setB}")
    println("Intersection: ${setA.intersect(setB)}")
    println("Difference: ${setA - setB}")

    //============== MAPS: KEY -VALUE PAIRS =================
    // immutable Map
    val ages = mapOf(
        "Alice" to 25,
        "Bob" to 30,
        "Charlie" to 35
    )
    println("Ages: $ages")
    println("Alice's age: ${ages["Alice"]}")
    println("David's age: ${ages["David"]}")
    println("David's age: ${ages.getOrDefault("David", 0)}")

    //Accessing Keys and values
    println("Names: ${ages.keys}")
    println("All ages: ${ages.values}")

    // Checking existence
    println("Has Alice: ${"Alice" in ages}")
    println("Has David: ${ages.containsKey("David")}")

    // Mutable Map
    val mutableAges = mutableMapOf("Alice" to 25, "Bob" to 30)
    mutableAges["Charlie"] = 35
    mutableAges["Alice"] = 26
    mutableAges.remove("Bob")
    mutableAges.putIfAbsent("David", 49) // add only if key doesn't exists
    println("Mutable ages: $mutableAges")

    val emptyList = emptyList<String>()
    val emptyMutableList = mutableListOf<String>()
    val emptySet = emptySet<Int>()
    val emptyMap = emptyMap<String, Int>()

    // Practical Example

    //Building a collection incrementally
    fun getEvenNumbers(limit:Int):List<Int> {
        val result = mutableListOf<Int>()
        for (i in 1..limit) {
            if(i % 2 == 0){
                result.add(i)
            }
        }
        return result
    }

    println("Even numbers: ${getEvenNumbers(10)}")

    //Remove duplicates with set
    val duplicateList = listOf(1,2,3,2,3,3,4)
    val uniqueItem = duplicateList.toSet()
    println("Unique: $uniqueItem")

    //Counting occurrence with map
    fun countWords(text:String): Map<String, Int> {
        val counts = mutableMapOf<String, Int>()
        for (word in text.split(" ")){
            counts[word] = counts.getOrDefault(word, 0) + 1
        }
        return counts
    }

    println("Word counts: ${countWords("hello world hello kotlin world")}")

    // Nested Collections
    //List of lists
    val matrix = listOf(
        listOf(1,2,3),
        listOf(4,5,6),
        listOf(7,8,9)
    )
    println("Matrix[1][2]: ${matrix[1][2]}")

    // Map of Lists
    val userGroups = mapOf(
        "admins" to listOf("Alice", "Bob"),
        "users" to listOf("Charlie", "David", "Eve"),
        "guests" to listOf("Frank")
    )
    println("Admins: ${userGroups["admins"]}")

    // ===== COLLECTION HIERARCHY =====

    // MutableList IS-A List
    val mutable: MutableList<String> = mutableListOf("a", "b")
    val readOnly: List<String> = mutable  // Upcast works
    // val cantDowncast: MutableList<String> = readOnly  // ERROR: Can't downcast

    // This means you can pass MutableList to function expecting List
    fun printList(list: List<String>) {
        println(list)
    }
    printList(mutableFruits)  // Works fine

    // ===== IMPORTANT: IMMUTABLE IS INTERFACE, NOT GUARANTEE =====

    val mutableSource = mutableListOf(1, 2, 3)
    val readOnlyRef: List<Int> = mutableSource  // Both reference same data

    println("Read-only view: $readOnlyRef")  // [1, 2, 3]
    mutableSource.add(4)  // Modify through mutable reference
    println("Read-only view changed: $readOnlyRef")  // [1, 2, 3, 4]
    // The "immutable" reference sees the change!


    // ===== TYPE INFERENCE WITH COLLECTIONS =====

    val inferredList = listOf(1, 2, 3)  // Type: List<Int>
    val inferredMutable = mutableListOf(1, 2, 3)  // Type: MutableList<Int>

    // Mixed types infer common supertype
    val mixed = listOf(1, "two", 3.0)  // Type: List<Any>


    // ===== COMMON PATTERNS =====

    // Pattern 1: Build mutable, return immutable
    fun buildList(): List<String> {
        val temp = mutableListOf<String>()
        // ... complex building logic
        temp.add("item1")
        temp.add("item2")
        return temp  // Return as List
    }

    // Pattern 2: Defensive copy
    class UserManager {
        private val users = mutableListOf<String>()

        fun addUser(name: String) {
            users.add(name)
        }

        // Return immutable view to prevent external modification
        fun getUsers(): List<String> = users.toList()  // Return copy
    }

    val manager = UserManager()
    manager.addUser("Alice")
    val userList = manager.getUsers()
    // userList.add("Bob")  // ERROR: Can't modify returned list

    // Pattern 3: Transform collections (functional style)
    val original = listOf(1, 2, 3, 4, 5)
    val doubled = original.map { it * 2 }  // Creates new list
    val filtered = original.filter { it > 2 }  // Creates new list
    println("Original: $original")  // Unchanged
    println("Doubled: $doubled")
    println("Filtered: $filtered")

}