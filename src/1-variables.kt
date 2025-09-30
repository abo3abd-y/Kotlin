fun main () {
//    this how you declare variables: var
    var name: String = "Abdullah"
    println("Hello, ${name}")
    name = "John"
    println("Hello, $name!")

//    val variables cannot be changed
    val constName: String = "this is val; you cannot reassign again"

    println("You cannot change this variable: $constName")

    val age : Int = 21
    println("I am $age years old.")

//    kotlin is like c/c++ meaning variables can only be used for one data typr


}