package com.example.warehouse.view

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.activity.viewModels
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.warehouse.R
import com.example.warehouse.adapter.AdapterBikes
import com.example.warehouse.databinding.ActivityPageOfficeBinding
import com.example.warehouse.model.Bikes
import com.example.warehouse.network.NetworkResult
import com.example.warehouse.utils.BaseData
import com.example.warehouse.utils.SharedPref
import com.example.warehouse.viewmodel.ViewModelServer
import com.pranavpandey.android.dynamic.toasts.DynamicToast
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class PageOffice : AppCompatActivity() {

    private var baseData: BaseData = BaseData()
    private lateinit var binding: ActivityPageOfficeBinding
    val viewModelServer by viewModels<ViewModelServer>()
    private lateinit var sharedPref: SharedPref
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_page_office)
        sharedPref = SharedPref(this)
        onClickEvent()
    }


    override fun onStart() {
        super.onStart()
        //findSaveBikesNumber()
    }

    private fun onClickEvent() {
        binding.btnSaveBikesOfficePage.setOnClickListener {
            baseData.intent(this, SaveBikes::class.java)
        }
        binding.btnFindReportOfficePage.setOnClickListener {
            //  base.intentData(this, ReportActivity::class.java)
            DynamicToast.make(this, "فعلا این قسمت قابل ارائه نیست").show()
        }

        binding.btnAccountOfficePage.setOnClickListener {
            if (sharedPref.findKeyAccount() == 0) {
                baseData.intent(this, LoginAccount::class.java)
            } else {
                baseData.intent(this, EditAccount::class.java)
            }
        }
    }

    private fun setRecyclerview(data: ArrayList<Bikes>) {
        val recyclerview = binding.recyclerViewOfficePage
        recyclerview.layoutManager = LinearLayoutManager(this)
        val adapter = AdapterBikes(data)
        recyclerview.adapter = adapter
    }


    private fun fetchDataUser() {
        sharedPref.findNumberBikes().let { it?.toLong()
            ?.let { it1 -> viewModelServer.fetchResponseNumberBikes(it1) } }
        viewModelServer.responseNumberBikes.observe(this) { response ->
            when (response) {
                is NetworkResult.Success -> {
                    val list = ArrayList<Bikes>()
                    response.data?.let { list.addAll(it) }
                    setRecyclerview(list)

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

    private fun findSaveBikesNumber() {
        viewModelServer.findNationalCodeByUsers(sharedPref.findNumberBikes().toString().trim())
        viewModelServer.responseNationalCodeByUsers.observe(this) { response ->
            when (response) {
                is NetworkResult.Success -> {
                    try {
                        val id = response.data?.lastIndex.let {
                            if (it != null) {
                                response.data?.get(it)?.id
                            }
                        }
                        binding.txtSaveRecordOfficePage.text =
                            response.data?.get(id.toString().toInt())?.numberSaveBikes.toString()
                    }catch (e:Exception){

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
                    DynamicToast.make(this, "لطفا صبر کنید...").show()
                }
            }
        }
    }


}