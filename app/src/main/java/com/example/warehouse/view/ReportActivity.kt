package com.example.warehouse.view

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.warehouse.R
import com.example.warehouse.adapter.AdapterBikes
import com.example.warehouse.databinding.ActivityReportBinding
import com.example.warehouse.model.Bikes
import com.example.warehouse.model.User
import com.example.warehouse.network.NetworkResult
import com.example.warehouse.viewmodel.viewModel
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanIntentResult
import com.journeyapps.barcodescanner.ScanOptions
import com.pranavpandey.android.dynamic.toasts.DynamicToast
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ReportActivity : AppCompatActivity() {

    private val viewmodel by viewModels<viewModel>()
    private lateinit var binding: ActivityReportBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this,R.layout.activity_report)
        onclick()
    }

    fun onclick(){
        binding.btnScanner.setOnClickListener {
            onButtonClick()
        }
    }

    private val barcodeLauncher = registerForActivityResult(
        ScanContract()
    ) { result: ScanIntentResult ->
        if (result.contents == null) {

        } else {
            val strs = result.contents.split("bid=").last().toString().trim()
            fetchDataUser(strs.toLong())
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

    private fun onButtonClick() {
        barcodeLauncher.launch(ScanOptions())
    }

    private fun fetchDataUser(str: Long) {
        viewmodel.fetchResponseNumberBikes(str)
        viewmodel.responseNumberBikes.observe(this) { response ->
            when (response) {
                is NetworkResult.Success -> {
                    try {
                        val list = ArrayList<Bikes>()
                        response.data?.let { list.addAll(it) }
                        idSetRecycleview(list)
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
}