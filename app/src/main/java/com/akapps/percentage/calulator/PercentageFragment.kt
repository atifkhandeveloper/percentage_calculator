package com.akapps.percentage.calulator

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.google.android.material.textfield.TextInputEditText

class PercentageFragment : Fragment(R.layout.fragment_percentage) {


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        val percent = view.findViewById<TextInputEditText>(R.id.percent)
        val total = view.findViewById<TextInputEditText>(R.id.total)
        val result = view.findViewById<TextView>(R.id.result)
        val btn = view.findViewById<Button>(R.id.calcBtn)


        btn.setOnClickListener {
            val p = percent.text.toString().toDoubleOrNull()
            val t = total.text.toString().toDoubleOrNull()


            if (p != null && t != null) {
                val res = (p / 100) * t
                result.text = "Result: %.2f".format(res)
            } else {
                result.text = "Enter valid numbers"
            }
        }
    }
}