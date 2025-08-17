package com.example.app1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class BillCalculatorActivity : AppCompatActivity() {
    
    // Constants for bill calculation
    private val FIXED_CHARGE = 150.0 // LKR
    private val UNIT_COST = 29.0 // LKR
    private val VAT_PERCENTAGE = 0.15 // 15%
    private val SERVICE_CHARGE = 50.0 // LKR (assuming a standard service charge)
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_bill_calculator)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        
        // Get references to UI elements
        val unitsInput = findViewById<EditText>(R.id.editTextText)
        val calculateButton = findViewById<Button>(R.id.button)
        val resultTextView = findViewById<TextView>(R.id.textView)
        
        // Change hint text for the EditText
        unitsInput.hint = "Enter units consumed"
        unitsInput.setText("") // Clear default text
        
        // Set click listener for Calculate button
        calculateButton.setOnClickListener {
            // Get units consumed from input
            val unitsText = unitsInput.text.toString()
            
            if (unitsText.isNotEmpty()) {
                try {
                    val units = unitsText.toDouble()
                    val bill = calculateBill(units)
                    
                    // Display the result
                    resultTextView.text = "Electricity Bill: ${String.format("%.2f", bill)} LKR"
                } catch (e: NumberFormatException) {
                    // Handle invalid input
                    resultTextView.text = "Electricity Bill: Invalid input"
                }
            } else {
                // Handle empty input
                resultTextView.text = "Electricity Bill: Please enter units"
            }
        }
    }
    
    /**
     * Calculate electricity bill using the formula:
     * bill = fixed charge + energy charge + service charge + VAT
     */
    private fun calculateBill(units: Double): Double {
        val energyCharge = units * UNIT_COST
        val subtotal = FIXED_CHARGE + energyCharge + SERVICE_CHARGE
        val vat = subtotal * VAT_PERCENTAGE
        
        return subtotal + vat
    }
}