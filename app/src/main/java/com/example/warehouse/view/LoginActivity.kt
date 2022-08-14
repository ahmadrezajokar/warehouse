package com.example.warehouse.view

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.viewModels
import androidx.databinding.DataBindingUtil
import com.example.warehouse.R
import com.example.warehouse.databinding.ActivityLoginBinding
import com.example.warehouse.model.User
import com.example.warehouse.network.NetworkResult
import com.example.warehouse.utils.Base
import com.example.warehouse.utils.SharedPref
import com.example.warehouse.viewmodel.viewModel
import com.pranavpandey.android.dynamic.toasts.DynamicToast
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class LoginActivity : AppCompatActivity() {

    private var res = null
    private var base: Base = Base()
    private val viewmodel by viewModels<viewModel>()
    private var sharedPref: SharedPref? = null
    private lateinit var binding: ActivityLoginBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_login)
        sharedPref = SharedPref(this)
        onClick()
    }

    fun onClick() {
        binding.textRegister.setOnClickListener {
            base.intentData(this, RegisterActivity::class.java)
        }

        binding.btnLogin.setOnClickListener {
            if (binding.editCodeNational.text.toString().trim()
                    .isNotEmpty() && binding.editPassword.text.toString().trim().isNotEmpty()
            ) {
                fetchDataUser()
            }
        }
    }

    private fun checkPassword(response: NetworkResult.Success<List<User>>) {
        if ((binding.editCodeNational.text.toString() == response.data?.get(response.data.lastIndex)?.codeMili) && (response.data.get(
                response.data.lastIndex).password
            == binding.editPassword.text.toString())
        ) {
            try {
                sharedPref?.saveKeyAccount(1)
                sharedPref?.saveRegister(codeMli = binding.editCodeNational.text.toString().trim())
                response.data.get(
                    response.data.lastIndex).numberSaveBikes?.let {
                    sharedPref?.saveNumberSaveBikes(it)
                }
                finish()
                DynamicToast.makeSuccess(this, "با موفقیت وارد شدید").show()
            } catch (exception: Exception) {
                DynamicToast.makeError(this, "متاسفانه مشکلی پیش آمده").show()
            }
        }else{
            DynamicToast.makeError(this,"رمز ورود و کدملی را اشتباه وارد کردید").show()
        }
    }

    private fun fetchDataUser() {
        viewmodel.fetchResponseUserCodMli(binding.editCodeNational.text.toString().trim())
        viewmodel.responseUser.observe(this) { response ->
            when (response) {
                is NetworkResult.Success -> {
                    if (response.data?.isEmpty() == true){
                        DynamicToast.make(this,"لطفا اول ثبت نام کنید").show()
                    }else
                    checkPassword(response)
                }
                is NetworkResult.Error -> {
                    DynamicToast.makeError(this,
                        " لطفا اینترنت خود را چک کنید").show()
                    finish()
                }
                is NetworkResult.Loading -> {
                    DynamicToast.make(this, "Please Wait").show()
                }
            }
        }
    }

}