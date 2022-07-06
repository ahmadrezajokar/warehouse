package com.example.warehouse

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import androidx.databinding.DataBindingUtil
import com.example.warehouse.databinding.ActivityMainBinding
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var dataBinder: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        dataBinder = DataBindingUtil.setContentView(this, R.layout.activity_main)
        onClick()
        isCheck()
    }


    private fun onClick() {
        dataBinder.scanner.setOnClickListener {
            val intent = Intent(this@MainActivity, ScanActivity::class.java)
            startActivity(intent)
            finish()
        }



    }

    private fun isCheck(){

        dataBinder.command.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked)
                dataBinder.commandList.visibility = View.VISIBLE
            else
                dataBinder.commandList.visibility = View.GONE
        }

        dataBinder.body.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                dataBinder.bodyList.visibility = View.VISIBLE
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
        dataBinder.frontWheel.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                dataBinder.frontWheelList.visibility = View.VISIBLE
            } else {
                dataBinder.frontWheelList.visibility = View.GONE
            }
        }
        dataBinder.lock.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                dataBinder.lockList.visibility = View.VISIBLE
            } else {
                dataBinder.lockList.visibility = View.GONE
            }
        }
        dataBinder.theSaddle.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                dataBinder.theSaddleList.visibility = View.VISIBLE
            } else {
                dataBinder.theSaddleList.visibility = View.GONE
            }
        }
        dataBinder.stirrup.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                dataBinder.stirrupList.visibility = View.VISIBLE
            } else {
                dataBinder.stirrupList.visibility = View.GONE
            }
        }
    }
}