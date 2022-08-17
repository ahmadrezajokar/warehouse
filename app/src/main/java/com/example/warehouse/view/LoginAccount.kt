package com.example.warehouse.view

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.viewModels
import androidx.databinding.DataBindingUtil
import com.example.warehouse.R
import com.example.warehouse.databinding.ActivityLoginBinding
import com.example.warehouse.model.Users
import com.example.warehouse.network.NetworkResult
import com.example.warehouse.utils.BaseData
import com.example.warehouse.utils.SharedPref
import com.example.warehouse.viewmodel.ViewModelServer
import com.pranavpandey.android.dynamic.toasts.DynamicToast
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class LoginAccount : AppCompatActivity() {

    private var baseData: BaseData = BaseData()
    private val viewModelServer by viewModels<ViewModelServer>()
    private var sharedPref: SharedPref? = null
    private lateinit var binding: ActivityLoginBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_login)
        sharedPref = SharedPref(this)
        onClickEvent()
    }



    private fun onClickEvent() {
        // دکله ورود به ساخت اکانت در صورت نداشتن حساب
        binding.textBtnSendRegister.setOnClickListener {
            baseData.intent(this, RegisterAccount::class.java)
        }
        // دکله ورود حساب
        binding.btnLoginAccount.setOnClickListener {
            if (binding.editNationalCodeLogin.text.toString().trim()
                    .isNotEmpty() && binding.editPasswordAccountLogin.text.toString().trim()
                    .isNotEmpty()
            ) {
                findCheckLoginServer()
            }
        }
    }

    // متد چک کردن درست بودن حساب
    private fun checkLoginAccount(response: NetworkResult.Success<List<Users>>) {
        if ((binding.editNationalCodeLogin.text.toString() == response.data?.get(response.data.lastIndex)?.nationalCode)
            && (response.data[response.data.lastIndex].password == binding.editPasswordAccountLogin.text.toString())
        ) {
            try {
                sharedPref?.saveKeyAccount(1)
                sharedPref?.saveDataRegister(
                    NationalCode = binding.editNationalCodeLogin.text.toString().trim()
                )
                response.data[response.data.lastIndex].numberSaveBikes?.let {
                    sharedPref?.saveNumberSaveBikes(it)
                }
                DynamicToast.makeSuccess(this, "با موفقیت وارد حساب شدید").show()
                finish()
            } catch (exception: Exception) {
                DynamicToast.makeError(this, "متاسفانه مشکلی پیش آمده").show()
            }
        } else {
            DynamicToast.makeError(this, "رمز ورود و کدملی را اشتباه وارد کردید").show()
        }
    }

    // متد چک کردن حساب  از سمت سرور
    private fun findCheckLoginServer() {
        viewModelServer.findNationalCodeByUsers(binding.editNationalCodeLogin.text.toString().trim())
        viewModelServer.responseNationalCodeByUsers.observe(this) { response ->
            when (response) {
                is NetworkResult.Success -> {
                    checkLoginAccount(response)
                }
                is NetworkResult.Error -> {
                    DynamicToast.makeError(
                        this,
                        " لطفا اینترنت خود را چک کنید"
                    ).show()
                }
                is NetworkResult.Loading -> {
                    DynamicToast.make(
                        this,
                        "لطفا صبر کنید..."
                    ).show()
                }
            }
        }
    }

}