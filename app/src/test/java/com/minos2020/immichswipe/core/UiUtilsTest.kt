package com.minos2020.immichswipe.core

import org.junit.Assert.assertEquals
import org.junit.Test

class UiUtilsTest {

    @Test
    fun `speed multiplier must trim trailing decimal zeros`() {
        assertEquals("3", formatSpeedMultiplier(3.0f))
        assertEquals("2", formatSpeedMultiplier(2.0f))
        assertEquals("1.5", formatSpeedMultiplier(1.5f))
        assertEquals("1.25", formatSpeedMultiplier(1.25f))
        assertEquals("4", formatSpeedMultiplier(4f))
    }
}
