package com.example

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.assertEquals

class AppTest {
    @Test
    fun greetReturnsExpectedMessage() {
        assertEquals("Hello, World!", App().greet("World"))
    }
}
