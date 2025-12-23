package com.sample.devtrack2

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun addition_isCorrect() {
        assertEquals(4, 2 + 2)
    }

    @Test
    fun subtraction_isCorrect() {
        assertEquals(2, 4 - 2)
    }

    @Test
    fun multiplication_isCorrect() {
        assertEquals(6, 2 * 3)
    }

    @Test
    fun division_isCorrect() {
        assertEquals(2, 6 / 3)
    }

    @Test
    fun stringNotNull() {
        val testString = "DevTrack2"
        assertNotNull(testString)
    }

    @Test
    fun stringContains() {
        val testString = "DevTrack2 App"
        assertTrue(testString.contains("DevTrack"))
    }

    @Test
    fun booleanTrue() {
        val isTrue = true
        assertTrue(isTrue)
    }

    @Test
    fun booleanFalse() {
        val isFalse = false
        assertFalse(isFalse)
    }
}
