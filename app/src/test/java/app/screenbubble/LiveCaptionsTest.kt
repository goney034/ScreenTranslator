package app.screenbubble

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LiveCaptionsTest {
    @Test
    fun helpers() {
        assertEquals("so today we are going to", cleanCaption(listOf("Title", "12:30", "so today we", "are going to")))
        assertTrue(isNewCaption("so today", "so today we are"))
        assertFalse(isNewCaption("so today we are", "today we are."))
        assertFalse(isNewCaption("", ""))
        val (top, bottom) = captionBand(1080, 2400, 3f)
        assertEquals(0 to 751, top to bottom)
        assertEquals(594 to 1080, captionBand(2400, 1080, 3f))
    }
}
