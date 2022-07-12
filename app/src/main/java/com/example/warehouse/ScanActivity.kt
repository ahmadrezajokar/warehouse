package com.example.warehouse

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModel
import com.example.warehouse.databinding.ActivityScanBinding
import com.example.warehouse.network.NetworkResult
import com.example.warehouse.viewmodel.viewModel
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanIntentResult
import com.journeyapps.barcodescanner.ScanOptions
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class ScanActivity : AppCompatActivity() {

    private val viewModel by viewModels<viewModel>()
    lateinit var databinding: ActivityScanBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        databinding = DataBindingUtil.setContentView(this, R.layout.activity_scan)

        onButtonClick()
    }


    private val barcodeLauncher = registerForActivityResult(
        ScanContract()
    ) { result: ScanIntentResult ->
        if (result.contents == null) {
            Toast.makeText(this@ScanActivity, "Cancelled", Toast.LENGTH_LONG).show()
        } else {
//            Toast.makeText(
//                this@ScanActivity,
//                "Scanned: " + result.contents,
//                Toast.LENGTH_LONG
//            ).show()
            val intent:Intent = Intent(this@ScanActivity,MainActivity::class.java)
            val strs = result.contents.split("bid=").last()
                    .toString().trim()
            viewModel.create(Bikes(numberBikes = strs.toString().toLong()))
            startActivity(intent)
            finish()
        }
    }


    // Launch
    fun onButtonClick() {
        barcodeLauncher.launch(ScanOptions())
    }
}