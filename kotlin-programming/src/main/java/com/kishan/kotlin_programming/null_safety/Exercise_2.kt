package com.kishan.kotlin_programming.null_safety

/*
### **Exercise 2: Shopping Cart with Optional Discounts (Intermediate)**

Build a shopping cart system that handles optional discount codes and customer information.

**Requirements:**

- Create a `CartItem` data class with: `name: String`, `price: Double`, `quantity: Int`
- Create a `Customer` data class with: `name: String`, `email: String?`, `loyaltyPoints: Int?`
- Write a function that calculates total price with these parameters:
- `items: List<CartItem>`
- `discountCode: String?` (if provided and valid, apply 10% discount)
- `customer: Customer?` (if has loyalty points, apply $1 off per 100 points)
- `giftMessage: String?` (if provided, add $5 gift wrap fee)
- Valid discount codes are: "SAVE10", "WELCOME", "HOLIDAY"
- Handle all nullable values safely without using `!!`
- Return a detailed breakdown string showing: subtotal, discounts applied, gift wrap fee (if any), final total
- Use safe calls to access customer email and loyalty points
- Use Elvis operator for default values

**Challenge:** Can you chain operations elegantly using `?.let { }` blocks?*/

//1. CartItem(name = "Shirt" , 450.00, 2)
//2. CartItem(name = "Pant" , 350.00, 2)
//3. CartItem(name = "T-Shirt" , 150.00, 3)

// Customer(name="Kishan", email="", loyaltyPoints = 0)
// Customer(name="Kishan", "kishan123@gmail.com", 0)
// Customer(name="Kishan", "kishan123@gmail.com", 100)


// creating a CartItem Model
data class CartItem(
    val name: String = "",
    val price: Double = 0.0,
    val quantity: Int = 0
)

// creating a Customer Model
data class Customer(
    val name:String = "",
    val email:String? = "",
    val loyaltyPoints: Int? = 0
)

//fun totalPriceOfCart(items:List<CartItem>, discountCode:String?, customer: Customer?, giftMessage:String?) : String{
//
//    val validDiscountCode = listOf("SAVE10", "WELCOME", "HOLIDAY")
//
//    val subTotal = items.sumOf { it.price * it.quantity }
//    //If discount is available
//    val discountValue = discountCode?.let {
//        if (it in validDiscountCode) subTotal * 0.1 else 0.0
//    } ?: 0.0
//
//    //if LoyaltyPoints are applicable
//    val loyaltyReward = customer?.loyaltyPoints?.let { it / 100 } ?: 0
//
//    val giftFee = giftMessage?.trim()?.takeIf { it.isNotEmpty() }?.let { 5.0 } ?: 0.0
//    val grandTotal = subTotal - discountValue - loyaltyReward + giftFee
//
//
//    return """
//       =============== Cart total =======================
//       subtotal : $subTotal
//       discount available if Code is valid: $discountValue
//       loyalty reward point: $loyaltyReward
//       Gift wrap fee : $giftFee
//       Final Total : $grandTotal
//    """.trimIndent()
//}

fun totalPriceOfCart(
    items: List<CartItem>,
    discountCode: String?,
    customer: Customer?,
    giftMessage: String?
): String {

    val validDiscountCodes = listOf("SAVE10", "WELCOME", "HOLIDAY")

    // val — computed once, never changes
    val subTotal = items.sumOf { it.price * it.quantity }

    // val — determined once from discountCode
    val discountValue = discountCode?.let {
        if (it in validDiscountCodes) subTotal * 0.1 else 0.0
    } ?: 0.0

    // val — determined once from loyaltyPoints
    val loyaltyReward = customer?.loyaltyPoints?.let { it / 100 } ?: 0

    // val — determined once from giftMessage
    val giftFee = giftMessage?.trim()?.takeIf { it.isNotEmpty() }?.let { 5.0 } ?: 0.0

    // val — final calculation
    val grandTotal = subTotal - discountValue - loyaltyReward + giftFee

    return """
        =============== Cart Total =======================
        Subtotal        : $$subTotal
        Discount        : -$$discountValue
        Loyalty Reward  : -$$loyaltyReward
        Gift Wrap Fee   : +$$giftFee
        ──────────────────────────────────────────────────
        Final Total     : $$grandTotal
    """.trimIndent()
}

fun main() {
    val listItem = listOf(
        CartItem(name = "Shirt",   price = 450.00, quantity = 2),
        CartItem(name = "Pant",    price = 350.00, quantity = 2),
        CartItem(name = "T-Shirt", price = 150.00, quantity = 3)
    )

    val customer1 = Customer(
        name = "Kishan",
        email = "kishan123@gmail.com",
        loyaltyPoints = 100
    )

    val shoppingCart = totalPriceOfCart(
        items = listItem,
        discountCode = "SAVE10",
        customer = customer1,
        giftMessage = "This Special Gift for YOU"
    )

    println(shoppingCart)
}