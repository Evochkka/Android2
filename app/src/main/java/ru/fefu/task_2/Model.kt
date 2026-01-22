package ru.fefu.task_2

import java.time.LocalDateTime
import java.util.UUID

data class Calculation(
    val id: String = UUID.randomUUID().toString(),
    val totalAmount: Double,
    val peopleCount: Int,
    val tipPercent: Double,
    val date: LocalDateTime = LocalDateTime.now()
) {
    val tipAmount: Double get() = totalAmount * (tipPercent / 100)
    val totalWithTip: Double get() = totalAmount + tipAmount
    val perPerson: Double get() = totalWithTip / peopleCount
}
