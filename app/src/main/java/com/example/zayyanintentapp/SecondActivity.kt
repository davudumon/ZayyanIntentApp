package com.example.zayyanintentapp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.zayyanintentapp.databinding.ActivitySecondBinding
import com.example.zayyanintentapp.MainActivity

class SecondActivity : AppCompatActivity() {

    lateinit var binding: ActivitySecondBinding

    val launcher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            result ->
        if (result.resultCode == Activity.RESULT_OK) {

            val data = result.data

            val univ = data?.getStringExtra(MainActivity.EXTRA_UNIV)

            binding.txtAddress.text = "$univ"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        var name = intent.getStringExtra(MainActivity.EXTRA_NAME)
        var address = intent.getStringExtra(MainActivity.EXTRA_UNIV)


        with(binding) {
            txtName.text = "Welcome to Second Activity, ${name}"
            txtAddress.text = "Universitas belum diketahui."
            btnToThirdActivity.setOnClickListener {
                val intenToInputAddress = Intent(this@SecondActivity, InputAddressActivity::class.java)
                launcher.launch(intenToInputAddress)
            }
        }
    }
}