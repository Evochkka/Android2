package ru.fefu.task_2

import java.math.BigDecimal
import java.math.RoundingMode
import java.time.LocalDateTime
import java.util.UUID

data class Calculation(
    val id: String = UUID.randomUUID().toString(),
    val totalAmount: BigDecimal,
    val peopleCount: Int,
    val tipPercent: BigDecimal,
    val date: LocalDateTime = LocalDateTime.now()
) {
    val tipAmount: BigDecimal
        get() = totalAmount.multiply(tipPercent)
            .divide(BigDecimal(100), 2, RoundingMode.HALF_UP)

    val totalWithTip: BigDecimal
        get() = totalAmount.add(tipAmount)

    val perPerson: BigDecimal
        get() = if (peopleCount > 0) {
            totalWithTip.divide(BigDecimal(peopleCount), 2, RoundingMode.HALF_UP)
        } else BigDecimal.ZERO
}
