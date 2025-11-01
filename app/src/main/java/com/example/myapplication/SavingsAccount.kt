package com.example.myapplication

class SavingsAccount(
    accountNumber : String,
    ownerName : String,
     balance:Double = 0.0)
    : Account(accountNumber, ownerName, balance){
    override fun withdraw(amount: Double): String {
        println("save some more for the starving children you greedy monster")
        return if (amount > 500) {
             "save some more for the starving children you greedy monster"

        } else {
            super.withdraw(amount)
        }
    }
}