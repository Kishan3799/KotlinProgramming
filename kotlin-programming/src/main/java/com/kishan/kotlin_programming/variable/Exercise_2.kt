package com.kishan.kotlin_programming.variable

/*
*  Exercise 2: Shopping Cart Calculator (Intermediate)**

Build a simple shopping cart that calculates a final price.

**Requirements:**

- Start with an initial cart total (should this be `val` or `var`?)
- Apply a discount percentage
- Add shipping cost based on a threshold (free shipping over $50)
- Apply sales tax
- Use at least 4 different variable declarations
- Include at least 2 Boolean checks (e.g., is eligible for free shipping?)
- Make conscious decisions about `val` vs `var` for each variable

**Think about:** Which values naturally need to change during execution? Which ones should be fixed?
* */

fun main() {
    // My Solution
//    val itemPrice1: Float = 3.0f
//    val itemPrice2: Float = 5.0f
//
//    val item1Quantity: Int = 10
//    val item2Quantity: Int = 5
//
//    val cartSubTotal: Float = (itemPrice1 * item1Quantity) + (itemPrice2 * item2Quantity)
//
//    val discountPercentage = 0.05f
//    val salesTax = 0.06f
//
//    val shippingCost = 10.0f
//
//    val freeShippingIsEligible: Boolean = cartSubTotal > 50
//
//    val discountValue = cartSubTotal * discountPercentage
//    val priceAfterDiscount = (cartSubTotal - discountValue)
//    val taxValue = priceAfterDiscount * salesTax
//    val finalPrice = priceAfterDiscount + taxValue
//
//    val cartTotal = if (freeShippingIsEligible) finalPrice else finalPrice + shippingCost
//
//    if(freeShippingIsEligible){
//        print("Total Cost of Cart with $0 shipping cost $$cartTotal")
//    }else {
//        print("Total Cost of cart with $10 shipping Cost $$cartTotal")
//    }

    //Senior like Solution
    // Item catalog — val because prices don't change
    val itemPrice1 = 3.0f
    val itemPrice2 = 5.0f
    val item1Quantity = 10
    val item2Quantity = 5

    // Cart calculations — all val, pure pipeline
    val cartSubTotal = (itemPrice1 * item1Quantity) + (itemPrice2 * item2Quantity)

    val discountPercentage = 0.05f
    val salesTax = 0.06f
    val shippingCost = 10.0f
    val freeShippingThreshold = 50.0f

    val isFreeShipping = cartSubTotal > freeShippingThreshold

    val priceAfterDiscount = cartSubTotal * (1 - discountPercentage)
    val priceAfterTax = priceAfterDiscount * (1 + salesTax)
    val cartTotal = if (isFreeShipping) priceAfterTax else priceAfterTax + shippingCost

    // Output
    val shippingLabel = if (isFreeShipping) "FREE" else "$$shippingCost"
    println("Subtotal:  $$cartSubTotal")
    println("Discount:  ${discountPercentage * 100}%")
    println("Tax:       ${salesTax * 100}%")
    println("Shipping:  $shippingLabel")
    println("─────────────────────")
    println("Total:     $$cartTotal")
}

