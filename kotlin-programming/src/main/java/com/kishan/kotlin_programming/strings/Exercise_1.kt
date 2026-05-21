package com.kishan.kotlin_programming.strings

import javax.management.monitor.StringMonitor

/*
### **Exercise 1: Invoice Generator (Beginner)**

Create a function that generates a formatted invoice string.

**Requirements:**

- Accept parameters: `customerName`, `invoiceNumber`, `items: List<Item>`, `taxRate: Double`
- Each `Item` should have: `name`, `quantity`, `price`
- Generate a formatted invoice string that includes:
- Invoice header with number and customer name
- List of items with quantities and individual totals (use string templates in a loop or `joinToString`)
- Subtotal (sum of all items)
- Tax amount (calculated from taxRate)
- Grand total
- Use both `$variable` and `${expression}` templates
- Use multi-line strings for formatting
- Include proper alignment and formatting (e.g., prices with 2 decimal places)
- Add a conditional message: "Thank you for your business!" if total > $100, otherwise "We appreciate your purchase!"

**Think about:** How can string templates make the invoice more readable than concatenation?*/

data class Item(
    val name: String,
    val quantity: Int,
    val price: Double
)

fun generateInvoice(
    customerName: String,
    invoiceNumber: String,
    items: List<Item>,
    taxRate: Double
): String {
    // Calculations — all val, pure pipeline
    val subtotal    = items.sumOf { it.price * it.quantity }
    val taxAmount   = subtotal * (taxRate / 100)
    val grandTotal  = subtotal + taxAmount

    // Conditional closing message
    val closingMessage = if (grandTotal > 100)
        "Thank you for your business!"
    else
        "We appreciate your purchase!"

    // Item rows — mapIndexed + joinToString
    val itemRows = items.mapIndexed { index, item ->
        val lineTotal = item.price * item.quantity
        "%-4d | %-20s | %-10d | %10s | %10s".format(
            index + 1,
            item.name,
            item.quantity,
            "%.2f".format(item.price),
            "%.2f".format(lineTotal)
        )
    }.joinToString("\n")

    return """
        |==============================================================================================
        |                                      TAX INVOICE
        |==============================================================================================
        |Invoice No : $invoiceNumber
        |Customer   : $customerName
        |----------------------------------------------------------------------------------------------
        |No.  | Name                 | Quantity   |      Price |      Total
        |----------------------------------------------------------------------------------------------
        |$itemRows
        |----------------------------------------------------------------------------------------------
        |                                               Subtotal : ${"%.2f".format(subtotal)}
        |                                               Tax(${taxRate}%)  : ${"%.2f".format(taxAmount)}
        |                                               Grand Total: ${"%.2f".format(grandTotal)}
        |==============================================================================================
        |                         $closingMessage
        |==============================================================================================
    """.trimMargin()
}

fun main() {
    println(generateInvoice(
        customerName = "Kishan",
        invoiceNumber = "INV-001",
        items = listOf(
            Item("Apple",  4, 50.0),
            Item("Mango",  2, 80.0),
            Item("Banana", 6, 20.0)
        ),
        taxRate = 15.0
    ))
}