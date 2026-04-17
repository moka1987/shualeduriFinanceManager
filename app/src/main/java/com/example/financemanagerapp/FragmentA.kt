package com.example.financemanagerapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.EditText
import androidx.core.os.bundleOf

class FragmentA : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_a, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val editSalary = view.findViewById<EditText>(R.id.gm_edit_salary)
        val editRent = view.findViewById<EditText>(R.id.gm_edit_rent)
        val editFood = view.findViewById<EditText>(R.id.gm_edit_food)
        val btnCalculate = view.findViewById<Button>(R.id.gm_btn_calculate)

        val financeManager = FinanceManager()

        btnCalculate.setOnClickListener {
            // Scale-up animation
            it.animate().scaleX(1.1f).scaleY(1.1f).setDuration(100).withEndAction {
                it.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100).start()
                
                val salary = editSalary.text.toString().toDoubleOrNull() ?: 0.0
                val rent = editRent.text.toString().toDoubleOrNull() ?: 0.0
                val food = editFood.text.toString().toDoubleOrNull() ?: 0.0

                val model = FinanceModel(salary, rent, food)
                val totalExpenses = financeManager.calculateTotalExpenses(model)
                val remainingBalance = financeManager.calculateRemainingBalance(model)
                val savingsPercentage = financeManager.getSavingsPercentage()
                val savingsAmount = financeManager.calculateSavingsAmount(salary)

                val fragmentB = FragmentB().apply {
                    arguments = bundleOf(
                        "salary" to salary,
                        "totalExpenses" to totalExpenses,
                        "remainingBalance" to remainingBalance,
                        "savingsPercentage" to savingsPercentage,
                        "savingsAmount" to savingsAmount
                    )
                }

                parentFragmentManager.beginTransaction()
                    .setCustomAnimations(
                        R.anim.gm_slide_in_right,
                        R.anim.gm_slide_out_left,
                        R.anim.gm_slide_in_left,
                        R.anim.gm_slide_out_right
                    )
                    .replace(R.id.gm_main_container, fragmentB)
                    .addToBackStack(null)
                    .commit()
            }.start()
        }
    }
}