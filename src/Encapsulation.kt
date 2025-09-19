fun main() {
   val b1:Account = Account("12344")
      println(b1)
}
open class Account (private val accountNumber :String){
    private var balance = 100.0
  fun getBalance():Double{
        return balance
    }
    fun getAccountNumber(): String{
        return accountNumber
    }
    override fun toString(): String {
        return "Account(Balance: $balance), Account: $accountNumber"
    }

}
