fun main() {
    // For loop with range
    for (i in 1..5) {
        println("Count: $i")
    }

    // For loop with step
    for (i in 0..10 step 2) {
        println("Even number: $i")
    }

    // For loop with collection
    val fruits = listOf("Apple", "Banana", "Cherry")
    for (fruit in fruits) {
        println("I like $fruit")
    }

    // For loop with index
    for (index in fruits.indices) {
        println("Fruit at $index: ${fruits[index]}")
    }

    // While loop
    var count = 0
    while (count < 3) {
        println("Count is $count")
        count++
    }
    // Do-while loop (executes at least once)
    var number = 5
    do {
        println("Number: $number")
        number--
    } while (number > 0)
}