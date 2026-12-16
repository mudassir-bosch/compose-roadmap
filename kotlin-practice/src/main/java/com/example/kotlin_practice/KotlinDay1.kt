package com.example.kotlin_practice


fun main_() {
    val name = "Asha"          // val = read-only (prefer this)
    var age = 25               // var = mutable
    age = 26                   // OK
    // name = "Ravi"           // ERROR: val cannot be reassigned

    val price: Double = 19.99  // explicit type
    val count: Int = 10
    val isActive: Boolean = true
    val letter: Char = 'A'
    val big: Long = 10_000_000_000L

    println("Name: $name, next year: ${age + 1}")   // string templates

    val text = """
        Line 1
        Line 2
    """.trimIndent()
    println(text)

    /*Exercise 1: Declare your name, age, and height. " +
     Print: "I am <name>, <age> years old, and will be <age+5> in five years*/

    val my_name = "Mohammed Mudassir Afaq"
    val my_age = 25
    println("I am $my_name, $my_age years old, and will be ${my_age + 5} in five years ")

    val b: String? = "hello"
    val c: String? = null

    println(b?.length)   // 5
    println(c?.length)   // null

    val l_name: String? = "kotlin"
    val empty: String? = null
    println(l_name?.uppercase())
    println(empty?.uppercase())
    println(l_name?.length)
    println(greet(l_name))

    val email: String? = "asha@mail.com"
    email?.let {
        println("Sending mail to $it")   // 'it' is the non-null email
    }
    /*Given val email: String? = null, print the uppercase email if it exists, otherwise "No email".
     Do it two ways: once with ?. and ?:, and once with if/else./
     */
    val email_upper: String? = null
    // ?. and ?:
    println(email_upper?.uppercase() ?: "No email")

// if/else
    if (email_upper != null) {
        println(email_upper.uppercase())
    } else {
        println("No email")
    }

}

fun greet(name: String?): String {
    return "Hello, ${name ?: "Guest"}"
}

fun main() {
    println(add(5, 10))
    println(sub(10, 5))
    println(greet("Asha"))                          // Hello, Asha.
    println(greet("Asha", excited = true))          // Hello, Asha!
    println(greet(greeting = "Hi", name = "Ravi"))  // Hi, Ravi.
    println(isEven(4))
    println(isEven(7))
    println(fullName("Asha", "Rao"))
    println(fullName("Asha", "Rao", "K"))
    println(use_whn())
    println(formatTime(243))
}

fun add(a: Int, b: Int): Int {
    return a + b
}

fun sub(a: Int, b: Int) = a - b

fun greet(name: String, greeting: String = "Hello", excited: Boolean = false): String {
    val end = if (excited) "!" else "."
    return "$greeting, $name$end"
}

/*Write fun isEven(n: Int): Boolean as an expression body. Test with 4 and 7.
Write fun fullName(first: String, last: String, middle: String? = null): String.
 It should return "Asha Rao" without a middle name and "Asha K Rao" with one, with no double space.
  (Hint: you just learned the tool for this.)*/

fun isEven(n: Int): Boolean {
    return n % 2 == 0
}

fun fullName(first: String, last: String, middle: String? = null): String {
    return if (middle != null) "$first $middle $last" else "$first $last"
}

fun use_whn() {
    val day = 3
    val name = when (day) {
        1 -> "Mon"
        2 -> "Tue"
        3 -> "Wed"
        in 4..5 -> "Thu/Fri"     // a range
        else -> "Weekend"
    }
    println(name)   // Wed

    val score = 82
    val grade = when {
        score >= 90 -> "A"
        score >= 75 -> "B"
        else -> "C"
    }
    println(grade)   // B

    fun describe(obj: Any): String = when (obj) {
        is Int -> "Int: $obj"
        is String -> "String of length ${obj.length}"   // smart cast: obj is a String here
        else -> "Unknown"
    }
    println(describe("10"))

    /*FizzBuzz: for 1 to 30, print Fizz for multiples of 3, Buzz for multiples of 5, FizzBuzz for both, otherwise the number.
     Use when. (Hint: check the "both" case first, because the first matching branch wins.)*/
    for (i in 1..30) {
        println(
            when {
                i % 3 == 0 -> "Fizz"
                i % 5 == 0 -> "Buzz"
                i % 15 == 0 -> "FizzBuzz"
                else -> i
            }
        )
    }
}

fun lamda_use() {
    val square = { n: Int -> n * n }
    println(square(5))

    /*Write val multiply: (Int, Int) -> Int and call it with 6 and 7.
Write a lambda val isLong: (String) -> Boolean that is true when the string has more than 5 characters.
Write fun repeatAction(times: Int, action: () -> Unit) that runs action that many times. Call it with a trailing lambda that prints "Playing..." 3 times.
Call applyTo(10) { ... } so the result is 7.
Given val songs = listOf("Intro", "Midnight City", "Outro"), use filter to keep titles longer than 5 characters, and map to turn the titles into uppercase.*/

    val multiply : (Int,Int)-> Int = { a, b -> a * b }
    println(multiply(6, 7))

    val isLong :(String) -> Boolean = {it.length > 5}
    println(isLong("Hello"))
    println(isLong("Hello, World!"))

    fun repeatAction(times: Int, action: () -> Unit) {
        for (i in 1..times) action()
    }
    repeatAction(3) { println("Playing...") }

}

fun formatTime(totalSec: Int): String {
    val minutes = totalSec / 60
    val seconds = totalSec % 60
    return "$minutes:${seconds.toString().padStart(2, '0')}"
}


