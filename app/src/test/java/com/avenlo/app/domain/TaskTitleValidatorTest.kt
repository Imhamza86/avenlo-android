package com.avenlo.app.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class TaskTitleValidatorTest {
    @Test fun normalizesWhitespace() {
        assertEquals("Read chapter 3", TaskTitleValidator.normalize("  Read   chapter 3  "))
    }
    @Test fun rejectsBlankTitle() {
        assertEquals("Give your task a name.", TaskTitleValidator.validate("   "))
    }
    @Test fun acceptsValidTitle() {
        assertNull(TaskTitleValidator.validate("Revise calculus"))
    }
    @Test fun rejectsLongTitle() {
        assertEquals("Keep the title under 120 characters.", TaskTitleValidator.validate("x".repeat(121)))
    }
}