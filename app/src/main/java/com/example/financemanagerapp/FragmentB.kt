package com.example.financemanagerapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.TextView
import androidx.core.content.ContextCompat

class FragmentB : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_b, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val txtResult = view.findViewById<TextView>(R.id.gm_txt_result)
        val txtIdentity = view.findViewById<TextView>(R.id.gm_txt_identity)

        // Set Identity info dynamically
        txtIdentity.text = getString(R.string.gm_identity_info)
        
        // Bounce animation for identity
        val bounceAnim = AnimationUtils.loadAnimation(requireContext(), R.anim.gm_bounce)
        txtIdentity.startAnimation(bounceAnim)

        arguments?.let { bundle ->
            val salary = bundle.getDouble("salary")
            val totalExpenses = bundle.getDouble("totalExpenses")
            val remainingBalance = bundle.getDouble("remainingBalance")
            val savingsPercentage = bundle.getInt("savingsPercentage")
            val savingsAmount = bundle.getDouble("savingsAmount")

            val resultText = getString(R.string.gm_label_salary, salary.toString()) + "\n" +
                             getString(R.string.gm_label_expenses, totalExpenses.toString()) + "\n" +
                             getString(R.string.gm_label_balance, remainingBalance.toString()) + "\n" +
                             getString(R.string.gm_label_savings_percent, savingsPercentage) + "\n" +
                             getString(R.string.gm_label_savings_amount, savingsAmount.toString())

            txtResult.text = resultText
            
            // Fade-in animation for result
            val fadeInAnim = AnimationUtils.loadAnimation(requireContext(), R.anim.gm_fade_in)
            txtResult.startAnimation(fadeInAnim)

            // Visual Validation - BOG Style
            if (salary < totalExpenses) {
                // წითელი, თუ ხარჯები აჭარბებს ხელფასს
                txtResult.setTextColor(ContextCompat.getColor(requireContext(), android.R.color.holo_red_dark))
            } else {
                // BOG-ის მწვანე, თუ ყველაფერი რიგზეა
                txtResult.setTextColor(android.graphics.Color.parseColor("#4CAF50"))
            }
        }

        view.findViewById<Button>(R.id.gm_btn_back).setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }
}