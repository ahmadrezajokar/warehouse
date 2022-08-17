package com.example.warehouse.view

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.telephony.TelephonyManager
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.databinding.DataBindingUtil
import com.example.warehouse.R.*
import com.example.warehouse.databinding.ActivityRegisterBinding
import com.example.warehouse.model.Users
import com.example.warehouse.utils.BaseData
import com.example.warehouse.utils.SharedPref
import com.example.warehouse.viewmodel.ViewModelServer
import com.pranavpandey.android.dynamic.toasts.DynamicToast
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class RegisterAccount : AppCompatActivity() {

    private val baseData: BaseData = BaseData()
    private lateinit var binding: ActivityRegisterBinding
    private val viewModelServer by viewModels<ViewModelServer>()
    private var sharedPref: SharedPref? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, layout.activity_register)
    }

    init {
        sharedPref = SharedPref(this)
        onClickEvent()

    }

    private fun onClickEvent() {
    
        // دکمه ساخت اکانت 
        binding.btnCreateAccount.setOnClickListener {
           // شرط بررسی پر بودن فیلد ها
            if (binding.editNameRegister.text.toString().trim()
                    .isNotEmpty() && binding.editLastNameRegister.text.toString()
                    .trim().isNotEmpty() && binding.editNationalCodeRegister.text.toString().trim()
                    .isNotEmpty() && binding.editPhoneNumberRegister.text.toString().trim().isNotEmpty()
                && binding.editPasswordAccountRegister.text.toString().trim().isNotEmpty()
                && binding.editPasswordCurrentRegister.text.toString().trim().isNotEmpty()
            ) {
                if (binding.editPasswordAccountRegister.text.toString() == binding.editPasswordCurrentRegister.text.toString()) {
                    // قسمت try اگه مشکلی از سمت سرور پیش بیاد 
                    try {
                       // ارسال به سرور
                        viewModelServer.createUser(
                            Users(
                                name = binding.editNameRegister.text.toString().trim(),
                                lastName = binding.editLastNameRegister.text.toString().trim(),
                                nationalCode = binding.editNationalCodeRegister.text.toString().trim(),
                                phone = binding.editPhoneNumberRegister.text.toString().trim(),
                                password = binding.editPasswordAccountRegister.text.toString().trim(),
                                IEMI = null,
                                numberSaveBikes = sharedPref?.findNumberSaveBikes()
                            )
                        )
                        // باز کردن قسمت ثبت دوچرخه ها
                        sharedPref?.saveKeyAccount(1)
                        // وارد شدن به صفحه اصلی
                        baseData.intent(this, PageOffice::class.java)
                        DynamicToast.makeSuccess(this, "با موفقیت ثبت نام شدید").show()
                        finish()
                    } catch (exception: Exception) {
                        DynamicToast.makeError(this, "متاسفانه مشکلی پیش آمده").show()
                    }
                } else {
                    DynamicToast.makeError(this, "رمز ورود یا تایید رمز ورود یکسان نیست").show()
                }

            } else {
                if (binding.editNameRegister.text.toString().isEmpty()) {
                    binding.editNameRegister.error = "لطفا نام خود را وارد کنید"
                } else if (binding.editLastNameRegister.text.toString().isEmpty()) {
                    binding.editLastNameRegister.error = "لطفا نام خانوادگی را وارد کنید"
                } else if (binding.editPhoneNumberRegister.text.toString().isEmpty()) {
                    binding.editPhoneNumberRegister.error = "لطفا نام شماره همراه خود را وارد کنید"
                } else if (binding.editNationalCodeRegister.text.toString().isEmpty()) {
                    binding.editNationalCodeRegister.error = "لطفا نام کدملی خود را وارد کنید"
                } else if (binding.editPasswordAccountRegister.text.toString().isEmpty()) {
                    binding.editPasswordAccountRegister.error = "لطفا نام پسورد اکانت را وارد کنید"
                } else if (binding.editPasswordCurrentRegister.text.toString().isEmpty()) {
                    binding.editPasswordCurrentRegister.error = "لطفا پسوردتان را تایید کنید"
                } else return@setOnClickListener
            }
        }
    }
    
    
    // IMEI گوشی رو میگرد
    private fun getImei(): String? {
        var imei: String? = null
        val telephonyManager = getSystemService(Context.TELEPHONY_SERVICE) as TelephonyManager
        imei = if (Build.VERSION.SDK_INT >= 26) {
            telephonyManager.imei
        } else {
            if (ActivityCompat.checkSelfPermission(
                    this,
                    Manifest.permission.READ_PHONE_STATE
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                // TODO: Consider calling
                //    ActivityCompat#requestPermissions
                // here to request the missing permissions, and then overriding
                //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
                //                                          int[] grantResults)
                // to handle the case where the user grants the permission. See the documentation
                // for ActivityCompat#requestPermissions for more details.
                return imei
            }
            telephonyManager.deviceSoftwareVersion
        }
        return imei
    }


}