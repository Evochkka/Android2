package ru.fefu.task_2

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class SplitUiState(
    val totalInput: String = "",
    val peopleInput: String = "",
    val tipInput: Float = 10f,
    val history: List<Calculation> = emptyList()
)

class SplitViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(SplitUiState())
    val uiState: StateFlow<SplitUiState> = _uiState.asStateFlow()

    fun onTotalChange(newTotal: String) {
        if (newTotal.all { it.isDigit() || it == '.' }) {
            _uiState.update { it.copy(totalInput = newTotal) }
        }
    }

    fun onPeopleChange(newPeople: String) {
        if (newPeople.all { it.isDigit() }) {
            _uiState.update { it.copy(peopleInput = newPeople) }
        }
    }

    fun onTipChange(newTip: Float) {
        _uiState.update { it.copy(tipInput = newTip) }
    }

    fun calculate(): String? {
        val total = _uiState.value.totalInput.toDoubleOrNull()
        val people = _uiState.value.peopleInput.toIntOrNull()
        val tip = _uiState.value.tipInput.toDouble()

        if (total != null && people != null && people > 0) {
            val calculation = Calculation(
                totalAmount = total,
                peopleCount = people,
                tipPercent = tip
            )
            _uiState.update {
                val newHistory = (listOf(calculation) + it.history).take(5)
                it.copy(history = newHistory)
            }
            return calculation.id
        }
        return null
    }

    fun getCalculation(id: String): Calculation? {
        return _uiState.value.history.find { it.id == id }
    }

    fun resetInput() {
        _uiState.update { it.copy(totalInput = "", peopleInput = "", tipInput = 10f) }
    }
}
