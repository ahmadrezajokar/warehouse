package com.example.warehouse.view

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.example.warehouse.R
import com.example.warehouse.databinding.ActivityEditBinding
import com.example.warehouse.model.Users
import com.example.warehouse.network.NetworkResult
import com.example.warehouse.utils.SharedPref
import com.example.warehouse.viewmodel.ViewModelServer
import com.pranavpandey.android.dynamic.toasts.DynamicToast
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class EditAccount : AppCompatActivity() {

    private val viewModelServer by viewModels<ViewModelServer>()
    private lateinit var binding: ActivityEditBinding
    private var sharedPref: SharedPref? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_edit)
        sharedPref = SharedPref(this)
        onClickEvent()
    }


    override fun onStart() {
        super.onStart()
        findDataAccountUsers()
    }

    private fun onClickEvent() {
        binding.btnLogout.setOnClickListener {
            sharedPref?.saveKeyAccount(0)
            sharedPref?.saveNumberSaveBikes(0)
            DynamicToast.makeWarning(this, "شما از حساب خارج شدید").show()
            finish()
        }
        binding.btnArrowBackEdit.setOnClickListener {
            super.onBackPressed()

        }
        binding.btnEditAccount.setOnClickListener {
            if (binding.editNameEdit.text.toString().trim()
                    .isNotEmpty() && binding.editLastNameEdit.text.toString()
                    .trim().isNotEmpty() && binding.editNationalCodeEdit.text.toString().trim()
                    .isNotEmpty() && binding.editPhoneNumberEdit.text.toString().trim().isNotEmpty()
                && binding.editPasswordAccountEdit.text.toString().trim().isNotEmpty()
                && binding.editPasswordCurrentEdit.text.toString().trim().isNotEmpty()
            ) {
                if (binding.editPasswordAccountEdit.text.toString() == binding.editPasswordCurrentEdit.text.toString()) {
                    try {
                        viewModelServer.updateUser(
                            Users(
                                name = binding.editNameEdit.text.toString().trim(),
                                lastName = binding.editLastNameEdit.text.toString().trim(),
                                nationalCode = binding.editNationalCodeEdit.text.toString().trim(),
                                phone = binding.editPhoneNumberEdit.text.toString().trim(),
                                password = binding.editPasswordAccountEdit.text.toString().trim(),
                                IEMI = null,
                                numberSaveBikes = sharedPref?.findNumberSaveBikes()
                            ), sharedPref?.findNationalCodeRegister().toString()
                        )
                        DynamicToast.makeSuccess(this, "با موفقیت تغییرات ثبت شد").show()
                    } catch (exception: Exception) {
                        DynamicToast.makeError(this, "متاسفانه مشکلی پیش آمده").show()
                    }
                } else {
                    DynamicToast.makeError(this, "رمز ورود یا تایید رمز ورود یکسان نیست").show()
                }
            } else {
                DynamicToast.makeWarning(this, "یکی از فیلد ها خالی میباشد").show()
            }
        }
    }

    private fun findDataAccountUsers() {
        viewModelServer.findNationalCodeByUsers(sharedPref?.findNationalCodeRegister().toString())
        viewModelServer.responseNationalCodeByUsers.observe(this) { response ->
            when (response) {
                is NetworkResult.Success -> {
                    try {
                        val list = ArrayList<Users>()
                        response.data?.let { list.addAll(it) }
                        binding.editNameEdit.setText(response.data?.get(response.data.lastIndex)?.name)
                        binding.editLastNameEdit.setText(response.data?.get(response.data.lastIndex)?.lastName)
                        binding.editNationalCodeEdit.setText(response.data?.get(response.data.lastIndex)?.nationalCode)
                        binding.editPhoneNumberEdit.setText(response.data?.get(response.data.lastIndex)?.phone)
                        binding.editPasswordAccountEdit.setText(response.data?.get(response.data.lastIndex)?.password)
                        binding.editPasswordCurrentEdit.setText(response.data?.get(response.data.lastIndex)?.password)
                        response.data?.get(response.data.lastIndex)?.numberSaveBikes?.let {
                            sharedPref?.saveNumberSaveBikes(
                                it
                            )
                        }
                    } catch (e: Exception) {
                        DynamicToast.makeError(this, "متاسفانه مشکلی پیش امده").show()
                    }
                    if (response.data?.isEmpty() == true) {
                        sharedPref?.saveKeyAccount(0)
                    }
                }
                is NetworkResult.Error -> {
                    DynamicToast.makeError(
                        this,
                        " لطفا اینترنت خود را چک کنید"
                    ).show()
                    finish()
                }
                is NetworkResult.Loading -> {
                    DynamicToast.make(this, "صبر کنید ...").show()
                }
            }
        }
    }


    override fun onBackPressed() {

    }
}
