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
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.example.warehouse.R.*
import com.example.warehouse.databinding.ActivityBikesSaveBinding
import com.example.warehouse.model.Bikes
import com.example.warehouse.model.Users
import com.example.warehouse.network.NetworkResult
import com.example.warehouse.utils.BaseData
import com.example.warehouse.utils.SharedPref
import com.example.warehouse.viewmodel.ViewModelServer
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.button.MaterialButton
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanIntentResult
import com.journeyapps.barcodescanner.ScanOptions
import com.pranavpandey.android.dynamic.toasts.DynamicToast
import dagger.hilt.android.AndroidEntryPoint
import java.lang.Exception

@AndroidEntryPoint
class SaveBikes : AppCompatActivity() {

    private var userId: Long? = null
    private var baseData: BaseData = BaseData()
    private lateinit var sharedPref: SharedPref
    private var chassisNumber: String? = null
    private val viewModelServer by viewModels<ViewModelServer>()
    private lateinit var binding: ActivityBikesSaveBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, layout.activity_bikes_save)
        sharedPref = SharedPref(this)
    }


    override fun onStart() {
        super.onStart()
        if (sharedPref.findKeyAccount() == 0) {
            AlertDialog.Builder(this).setTitle("شما وارد حساب تان نشدید")
                .setMessage("لطفا اول وارد حساب تان بشوید")
                .setNegativeButton("متوجه شدم") { _, _ ->
                    finish()
                }
                .setPositiveButton("ورود") { _, _ ->
                    val intent = Intent(this, LoginAccount::class.java)
                    startActivity(intent)
                    finish()
                }
                .setCancelable(false)
                .setIcon(android.R.drawable.ic_dialog_alert)
                .show()
        } else {
            findNationalCode()
            onClickEvent()
        }
    }


    private fun onClickEvent() {
        binding.btnIllegibleSaveBikes.setOnClickListener {
            manualQrInput("لطفا کد بارکد را وارد کنید؟")
        }
        binding.btnQrScanSaveBikes.setOnClickListener {
            onQrButtonClick()
        }
        binding.btnSaveBikesNumber.setOnClickListener {
            chassisNumber = binding.txtStaticChassisNumberSaveBikes.text.toString()
                .trim() + binding.editChassisNumberSaveBikes.text.toString().trim()
            if (chassisNumber.toString()
                    .isNullOrEmpty() && sharedPref.findNumberBikes().isNullOrEmpty()
            ) {
                DynamicToast.makeError(this, "یکی از فیلد ها خالی میباشد").show()
            } else {
                try {
                    if (if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                            !isNetworkConnected()
                        } else {
                            TODO("VERSION.SDK_INT < M")
                        }
                    ) {
                        AlertDialog.Builder(this).setTitle("اتصال اینترنت قطع است")
                            .setMessage("اتصال اینترنت خود را بررسی کنید")
                            .setNegativeButton("متوجه شدم") { _, _ ->

                            }
                            .setPositiveButton("بررسی اتصال") { _, _ ->
                                if (if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                                        !isNetworkConnected()
                                    } else {
                                        TODO("VERSION.SDK_INT < M")
                                    }
                                ) {
                                    AlertDialog.Builder(this)
                                        .setTitle("اتصال اینترنت قطع است")
                                        .setMessage("اتصال اینترنت خود را بررسی کنید")
                                        .setNegativeButton("متوجه شدم") { _, _ ->
                                            finish()
                                        }
                                        .setIcon(android.R.drawable.ic_dialog_alert)
                                        .show()
                                } else {
                                    this.viewModelServer.createBikes(
                                        Bikes(
                                            chassisNumber = chassisNumber.toString()
                                                .trim(),
                                            numberBikes = sharedPref.findNumberBikes()?.toLong(),
                                            users = Users(
                                                id = userId
                                            )
                                        )
                                    )
                                    sharedPref.saveNumberBikes(sharedPref.findNumberBikes())
                                    baseData.intent(this, RecordFailure::class.java)
                                    DynamicToast.makeSuccess(this, "با موفقیت وارد شدید").show()
                                    finish()
                                    DynamicToast.makeSuccess(
                                        this,
                                        "با موفیقت ثبت شد"
                                    ).show()
                                }
                            }
                            .setIcon(android.R.drawable.ic_dialog_alert)
                            .show()
                    } else {
                        this.viewModelServer.createBikes(
                            Bikes(
                                chassisNumber = chassisNumber.toString()
                                    .trim(),
                                numberBikes = sharedPref.findNumberBikes()?.toLong(),
                                users = Users(
                                    id = userId
                                )
                            )
                        )
                        sharedPref.saveNumberBikes(sharedPref.findNumberBikes())
                        baseData.intent(this, RecordFailure::class.java)
                        DynamicToast.makeSuccess(this, "با موفقیت وارد شدید").show()
                        finish()
                        DynamicToast.makeSuccess(this, "با موفیقت ثبت شد")
                            .show()
                    }
                } catch (exception: Exception) {
                    DynamicToast.makeSuccess(
                        this,
                        "مشکلی از سمت سرور پیش آمده"
                    ).show()
                }
            }
        }

    }

    private val barcodeLauncher = registerForActivityResult(
        ScanContract()
    ) { result: ScanIntentResult ->
        if (result.contents == null) {
            manualQrInput("لطفا کد بارکد را وارد کنید؟")
        } else {
            val string = result.contents.split("bid=").last().toString().trim()
            sharedPref.saveNumberBikes(string)
        }
    }

    private fun onQrButtonClick() {
        barcodeLauncher.launch(ScanOptions())
    }

    private fun manualQrInput(txt: String) {
        val dialog = BottomSheetDialog(this)
        dialog.setContentView(layout.dialog_manual_qr_input)
        val saveBikesDialogManualQrInput =
            dialog.findViewById<MaterialButton>(id.btn_save_bikes_dialog_manual_qr_input)
        val cancelBikesDialogManualQrInput =
            dialog.findViewById<MaterialButton>(id.cancel_number_bikes_dialog_manual_qr_input)
        val txtDialogManualQrInput = dialog.findViewById<TextView>(id.txt_dialog_manual_qr_input)
        val editNumberBikesDialogManualQrInput =
            dialog.findViewById<EditText>(id.edit_number_Bikes_dialog_manual_qr_input)
        txtDialogManualQrInput?.text = txt
        saveBikesDialogManualQrInput?.setOnClickListener {
            sharedPref.saveNumberBikes("97010" + editNumberBikesDialogManualQrInput?.text.toString().trim())
            Log.e("ahmadreza", "barcode launcher: ${sharedPref.findNumberBikes()}")
            dialog.dismiss()
        }
        cancelBikesDialogManualQrInput?.setOnClickListener {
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
        val activeNetwork = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            connectivityManager.activeNetwork
        } else {
            TODO("VERSION.SDK_INT < M")
        }
        //3
        val networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)
        //4
        return networkCapabilities != null && networkCapabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }

    private fun findNationalCode() {
        this.viewModelServer.findNationalCodeByUsers(
            sharedPref.findNationalCodeRegister().toString()
        )
        this.viewModelServer.responseNationalCodeByUsers.observe(this) { response ->
            when (response) {
                is NetworkResult.Success -> {
                    userId = response.data?.lastIndex?.let { response.data[it].id }
                }
                is NetworkResult.Error -> {
                    DynamicToast.makeError(
                        this,
                        " لطفا اینترنت خود را چک کنید"
                    ).show()
                    finish()
                }
                is NetworkResult.Loading -> {
                    DynamicToast.make(this, "لطفا صبر کنید").show()
                }
            }
        }
    }
}