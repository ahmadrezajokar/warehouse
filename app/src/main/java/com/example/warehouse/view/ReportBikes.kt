package com.example.warehouse.view

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.warehouse.R
import com.example.warehouse.adapter.AdapterBikes
import com.example.warehouse.databinding.ActivityBikesReportBinding
import com.example.warehouse.model.Bikes
import com.example.warehouse.network.NetworkResult
import com.example.warehouse.viewmodel.ViewModelServer
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanIntentResult
import com.journeyapps.barcodescanner.ScanOptions
import com.pranavpandey.android.dynamic.toasts.DynamicToast
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ReportBikes : AppCompatActivity() {

    private val viewModelServer by viewModels<ViewModelServer>()
    private lateinit var binding: ActivityBikesReportBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this,R.layout.activity_bikes_report)
        onClickEvent()
    }

    private fun onClickEvent(){
        binding.btnQrScannerBikesReport.setOnClickListener {
            onQrButtonClick()
        }
    }

    private val barcodeLauncher = registerForActivityResult(
        ScanContract()
    ) { result: ScanIntentResult ->
        if (result.contents == null) {

        } else {
            val result = result.contents.split("bid=").last().toString().trim()
            fetchDataNumberBikes(result.toLong())
        }
    }

    private fun onQrButtonClick() {
        barcodeLauncher.launch(ScanOptions())
    }

    private fun fetchDataNumberBikes(str: Long) {
        viewModelServer.fetchResponseNumberBikes(str)
        viewModelServer.responseNumberBikes.observe(this) { response ->
            when (response) {
                is NetworkResult.Success -> {
                    try {
                        val list = ArrayList<Bikes>()
                        response.data?.let { list.addAll(it) }
                        setRecyclerview(list)
                    }catch (e:Exception){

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

    private fun setRecyclerview(data: ArrayList<Bikes>) {
        val recyclerview = binding.recyclerViewBikesReport
        recyclerview.layoutManager = LinearLayoutManager(this)
        val adapter = AdapterBikes(data)
        recyclerview.adapter = adapter
    }

}