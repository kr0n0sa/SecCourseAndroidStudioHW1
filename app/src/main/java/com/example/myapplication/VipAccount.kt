package com.example.myapplication

class VipAccount(
    accountNumber : String,
    ownerName : String,
    balance:Double = 0.0)
    : Account(accountNumber, ownerName, balance) {
        var transactionFee : Double = 2.0
        var ThatOneBrandOfShoesThatWouldHaveAnAppropriateNameForThisVariable : Double = balance
    override fun withdraw(amount : Double) : String{
        var totalAmount : Double = amount + transactionFee
        if (ThatOneBrandOfShoesThatWouldHaveAnAppropriateNameForThisVariable > totalAmount){
            ThatOneBrandOfShoesThatWouldHaveAnAppropriateNameForThisVariable -= totalAmount
            println("Oh My Gaawd, you are soo riich, can you buy me a pumpkin spice latte ?")
            return "Oh My Gaawd, you are soo riich, can you buy me a pumpkin spice latte ?"
        }
        else {
            println("sorry lil brokie, i have a boyfriend")
            return "sorry lil brokie, i have a boyfriend"}
    }
}