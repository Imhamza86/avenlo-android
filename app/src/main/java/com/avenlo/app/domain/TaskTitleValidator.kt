package com.avenlo.app.domain

/** Normalizes task names and keeps invalid input out of the persistence layer. */
object TaskTitleValidator {
    const val MAX_LENGTH = 120
    fun normalize(title: String) = title.trim().replace(Regex("\\s+"), " ")
    fun validate(title: String): String? {
        val value = normalize(title)
        return when {
            value.isEmpty() -> "Give your task a name."
            value.length > MAX_LENGTH -> "Keep the title under $MAX_LENGTH characters."
            else -> null
        }
    }
}