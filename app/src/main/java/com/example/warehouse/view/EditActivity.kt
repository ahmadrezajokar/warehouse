package com.example.warehouse.view

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.example.warehouse.R
import com.example.warehouse.databinding.ActivityEditBinding
import com.example.warehouse.model.User
import com.example.warehouse.network.NetworkResult
import com.example.warehouse.utils.Base
import com.example.warehouse.utils.SharedPref
import com.example.warehouse.viewmodel.viewModel
import com.pranavpandey.android.dynamic.toasts.DynamicToast
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class EditActivity : AppCompatActivity() {


    private var base: Base = Base()
    private val viewmodel by viewModels<viewModel>()
    private lateinit var binding:ActivityEditBinding
    private var sharedPref:SharedPref? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_edit)
        sharedPref = SharedPref(this)
        onClick()
    }

    override fun onStart() {
        super.onStart()
        fetchDataUser()
    }

    fun onClick(){
        binding.btnLogout.setOnClickListener {
            sharedPref?.saveKeyAccount(0)
            sharedPref?.saveNumberSaveBikes(0)
            DynamicToast.makeWarning(this,"شما از حساب خارج شدید").show()
            finish()
        }
        binding.btnArrowBack.setOnClickListener {
            onBackPressed()
        }
        binding.btnEdit.setOnClickListener {
            if (binding.editName.text.toString().trim()
                    .isNotEmpty() && binding.editLastName.text.toString()
                    .trim().isNotEmpty() && binding.editCodeNational.text.toString().trim()
                    .isNotEmpty() && binding.editNumberPhone.text.toString().trim().isNotEmpty()
                && binding.editPassword.text.toString().trim().isNotEmpty()
                && binding.editPasswordCurrent.text.toString().trim().isNotEmpty()
            ) {
                if (binding.editPassword.text.toString() ==  binding.editPasswordCurrent.text.toString()){
                    try {
                        viewmodel.updateUser(User(name = binding.editName.text.toString().trim(),
                            lastName = binding.editLastName.text.toString().trim(), codeMili = binding.editCodeNational.text.toString().trim(),
                            phone = binding.editNumberPhone.text.toString().trim(),
                            password = binding.editPassword.text.toString().trim(), IEMI = null, numberSaveBikes = sharedPref?.findNumberSaveBikes()
                        ),sharedPref?.findCodeMliRegister().toString())

                        sharedPref?.saveRegister(name = binding.editName.text.toString().trim(),
                            lastName = binding.editLastName.text.toString().trim(), codeMli = binding.editCodeNational.text.toString().trim(),
                            phone = binding.editNumberPhone.text.toString().trim(),
                            password = binding.editPassword.text.toString().trim(), Iemi = null)
                        finish()
                        DynamicToast.makeSuccess(this,"با موفقیت تغییرات ثبت شد").show()
                    } catch (exception: Exception) {
                        DynamicToast.makeError(this, "متاسفانه مشکلی پیش آمده").show()
                    }
                }else{
                    DynamicToast.makeError(this,"رمز ورود یا تایید رمز ورود یکسان نیست").show()
                }
            }else{

            }
        }
    }
    private fun fetchDataUser() {
        viewmodel.fetchResponseUserCodMli(sharedPref?.findCodeMliRegister().toString())
        viewmodel.responseUser.observe(this) { response ->
            when (response) {
                is NetworkResult.Success -> {
                    if (response.data?.isEmpty() == true){
                        base.intentData(this,LoginActivity::class.java)
                        finish()
                    }
                    try {
                        val list = ArrayList<User>()
                        response.data?.let { list.addAll(it) }
                        binding.editName.setText(response.data?.get(response.data.lastIndex)?.name )
                        binding.editLastName.setText(response.data?.get(response.data.lastIndex)?.lastName )
                        binding.editCodeNational.setText(response.data?.get(response.data.lastIndex)?.codeMili )
                        binding.editNumberPhone.setText(response.data?.get(response.data.lastIndex)?.phone )
                        binding.editPassword.setText(response.data?.get(response.data.lastIndex)?.password )
                        binding.editPasswordCurrent.setText(response.data?.get(response.data.lastIndex)?.password )
//                        response.data?.get(response.data.lastIndex)?.numberSaveBikes?.let {sharedPref?.saveNumberSaveBikes(it)}
                    }catch (e:Exception){

                    }
                    if (response.data?.isEmpty() == true){
                        sharedPref?.saveKeyAccount(0)
                    }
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


    override fun onBackPressed() {
        super.onBackPressed()
    }
}
