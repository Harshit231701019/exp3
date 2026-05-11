package com.example.a02exp1a

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var etWeight: EditText
    private lateinit var etHeight: EditText
    private lateinit var btnCalculate: Button
    private lateinit var tvResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etWeight = findViewById(R.id.etWeight)
        etHeight = findViewById(R.id.etHeight)
        btnCalculate = findViewById(R.id.btnCalculate)
        tvResult = findViewById(R.id.tvResult)

        btnCalculate.setOnClickListener {
            val weightStr = etWeight.text.toString()
            val heightStr = etHeight.text.toString()

            if (weightStr.isNotEmpty() && heightStr.isNotEmpty()) {
                val weight = weightStr.toFloatOrNull()
                val height = heightStr.toFloatOrNull()

                if (weight != null && height != null && height > 0) {
                    val bmi = weight / (height * height)
                    val category = when {
                        bmi < 18.5 -> getString(R.string.category_underweight)
                        bmi < 25 -> getString(R.string.category_normal)
                        bmi < 30 -> getString(R.string.category_overweight)
                        else -> getString(R.string.category_obese)
                    }
                    tvResult.text = getString(R.string.bmi_result, bmi, category)
                } else if (height != null && height <= 0) {
                    tvResult.text = getString(R.string.error_invalid_height)
                } else {
                    tvResult.text = getString(R.string.error_empty_fields)
                }
            } else {
                tvResult.text = getString(R.string.error_empty_fields)
            }
        }
    }
}
