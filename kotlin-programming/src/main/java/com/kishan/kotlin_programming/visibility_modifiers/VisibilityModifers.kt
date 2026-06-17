package com.kishan.kotlin_programming.visibility_modifiers

private const val SECRET_KEY = "abdx123"
internal class ConfigManager { }
public  class UserService { }

open class BankAccount(private val accountNumber:String){
    private var balance: Double = 0.0
    protected var transactionHistory = mutableListOf<String>()

    internal  fun getAccountInfo():String {
        return "Account :$accountNumber"
    }

    public fun deposit(amount: Double){
        balance += amount
        transactionHistory.add("Deposited: $amount")
    }

    fun getBalance(): Double = balance
}

class SavingAccount(accountNumber: String): BankAccount(accountNumber){
    fun printHistory(){
        println(transactionHistory)
    }
}

fun main() {
    val bank1 = SavingAccount("385386896")
    bank1.printHistory()
}