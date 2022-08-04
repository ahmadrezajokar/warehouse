package com.example.warehouse.view

import android.content.Context
import android.content.Intent
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.constraintlayout.utils.widget.MotionButton
import androidx.databinding.DataBindingUtil
import com.example.warehouse.R
import com.example.warehouse.databinding.ActivityScanBinding
import com.example.warehouse.model.Bikes
import com.example.warehouse.viewmodel.viewModel
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanIntentResult
import com.journeyapps.barcodescanner.ScanOptions
import com.pranavpandey.android.dynamic.toasts.DynamicToast
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class ScanActivity : AppCompatActivity() {

    private val viewModel by viewModels<viewModel>()
    lateinit var databinding: ActivityScanBinding
    private var backChassisNumber = ""
    private var chassisNumber = ""
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        databinding = DataBindingUtil.setContentView(this, R.layout.activity_scan)
        backChassisNumber = intent.getStringExtra("backChassisNumber").toString()
        chassisNumber = intent.getStringExtra("chassisNumber").toString()
        if (!isNetworkConnected()) {
            AlertDialog.Builder(this).setTitle("اتصال اینترنت قطع است")
                .setMessage("اتصال اینترنت خود را بررسی کنید")
                .setNegativeButton("متوجه شدم") { _, _ ->
                    finish()
                }
                .setPositiveButton("بررسی اتصال") { _, _ ->
                    if (!isNetworkConnected()) {
                        AlertDialog.Builder(this).setTitle("اتصال اینترنت قطع است")
                            .setMessage("اتصال اینترنت خود را بررسی کنید")
                            .setNegativeButton("متوجه شدم") { _, _ ->
                                finish()
                            }
                            .setIcon(android.R.drawable.ic_dialog_alert)
                            .show()
                    } else {
                        Toast.makeText(this, "تبریک متصل هستید", Toast.LENGTH_SHORT).show()
                        changeND()
                    }
                }
                .setIcon(android.R.drawable.ic_dialog_alert)
                .show()
        } else {
            changeND()
        }
    }


    private val barcodeLauncher = registerForActivityResult(
        ScanContract()
    ) { result: ScanIntentResult ->
        if (result.contents == null) {
            changeND()
        } else {
            if (!isNetworkConnected()) {
                AlertDialog.Builder(this).setTitle("اتصال اینترنت قطع است")
                    .setMessage("اتصال اینترنت خود را بررسی کنید")
                    .setNegativeButton("متوجه شدم") { _, _ ->
                        finish()
                    }
                    .setPositiveButton("بررسی اتصال") { _, _ ->
                        if (!isNetworkConnected()) {
                            AlertDialog.Builder(this).setTitle("اتصال اینترنت قطع است")
                                .setMessage("اتصال اینترنت خود را بررسی کنید")
                                .setNegativeButton("متوجه شدم") { _, _ ->
                                    finish()
                                }
                                .setIcon(android.R.drawable.ic_dialog_alert)
                                .show()
                        } else {
                            try {
                             //   val intent = Intent(this@ScanActivity, MainActivity::class.java)
                                val strs = result.contents.split("bid=").last().toString().trim()
                                viewModel.create(Bikes(chassisNumber = chassisNumber, numberBikes = strs.toLong()))
                                intent.putExtra("numberBikes", strs)
                                startActivity(intent)
                                finish()
                            }catch (exception:Exception){
                                DynamicToast.makeSuccess(this, "ارتباط شما قطع میباشد").show()
                            }
                        }
                    }
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .show()
            } else {
                try {
                  //  val intent = Intent(this@ScanActivity, MainActivity::class.java)
                    val strs = result.contents.split("bid=").last().toString().trim()
                    viewModel.create(Bikes(chassisNumber = chassisNumber, numberBikes = strs.toLong()))
                    intent.putExtra("numberBikes", strs)
                    startActivity(intent)
                    finish()
                }catch (exception:Exception){
                    DynamicToast.makeSuccess(this, "ارتباط شما قطع میباشد").show()
                }
            }
        }
    }


    // Launch
    private fun onButtonClick() {
        barcodeLauncher.launch(ScanOptions())
    }

    override fun onBackPressed() {
        changeND()
    }


    private fun  changeND() {
        val dialog = BottomSheetDialog(this)
        dialog.setContentView(R.layout.scanlayout)
        val Crd_Qr = dialog.findViewById<CardView>(R.id.crd_qr_scan)
        val Crd_codeQr = dialog.findViewById<CardView>(R.id.crd_input_code_qr)
        val text = dialog.findViewById<TextView>(R.id.textSS)
        Crd_Qr?.setOnClickListener {
            onButtonClick()
        }
        Crd_codeQr?.setOnClickListener {
            dialog.dismiss()
            codeQrDialog("لطفا کد بارکد را وارد کنید")
        }
        text?.setOnClickListener {
            val intent = Intent(this, ChassisNumberActivity::class.java)
            intent.putExtra("chassisNumberB",backChassisNumber)
            startActivity(intent)
            dialog.dismiss()
            finish()
        }
        dialog.setCancelable(false)
        dialog.show()
    }

    private fun codeQrDialog(texts: String) {
        val dialog = BottomSheetDialog(this)
        dialog.setContentView(R.layout.dialogshowqustionchassisnumber)
        val succee = dialog.findViewById<MotionButton>(R.id.succeChassis)
        val cancelChassis = dialog.findViewById<MotionButton>(R.id.cancelChassis)
        val text = dialog.findViewById<TextView>(R.id.text_chassis_number)
        val textn = dialog.findViewById<TextView>(R.id.textn)
        val edittext = dialog.findViewById<EditText>(R.id.edittext)
        cancelChassis?.text = "برگشت"
        text?.text = texts
        textn?.text = "97010"
        succee?.setOnClickListener {
            if (edittext?.text.toString().trim().isEmpty()){
                DynamicToast.makeWarning(this, "لطفا کد بارکد را وارد کنید").show()
            }else{
                if (!isNetworkConnected()) {
                    AlertDialog.Builder(this).setTitle("اتصال اینترنت قطع است")
                        .setMessage("اتصال اینترنت خود را بررسی کنید")
                        .setNegativeButton("متوجه شدم") { _, _ ->
                            finish()
                        }
                        .setPositiveButton("بررسی اتصال") { _, _ ->
                            if (!isNetworkConnected()) {
                                AlertDialog.Builder(this).setTitle("اتصال اینترنت قطع است")
                                    .setMessage("اتصال اینترنت خود را بررسی کنید")
                                    .setNegativeButton("متوجه شدم") { _, _ ->
                                        finish()
                                    }
                                    .setIcon(android.R.drawable.ic_dialog_alert)
                                    .show()
                            } else {
                                try {
                              //      val intent = Intent(this@ScanActivity, MainActivity::class.java)
                                    val textf = "97010${edittext?.text.toString().trim()}"
                                    viewModel.create(Bikes(chassisNumber = chassisNumber , numberBikes = textf.toLong()))
                                    intent.putExtra("numberBikes", textf)
                                    startActivity(intent)
                                    finish()
                                }catch (exception:Exception){
                                    DynamicToast.makeSuccess(this, "ارتباط شما قطع میباشد").show()
                                }
                            }
                        }
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .show()
                } else {
                    try {
                  //      val intent = Intent(this@ScanActivity, MainActivity::class.java)
                        val textf = "97010${edittext?.text.toString().trim()}"
                        viewModel.create(Bikes(chassisNumber = chassisNumber , numberBikes = textf.toLong()))
                        intent.putExtra("numberBikes", textf)
                        startActivity(intent)
                        finish()
                    }catch (exception:Exception){
                        DynamicToast.makeSuccess(this, "ارتباط شما قطع میباشد").show()
                    }
                }
            }
        }
        cancelChassis?.setOnClickListener {
            changeND()
            dialog.dismiss()
            
        }
        dialog.setCancelable(false)
        dialog.show()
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