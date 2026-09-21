package com.minos2020.immichswipe.core.reminder

import com.minos2020.immichswipe.core.ReminderInterval
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class ReminderSchedulerTest {

    @Test
    fun `random delay stays within the interval range`() {
        val random = Random(42)
        ReminderInterval.entries.forEach { interval ->
            repeat(1000) {
                val hours = ReminderScheduler.randomDelayHours(interval, random)
                assertTrue(hours >= interval.minDays * 24)
                assertTrue(hours <= interval.maxDays * 24)
            }
        }
    }

    @Test
    fun `random delay is not constant`() {
        val random = Random(1)
        val delays = List(50) { ReminderScheduler.randomDelayHours(ReminderInterval.OFTEN, random) }.toSet()
        assertTrue(delays.size > 1)
    }

    @Test
    fun `interval ranges are 1-2 weeks and 3-5 weeks`() {
        assertEquals(7L to 14L, ReminderInterval.OFTEN.minDays to ReminderInterval.OFTEN.maxDays)
        assertEquals(21L to 35L, ReminderInterval.RARELY.minDays to ReminderInterval.RARELY.maxDays)
    }
}
