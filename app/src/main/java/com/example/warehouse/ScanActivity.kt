package com.example.warehouse

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.example.warehouse.databinding.ActivityMainBinding
import com.example.warehouse.databinding.ActivityScanBinding
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanIntentResult
import com.journeyapps.barcodescanner.ScanOptions
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class ScanActivity : AppCompatActivity() {

    lateinit var databinding:ActivityScanBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        databinding = DataBindingUtil.setContentView(this,R.layout.activity_scan)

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
            //val intent:Intent = Intent(this@ScanActivity,MainActivity::class.java)
          //  intent.putExtra("result",result.contents)
          //  startActivity(intent)
         //   finish()
        }
    }

    // Launch
    fun onButtonClick() {
        barcodeLauncher.launch(ScanOptions())
    }
}