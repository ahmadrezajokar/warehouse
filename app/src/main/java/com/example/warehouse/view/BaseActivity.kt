package com.example.warehouse.view

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.viewModels
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.warehouse.R
import com.example.warehouse.adapter.AdapterBikes
import com.example.warehouse.databinding.ActivityBaseBinding
import com.example.warehouse.model.Bikes
import com.example.warehouse.network.NetworkResult
import com.example.warehouse.utils.Base
import com.example.warehouse.utils.SharedPref
import com.example.warehouse.viewmodel.viewModel
import com.pranavpandey.android.dynamic.toasts.DynamicToast
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class BaseActivity : AppCompatActivity() {

    private var base: Base = Base()
    private lateinit var binding: ActivityBaseBinding
    val viewmodel by viewModels<viewModel>()
    private  var sharedPref:SharedPref? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_base)
        sharedPref = SharedPref(this)
        onclick()
    }

    override fun onStart() {
        super.onStart()
 //       fetchDataUser()

        if (sharedPref?.findKeyAccount() == 1){
            fetchIdUser()
            binding.btnSaveRecord.text = sharedPref?.findNumberSaveBikes().toString()
        }else{
            return
        }

    }

    private fun onclick() {
        binding.btnSaveBikes.setOnClickListener {
            base.intentData(this, DataRecordingActivity::class.java)
        }
        binding.btnFindReport.setOnClickListener {
          //  base.intentData(this, ReportActivity::class.java)
            DynamicToast.make(this,"فعلا این قسمت قابل ارائه نیست").show()
        }

        binding.btnAccount.setOnClickListener {
            if (sharedPref?.findKeyAccount() == 0){
                base.intentData(this, LoginActivity::class.java)
            }else
            {
                base.intentData(this, EditActivity::class.java)
            }
        }
    }

    private fun idSetRecycleview(data: ArrayList<Bikes>) {
        val recyclerview = binding.recyclerView
        recyclerview.layoutManager = LinearLayoutManager(this)
//        for (i in 1..20) {
//           data.add(NoteModel(R.drawable.ic_baseline_folder_24, "Item " + i))
//        }
        val adapter = AdapterBikes(data)
        recyclerview.adapter = adapter
    }


    private fun fetchDataUser() {
        sharedPref?.findNumberBikes()?.let { viewmodel.fetchResponseNumberBikes(it) }
        viewmodel.responseNumberBikes.observe(this) { response ->
            when (response) {
                is NetworkResult.Success -> {
                    val list = ArrayList<Bikes>()
                    response.data?.let { list.addAll(it) }
                    idSetRecycleview(list)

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


    private fun fetchIdUser() {
        viewmodel.fetchResponseUserCodMli(sharedPref?.findCodeMliRegister().toString())
        viewmodel.responseUser.observe(this) { response ->
            when (response) {
                is NetworkResult.Success -> {
                    sharedPref?.saveIdUser(response.data?.lastIndex?.plus(1).toString())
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