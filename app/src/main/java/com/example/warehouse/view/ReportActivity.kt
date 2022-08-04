package com.example.warehouse.view

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.warehouse.R
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ReportActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_report)
    }

}