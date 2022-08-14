package com.example.warehouse.view

import android.content.Context
import android.content.Intent
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.widget.EditText
import android.widget.TextView
import androidx.activity.viewModels
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.utils.widget.MotionButton
import androidx.databinding.DataBindingUtil
import com.example.warehouse.R
import com.example.warehouse.R.*
import com.example.warehouse.databinding.ActivityDataRecordingBinding
import com.example.warehouse.model.Bikes
import com.example.warehouse.model.User
import com.example.warehouse.utils.Base
import com.example.warehouse.utils.SharedPref
import com.example.warehouse.viewmodel.viewModel
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.button.MaterialButton
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanIntentResult
import com.journeyapps.barcodescanner.ScanOptions
import com.pranavpandey.android.dynamic.toasts.DynamicToast
import dagger.hilt.android.AndroidEntryPoint
import java.lang.Exception
import kotlin.math.log

@AndroidEntryPoint
class DataRecordingActivity : AppCompatActivity() {

    private var usaerId = 0
    private var base: Base = Base()
    private var sharedPref: SharedPref? = null
    private val viewModel by viewModels<viewModel>()
    private lateinit var binding: ActivityDataRecordingBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this,layout.activity_data_recording)
        sharedPref = SharedPref(this)
        Log.e("ahmad", "fetchIdUser: " + sharedPref?.findIdUser() )
    }

    @RequiresApi(Build.VERSION_CODES.M)
    override fun onStart() {
        super.onStart()
        if (sharedPref?.findKeyAccount() == 0) {
            AlertDialog.Builder(this).setTitle("شما وارد حساب تان نشدید")
                .setMessage("لطفا اول وارد حساب تان بشوید")
                .setNegativeButton("متوجه شدم") { _, _ ->
                    finish()
                }
                .setPositiveButton("ورود") { _, _ ->
                    val intent = Intent(this, LoginActivity::class.java)
                    startActivity(intent)
                    finish()
                }
                .setCancelable(false)
                .setIcon(android.R.drawable.ic_dialog_alert)
                .show()
        } else {
            onclick()
        }
    }
    @RequiresApi(Build.VERSION_CODES.M)
    fun onclick() {
        binding.btnQrScan.setOnClickListener {
            onButtonClick()
        }
        binding.succeChassis.setOnClickListener {

                if (sharedPref?.findNumberBikes()?.toString()?.isNotEmpty() == true && !binding.editChassisNumber.text.isNullOrEmpty()) {
                    try {
                        if (!isNetworkConnected()) {
                            AlertDialog.Builder(this).setTitle("اتصال اینترنت قطع است")
                                .setMessage("اتصال اینترنت خود را بررسی کنید")
                                .setNegativeButton("متوجه شدم") { _, _ ->

                                }
                                .setPositiveButton("بررسی اتصال") { _, _ ->
                                    if (!isNetworkConnected()) {
                                        AlertDialog.Builder(this)
                                            .setTitle("اتصال اینترنت قطع است")
                                            .setMessage("اتصال اینترنت خود را بررسی کنید")
                                            .setNegativeButton("متوجه شدم") { _, _ ->
                                                finish()
                                            }
                                            .setIcon(android.R.drawable.ic_dialog_alert)
                                            .show()
                                    } else {
                                        viewModel.create(Bikes(chassisNumber = binding.editChassisNumber.text.toString()
                                            .trim(),
                                            numberBikes = sharedPref?.findNumberBikes().toString().toLong(), users = User(id= sharedPref?.findIdUser()!!
                                                .toLong())))
                                        base.intentData(this,MainActivity::class.java)
                                        DynamicToast.makeSuccess(this,"با موفقیت وارد شدید").show()
                                        finish()
                                        DynamicToast.makeSuccess(this,
                                            "با موفیقت ثبت شد").show()
                                    }
                                }
                                .setIcon(android.R.drawable.ic_dialog_alert)
                                .show()
                        } else {
                            viewModel.create(Bikes(chassisNumber = binding.editChassisNumber.text.toString()
                                .trim(), numberBikes = sharedPref?.findNumberBikes().toString().toLong(),
                                users = User(id = sharedPref?.findIdUser()!!
                                .toLong())))
                            base.intentData(this,MainActivity::class.java)
                            DynamicToast.makeSuccess(this,"با موفقیت وارد شدید").show()
                            finish()
                            DynamicToast.makeSuccess(this, "با موفیقت ثبت شد")
                                .show()
                        }
                    } catch (exception: Exception) {
                        DynamicToast.makeSuccess(this,
                            "مشکلی از سمت سرور پیش آمده").show()
                    }

                } else {
                    if (binding.editChassisNumber.text.isNullOrEmpty()) {
                        binding.lineInputChassisNumber.error = "لطفا شماره شاسی را وارد کنید"
                    } else if (sharedPref?.findNumberBikes()?.toString()?.isNotEmpty() == true){
                        DynamicToast.makeError(this,"لطفا اول بارکد دوچرخه را اسکن کنید").show()
                    }else return@setOnClickListener
            }

        }

    }

    private val barcodeLauncher = registerForActivityResult(
        ScanContract()
    ) { result: ScanIntentResult ->
        if (result.contents == null) {
            codeQrDialog("لطفا کد بارکد را وارد کنید؟")
        } else {
            val strs = result.contents.split("bid=").last().toString().trim()
            sharedPref?.saveNumberBikes(strs.toLong())
        }
    }


    private fun onButtonClick() {
        barcodeLauncher.launch(ScanOptions())
    }


    private fun codeQrDialog(texts: String) {
        val dialog = BottomSheetDialog(this)
        dialog.setContentView(R.layout.dialogshowqustionchassisnumber)
        val succee = dialog.findViewById<MaterialButton>(R.id.succeChassis)
        val cancelChassis = dialog.findViewById<MaterialButton>(R.id.cancelChassis)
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
               sharedPref?.saveNumberBikes(("97010"+edittext?.text.toString().trim()).toLong())
                dialog.dismiss()
            }
        }
        cancelChassis?.setOnClickListener {
            dialog.dismiss()

        }
        dialog.setCancelable(false)
        dialog.show()
    }


    @RequiresApi(Build.VERSION_CODES.M)
    private fun isNetworkConnected(): Boolean {
        //1
        val connectivityManager = getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        //2
        val activeNetwork = connectivityManager.activeNetwork
        //3
        val networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)
        //4
        return networkCapabilities != null &&
                networkCapabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }


}