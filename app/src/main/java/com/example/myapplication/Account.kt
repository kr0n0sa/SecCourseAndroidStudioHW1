package com.example.myapplication

open class Account ( // არ მახსოვს რომ ეს გვესწავლა, მაგრამ ისე მომეწონა ესე გაკეთებული კონსტრუქტორი, რომ ასე გავაკეთე სხვებიც
    // constructor ის გამოყენებაც ვიცი მაგრამ ეს აჯობებს რადგან საწყისი მნიშვნელობის მითითება აუცილებელი არაა double ისთვის
    val accountNumber: String,
    var ownerName: String,
    private var balance: Double = 0.0  // default value
) {


    fun getBalance() : Double {
        println( balance)
        return balance
    }

    fun deposit(amount : Double): String{
        if (amount > 0) {
            balance += amount
            println( "successfully deposited")
            return("successfully deposited")
        }
        else {
            println("enter a depositable amount")
            return("enter a depositable amount")
        }
    }

    open fun withdraw(amount:Double) : String{
        if( amount > 0 && amount >= balance){
            balance -= amount
            println( "ye just got a handful of cold hard cash in the amount of $amount m'ercan dollars son!" +
                    "now go out and spend it on some liberty bullets or a cold beer you can not drink in public," +
                    "you deserve it!")
            return("ye just got a handful of cold hard cash in the amount of $amount m'ercan dollars son!" +
                    "now go out and spend it on some liberty bullets or a cold beer you can not drink in public," +
                    "you deserve it!")
        }
        else {
            println(" Hobo ahh ")
            return("hobo ahh")}
    }
    fun printInfo() : String{
        println( "Name : $ownerName \n" +
                "balance : $balance \n" +
                "accountNumber : $accountNumber" +
                "friends IRL : 0")
        return("Name : $ownerName \n" +
                "balance : $balance \n" +
                "accountNumber : $accountNumber" +
                "friends IRL : 0")
    }
}