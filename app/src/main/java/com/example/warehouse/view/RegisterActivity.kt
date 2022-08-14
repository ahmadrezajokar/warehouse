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
import com.example.warehouse.model.User
import com.example.warehouse.utils.Base
import com.example.warehouse.utils.SharedPref
import com.example.warehouse.viewmodel.viewModel
import com.pranavpandey.android.dynamic.toasts.DynamicToast
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class RegisterActivity : AppCompatActivity() {

    private var base: Base = Base()
    private lateinit var binding: ActivityRegisterBinding
    private val viewmodel by viewModels<viewModel>()
    private var sharedPref:SharedPref? =null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, layout.activity_register)
        sharedPref = SharedPref(this)
        onclick()
    }

    fun onclick() {
        binding.btnSussesRegister.setOnClickListener {
            if (binding.editName.text.toString().trim()
                    .isNotEmpty() && binding.editLastName.text.toString()
                    .trim().isNotEmpty() && binding.editCodeNational.text.toString().trim()
                    .isNotEmpty() && binding.editNumberPhone.text.toString().trim().isNotEmpty()
                && binding.editPassword.text.toString().trim().isNotEmpty()
                && binding.editPasswordCurrent.text.toString().trim().isNotEmpty()
            ) {
                if (binding.editPassword.text.toString() ==  binding.editPasswordCurrent.text.toString()){
                    try {
                        viewmodel.createUser(User(name = binding.editName.text.toString().trim(),
                            lastName = binding.editLastName.text.toString().trim(), codeMili = binding.editCodeNational.text.toString().trim(),
                            phone = binding.editNumberPhone.text.toString().trim(),
                            password = binding.editPassword.text.toString().trim(), IEMI = null, numberSaveBikes = sharedPref?.findNumberSaveBikes()))
                           // sharedPref?.saveNumberSaveBikes((sharedPref?.findNumberSaveBikes()?.plus(1)!!))
                            sharedPref?.saveRegister(name = binding.editName.text.toString().trim(),
                            lastName = binding.editLastName.text.toString().trim(), codeMli = binding.editCodeNational.text.toString().trim(),
                            phone = binding.editNumberPhone.text.toString().trim(),
                            password = binding.editPassword.text.toString().trim(), Iemi = null)
                        sharedPref?.saveKeyAccount(1)
                        base.intentData(this,BaseActivity::class.java)
                        finish()
                        DynamicToast.makeSuccess(this,"با موفقیت ثبت شد").show()
                    } catch (exception: Exception) {
                        DynamicToast.makeError(this, "متاسفانه مشکلی پیش آمده").show()
                    }
                }else{
                    DynamicToast.makeError(this,"رمز ورود یا تایید رمز ورود یکسان نیست").show()
                }

            }else{
                if (binding.editName.text.toString().isEmpty()){
                    binding.editName.error = "لطفا نام خود را وارد کنید"
                }else if (binding.editLastName.text.toString().isEmpty()){
                    binding.editLastName.error = "لطفا نام خانوادگی را وارد کنید"
                }else if (binding.editNumberPhone.text.toString().isEmpty()){
                    binding.editNumberPhone.error = "لطفا نام شماره همراه خود را وارد کنید"
                }else if (binding.editCodeNational.text.toString().isEmpty()){
                    binding.editCodeNational.error = "لطفا نام کدملی خود را وارد کنید"
                }else if (binding.editPassword.text.toString().isEmpty()){
                    binding.editPassword.error = "لطفا نام پسورد اکانت را وارد کنید"
                }else if (binding.editPasswordCurrent.text.toString().isEmpty()){
                    binding.editPasswordCurrent.error = "لطفا پسوردتان را تایید کنید"
                }else return@setOnClickListener
            }
        }
    }


    private fun getImei(): String? {
        var imei: String? = null
        val telephonyManager = getSystemService(Context.TELEPHONY_SERVICE) as TelephonyManager
        imei = if (Build.VERSION.SDK_INT >= 26) {
            telephonyManager.imei
        } else {
            if (ActivityCompat.checkSelfPermission(this,
                    Manifest.permission.READ_PHONE_STATE) != PackageManager.PERMISSION_GRANTED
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