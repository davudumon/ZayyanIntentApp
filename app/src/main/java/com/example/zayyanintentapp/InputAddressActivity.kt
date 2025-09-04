package com.example.zayyanintentapp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.zayyanintentapp.MainActivity
import com.example.zayyanintentapp.databinding.ActivityInputAddressBinding

class InputAddressActivity : AppCompatActivity() {

    lateinit var binding: ActivityInputAddressBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityInputAddressBinding.inflate(layoutInflater)
        setContentView(binding.root)

        with(binding) {
            btnSubmit.setOnClickListener {
                val resultIntent = Intent()
                resultIntent.putExtra(MainActivity.EXTRA_UNIV, edtAddress.text.toString())
                setResult(Activity.RESULT_OK, resultIntent)
                finish()
            }
        }
    }
}