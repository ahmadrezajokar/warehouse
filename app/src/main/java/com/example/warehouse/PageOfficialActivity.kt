package com.example.warehouse

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.warehouse.databinding.ActivityPageOfficialBinding
import com.example.warehouse.network.NetworkResult
import com.example.warehouse.viewmodel.viewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class PageOfficialActivity : AppCompatActivity() {

    private var adapter: AdapterBikes? = null
    val viewModel by viewModels<viewModel>()
    lateinit var binding: ActivityPageOfficialBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_page_official)
        onclick()
        fetchData()
    }


    fun onclick() {
        binding.btnScan.setOnClickListener {
            val intent: Intent = Intent(this, ScanActivity::class.java)
            startActivity(intent)
            finish()
        }
    }


    private fun fetchData() {
        viewModel.fetchResponse()
        viewModel.response.observe(this) { response ->
            when (response) {
                is NetworkResult.Success -> setupRecycleView(response)
                is NetworkResult.Error -> Toast.makeText(this, response.message, Toast.LENGTH_SHORT)
                    .show()
                is NetworkResult.Loading -> Toast.makeText(this, "Please Wait", Toast.LENGTH_SHORT)
                    .show()
            }
        }
    }

    private fun setupRecycleView(response: NetworkResult<List<Bikes>>) {
        val data = ArrayList<Bikes>()
        response.data?.let {
            data.addAll(it)
        }
        if (data.size == null) {
            binding.textCheck.visibility = View.VISIBLE
        } else
            binding.textCheck.visibility = View.GONE

        val manager = LinearLayoutManager(this)
        binding.recycleview.layoutManager = manager
        adapter = AdapterBikes(this,data)
        binding.recycleview.adapter = adapter
    }


}