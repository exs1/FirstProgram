fun main( ){
    val account1 = Accounts(1,10.23, true)
    val  account2 = Accounts(24,34.34, false)
    val account3 = Accounts(45, 50.0, true)
    // toString
    println(account1)
    println(account2)
    println(account3)
    //equal() comparison
    println(account1==account2)
    println(account1==account3)
    println(account2==account3)
    // copy() modification
    val accountUpdated = account1.copy(isActive = false)
    println(accountUpdated)

}
// Data Class only used to hold data
// Must be one attribute
// data class introduce in version 1.91
// Client/Server Articheture and How JSON work
data class Accounts(var accountNumer: Int, var balance: Double, val isActive: Boolean)