package com.example.financemanagerapp

data class FinanceModel(
    val salary: Double,
    val rent: Double,
    val food: Double
)

class FinanceManager {
    fun calculateTotalExpenses(model: FinanceModel): Double {
        return model.rent + model.food
    }

    fun calculateRemainingBalance(model: FinanceModel): Double {
        val totalExpenses = calculateTotalExpenses(model)
        val savingsAmount = calculateSavingsAmount(model.salary)
        return model.salary - totalExpenses - savingsAmount
    }

    // Formula: "Mokia" (5 letters) + September (9) = 14%
    fun getSavingsPercentage(): Int {
        val lastName = "Mokia"
        val birthMonth = 9
        return lastName.length + birthMonth
    }

    fun calculateSavingsAmount(salary: Double): Double {
        return salary * (getSavingsPercentage() / 100.0)
    }
}