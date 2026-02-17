package com.example.kotlinviewbinding.ui

import android.os.Bundle
import android.os.PersistableBundle
import com.example.kotlinviewbinding.databinding.ActivityMainBinding

class MainActivity : android.app.Activity() {

    private lateinit var binding: ActivityMainBinding
    var num1: Double = 0.0
    var num2 : Double = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.sumButton.setOnClickListener { sumNumber() }
        binding.minusButton.setOnClickListener{ minusNumber() }
        binding.mullButton.setOnClickListener { mullNumber() }
        binding.divButton.setOnClickListener { divNumber() }
        
    }

    fun sumNumber(){
        num1 = binding.number1EditText.text.toString().toDoubleOrNull() ?: 0.0
        num2 = binding.number2EditText.text.toString().toDoubleOrNull() ?: 0.0
        binding.resultText.text = "Result: ${num1+num2}"
    }
    fun minusNumber(){
        num1 = binding.number1EditText.text.toString().toDoubleOrNull() ?: 0.0
        num2 = binding.number2EditText.text.toString().toDoubleOrNull() ?: 0.0
        binding.resultText.text = "Result: ${num1-num2}"
    }
    fun mullNumber(){
        num1 = binding.number1EditText.text.toString().toDoubleOrNull() ?: 0.0
        num2 = binding.number2EditText.text.toString().toDoubleOrNull() ?: 0.0
        binding.resultText.text = "Result: ${num1*num2}"
    }
    fun divNumber(){
        num1 = binding.number1EditText.text.toString().toDoubleOrNull() ?: 0.0
        num2 = binding.number2EditText.text.toString().toDoubleOrNull() ?: 0.0
        if (num2 != 0.0){
            binding.resultText.text = "Result: ${num1/num2}"
        }else{
            binding.resultText.text = "Sıfıra Bölünme Hatası"
        }

    }

}