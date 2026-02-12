package com.akapps.percentage.calulator

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.google.android.material.textfield.TextInputEditText

class ProfitFragment : Fragment(R.layout.fragment_profit) {


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        val cp = view.findViewById<TextInputEditText>(R.id.cp)
        val sp = view.findViewById<TextInputEditText>(R.id.sp)
        val result = view.findViewById<TextView>(R.id.resultProfit)
        val btn = view.findViewById<Button>(R.id.calcProfitBtn)


        btn.setOnClickListener {
            val cost = cp.text.toString().toDoubleOrNull()
            val sell = sp.text.toString().toDoubleOrNull()


            if (cost != null && sell != null) {
                if (sell > cost) {
                    val profit = sell - cost
                    val percent = (profit / cost) * 100
                    result.text = "Profit: %.2f (%.1f%%)".format(profit, percent)
                } else {
                    val loss = cost - sell
                    val percent = (loss / cost) * 100
                    result.text = "Loss: %.2f (%.1f%%)".format(loss, percent)
                }
            } else {
                result.text = "Enter valid numbers"
            }
        }
    }
}