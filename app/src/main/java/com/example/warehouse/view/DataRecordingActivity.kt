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
import android.widget.Toast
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
import com.example.warehouse.network.NetworkResult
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

    val viewmodel by viewModels<viewModel>()
    private var base: Base = Base()
    private var sharedPref: SharedPref? = null
    private var stringboot: String? = null
    private val viewModel by viewModels<viewModel>()
    private lateinit var binding: ActivityDataRecordingBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this,layout.activity_data_recording)
        sharedPref = SharedPref(this)
        Log.e("ahmadreza", "onCreate: " + sharedPref!!.findNumberBikes() )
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
            fetchIdUser()
            onclick()
        }
    }
    @RequiresApi(Build.VERSION_CODES.M)
    fun onclick() {
        binding.btnMakhdoshQr.setOnClickListener {
            codeQrDialog("لطفا کد بارکد را وارد کنید؟")
        }
        binding.btnQrScan.setOnClickListener {
            onButtonClick()
        }
        binding.succeChassis.setOnClickListener {
            stringboot = binding.textn.text.toString() + binding.edittext.text.toString()
            if(binding.edittext.text.toString().isEmpty() && binding.edittext.text.toString().isEmpty()){
                DynamicToast.makeError(this,"یکی از فیلد ها خالی میباشد").show()
            }else{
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
                                    viewModel.create(Bikes(chassisNumber = stringboot.toString()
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
                        viewModel.create(Bikes(chassisNumber = stringboot.toString()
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
//            val ss = strs.split("97010").last().toString().trim()
            stringboot = strs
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
               sharedPref?.saveNumberBikes(("97010"+edittext?.text.toString().trim()).toLong())
                dialog.dismiss()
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

    private fun fetchIdUser() {
        viewmodel.fetchResponseUserCodMli(sharedPref?.findCodeMliRegister().toString())
        viewmodel.responseUser.observe(this) { response ->
            when (response) {
                is NetworkResult.Success -> {
                    sharedPref?.saveIdUser(response.data?.lastIndex?.let {
                        response.data[it].id
                    }.toString())
                }
                is NetworkResult.Error -> {
                    DynamicToast.makeError(this,
                        " لطفا اینترنت خود را چک کنید").show()
                    finish()
                }
                is NetworkResult.Loading -> {
                    DynamicToast.make(this, "لطفا صبر کنید").show()
                }
            }
        }
    }
}