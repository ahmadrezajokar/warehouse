package com.example.warehouse.view

import android.content.Context
import android.content.Intent
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Bundle
import android.security.NetworkSecurityPolicy
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.example.warehouse.R
import com.example.warehouse.databinding.ActivityScanBinding
import com.example.warehouse.model.Bikes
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
        if (!isNetworkConnected()) {
            AlertDialog.Builder(this).setTitle("اتصال اینترنت قطع است")
                .setMessage("اتصال اینترنت خود را بررسی کنید")
                .setPositiveButton("متوجه شدم") { _, _ ->
                    finish()
                }
                .setPositiveButton("بررسی اتصال") { _, _ ->
                    if (!isNetworkConnected()) {
                        AlertDialog.Builder(this).setTitle("اتصال اینترنت قطع است")
                            .setMessage("اتصال اینترنت خود را بررسی کنید")
                            .setPositiveButton("متوجه شدم") { _, _ ->
                                finish()
                            }
                            .setIcon(android.R.drawable.ic_dialog_alert)
                            .show()
                    } else {
                        Toast.makeText(this, "تبریک متصل هستید", Toast.LENGTH_SHORT).show()
                        onButtonClick()
                    }
                }
                .setIcon(android.R.drawable.ic_dialog_alert)
                .show()
        } else {
            onButtonClick()
        }
    }


    private val barcodeLauncher = registerForActivityResult(
        ScanContract()
    ) { result: ScanIntentResult ->
        if (result.contents == null) {
            finish()
        } else {
            if (!isNetworkConnected()) {
                AlertDialog.Builder(this).setTitle("اتصال اینترنت قطع است")
                    .setMessage("اتصال اینترنت خود را بررسی کنید")
                    .setPositiveButton("متوجه شدم") { _, _ ->
                        finish()
                    }
                    .setPositiveButton("بررسی اتصال") { _, _ ->
                        if (!isNetworkConnected()) {
                            AlertDialog.Builder(this).setTitle("اتصال اینترنت قطع است")
                                .setMessage("اتصال اینترنت خود را بررسی کنید")
                                .setPositiveButton("متوجه شدم") { _, _ ->
                                    finish()
                                }
                                .setIcon(android.R.drawable.ic_dialog_alert)
                                .show()
                        } else {
                            Toast.makeText(this, "تبریک متصل هستید", Toast.LENGTH_SHORT).show()
                            val intent = Intent(this@ScanActivity, MainActivity::class.java)
                            val strs = result.contents.split("bid=").last().toString().trim()
                            viewModel.create(Bikes(numberBikes = strs.toLong()))
                            intent.putExtra("numberBikes", strs)
                            startActivity(intent)
                            finish()
                        }
                    }
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .show()
            } else {
                val intent = Intent(this@ScanActivity, MainActivity::class.java)
                val strs = result.contents.split("bid=").last().toString().trim()
                viewModel.create(Bikes(numberBikes = strs.toLong()))
                intent.putExtra("numberBikes", strs)
                startActivity(intent)
                finish()
            }
        }
    }


    // Launch
    private fun onButtonClick() {
        barcodeLauncher.launch(ScanOptions())
    }

    override fun onBackPressed() {

    }

    private fun isNetworkConnected(): Boolean {
        //1
        val connectivityManager =
            getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        //2
        val activeNetwork = connectivityManager.activeNetwork
        //3
        val networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)
        //4
        return networkCapabilities != null &&
                networkCapabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }

}