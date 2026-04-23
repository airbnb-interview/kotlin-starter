package com.example

class App {
    fun greet(name: String): String = "Hello, $name!"
}

fun main() {
    println(App().greet("World"))
}
