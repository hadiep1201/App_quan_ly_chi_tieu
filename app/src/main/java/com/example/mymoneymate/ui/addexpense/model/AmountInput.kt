package com.example.mymoneymate.ui.addexpense.model

/**
 * Keypad-driven money amount stored as cents to avoid floating-point issues.
 */
data class AmountInput(
    private val cents: Long = 0L
) {
    fun displayValue(): String {
        val dollars = cents / 100
        val remainder = (cents % 100).toInt()
        return "%d.%02d".format(dollars, remainder)
    }

    fun toDouble(): Double = cents / 100.0

    fun appendDigit(digit: Int): AmountInput {
        require(digit in 0..9)
        val next = cents * 10 + digit
        return if (next > MAX_CENTS) this else AmountInput(next)
    }

    fun appendDecimalPlaceholder(): AmountInput = this

    fun backspace(): AmountInput = AmountInput(cents / 10)

    companion object {
        private const val MAX_CENTS = 999_999_999_99L
    }
}
