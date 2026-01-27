package ru.fefu.task_2

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import java.math.BigDecimal

data class SplitUiState(
    val totalInput: String = "",
    val peopleInput: String = "",
    val tipInput: Float = 10f,
    val history: List<Calculation> = emptyList()
)

class SplitViewModel : ViewModel() {
    var uiState by mutableStateOf(SplitUiState())
        private set

    fun onTotalChange(newTotal: String) {
        if (newTotal.count { it == '.' } <= 1 && newTotal.all { it.isDigit() || it == '.' }) {
            uiState = uiState.copy(totalInput = newTotal)
        }
    }

    fun onPeopleChange(newPeople: String) {
        if (newPeople.all { it.isDigit() }) {
            uiState = uiState.copy(peopleInput = newPeople)
        }
    }

    fun onTipChange(newTip: Float) {
        uiState = uiState.copy(tipInput = newTip)
    }

    fun calculate(): String? {
        val totalStr = uiState.totalInput
        val peopleStr = uiState.peopleInput
        val tip = uiState.tipInput

        if (totalStr.isBlank() || totalStr == "." || peopleStr.isBlank()) return null

        val total = try {
            BigDecimal(totalStr)
        } catch (e: NumberFormatException) {
            null
        }

        val people = peopleStr.toIntOrNull()

        if (total != null && people != null && people > 0) {
            val calculation = Calculation(
                totalAmount = total,
                peopleCount = people,
                tipPercent = BigDecimal(tip.toDouble())
            )
            
            val newHistory = (listOf(calculation) + uiState.history).take(5)
            uiState = uiState.copy(history = newHistory)
            
            return calculation.id
        }
        return null
    }

    fun getCalculation(id: String): Calculation? {
        return uiState.history.find { it.id == id }
    }

    fun resetInput() {
        uiState = uiState.copy(totalInput = "", peopleInput = "", tipInput = 10f)
    }
}
