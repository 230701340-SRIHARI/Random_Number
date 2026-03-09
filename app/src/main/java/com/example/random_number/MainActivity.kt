package com.example.Random_Number

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random
import com.example.random_number.R
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize views
        val etMin = findViewById<EditText>(R.id.etMin)
        val etMax = findViewById<EditText>(R.id.etMax)
        val btnGenerate = findViewById<Button>(R.id.btnGenerate)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        btnGenerate.setOnClickListener {
            val minStr = etMin.text.toString()
            val maxStr = etMax.text.toString()

            // Basic validation: Check if fields are empty
            if (minStr.isNotEmpty() && maxStr.isNotEmpty()) {
                val min = minStr.toInt()
                val max = maxStr.toInt()

                if (min < max) {
                    // Generate random number within the range [min, max]
                    val randomNumber = (min..max).random()
                    tvResult.text = randomNumber.toString()
                } else {
                    Toast.makeText(this, "Min must be less than Max", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Please enter both values", Toast.LENGTH_SHORT).show()
            }
        }
    }
}