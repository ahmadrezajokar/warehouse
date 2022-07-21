package com.example.warehouse

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.warehouse.databinding.ActivityEditBinding
import com.example.warehouse.network.NetworkResult
import com.example.warehouse.viewmodel.viewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class EditActivity : AppCompatActivity() {

//    private var adapter: Adapter? = null
//    private val viewModel by viewModels<viewModel>()
    private lateinit var dataBinder:ActivityEditBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        dataBinder = DataBindingUtil.setContentView(this,R.layout.activity_edit)
        isCheck()

        val intent:Intent  = getIntent()
        intent.getIntExtra("position",0)

    }

//    private fun fetchData() {
//        viewModel.fetchBody()
//        viewModel.responseb.observe(this) { response ->
//            when (response) {
//                is NetworkResult.Success ->
//                    ReView(response)
//                is NetworkResult.Error -> {
//                        Log.e("ahmadreza", "fetchData: " + response.message.toString() )
//                    Toast.makeText(this, response.message, Toast.LENGTH_SHORT).show()
//                }
//                is NetworkResult.Loading -> Toast.makeText(this, "Please Wait", Toast.LENGTH_SHORT).show()
//            }
//        }
//    }
//
//    private fun ReView(response: NetworkResult.Success<List<Body>>) {
//        val data = ArrayList<Body>()
//        response.data?.let {
//            data.addAll(it)
//        }
//        val manager = LinearLayoutManager(this)
//        dataBinder.recycleviewBody.layoutManager = manager
//        adapter = Adapter(this,data)
//        dataBinder.recycleviewBody.adapter = adapter
//    }


    private fun isCheck() {

        dataBinder.command.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                dataBinder.commandList.visibility = View.VISIBLE

            } else
                dataBinder.commandList.visibility = View.GONE
        }

        dataBinder.body.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                dataBinder.bodyList.visibility = View.VISIBLE
            //    fetchData()
            } else {
                dataBinder.bodyList.visibility = View.GONE
            }
        }

        dataBinder.backWheel.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                dataBinder.backWheelList.visibility = View.VISIBLE
            } else {
                dataBinder.backWheelList.visibility = View.GONE
            }
        }

//        dataBinder.frontWheel.setOnCheckedChangeListener { _, isChecked ->
//            if (isChecked) {
//                dataBinder.frontWheelList.visibility = View.VISIBLE
//            } else {
//                dataBinder.frontWheelList.visibility = View.GONE
//            }


    }
}