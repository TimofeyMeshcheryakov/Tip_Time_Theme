package com.shcherbakov.tip_time_theme

import org.jetbrains.annotations.TestOnly
import org.junit.Assert.assertEquals
import java.text.NumberFormat
import org.json.Test



class TipCalculatorTests {
    @TestOnly
    fun calculateTip_20PercentNoRoundUp() {
        val amount = 10.00
        val tipPercent = 20.00
        val expectedTip = NumberFormat.getCurrencyInstance().format(2)
        val actualTip = calculateTip(amount = amount, tipPercent = tipPercent, false)
        assertEquals(expectedTip, actualTip)
    }
}