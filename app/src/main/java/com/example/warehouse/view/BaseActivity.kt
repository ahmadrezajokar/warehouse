package com.example.warehouse.view

import android.content.Intent
import android.content.pm.PackageManager
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.telephony.TelephonyManager
import android.util.Log
import androidx.activity.viewModels
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModel
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.warehouse.R
import com.example.warehouse.adapter.Adapter
import com.example.warehouse.adapter.AdapterBikes
import com.example.warehouse.databinding.ActivityBaseBinding
import com.example.warehouse.model.Bikes
import com.example.warehouse.model.Model
import com.example.warehouse.model.User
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

    }

    private fun onclick() {
        binding.btnSaveBikes.setOnClickListener {
            base.intentData(this, DataRecordingActivity::class.java)
        }
        binding.btnFindReport.setOnClickListener {
            base.intentData(this, ReportActivity::class.java)
        }
        binding.btnSaveRecord.text = sharedPref?.findNumberSaveBikes().toString()
        binding.btnAccount.setOnClickListener {
            if (sharedPref?.findKeyAccount() == 0){
                base.intentData(this, LoginActivity::class.java)
            }else
            {
                base.intentData(this, EditActivity::class.java)
            }
        }
    }

    private fun idSetRecycleview(data: ArrayList<User>) {
        val recyclerview = binding.recyclerView
        recyclerview.layoutManager = LinearLayoutManager(this)
//        for (i in 1..20) {
//           data.add(NoteModel(R.drawable.ic_baseline_folder_24, "Item " + i))
//        }
        val adapter = AdapterBikes(data)
        recyclerview.adapter = adapter
    }




}