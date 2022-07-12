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
import com.example.warehouse.viewmodel.viewModel
import com.example.warehouse.databinding.ActivityMainBinding
import com.example.warehouse.network.NetworkResult
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MainActivity : AppCompatActivity(),FetchData  {



    private val viewModel by viewModels<viewModel>()
    lateinit var dataBinder: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        dataBinder = DataBindingUtil.setContentView(this, R.layout.activity_main)
        //    onClick()
        isCheck()
        onClick()
        actionList()


    }


    private fun onClick() {
        dataBinder.scanner.setOnClickListener {
            val intent = Intent(this@MainActivity, ScanActivity::class.java)
            startActivity(intent)
            finish()
        }
        dataBinder.btn.setOnClickListener {
          //  viewModel.createBody(get(Body(bikes = (viewModel.response.value?.data!!.lastIndex + 1))))
        }
    }



    private fun fetchData() {
        viewModel.fetchResponse()
        viewModel.response.observe(this) { response ->
            when (response) {
                is NetworkResult.Success -> {

              //      Log.e("ahmadreza", "fetchData: " + response.data.toString() )
                  // Toast.makeText(this, response.data.toString().trim(), Toast.LENGTH_SHORT).show()
//                    val data = ArrayList<Bikes>()
//                    response.data?.let {
//                        data.addAll(it)
//                    }
//                    val b = data[response.data!!.lastIndex].id
//                    Toast.makeText(this,"ahmad  $b"
//                        , Toast.LENGTH_SHORT).show()
                }
                is NetworkResult.Error -> {
               //     Log.e("ahmadreza", "fetchData: " + response.message.toString() )
                 Toast.makeText(this, response.message, Toast.LENGTH_SHORT).show()
                }
                is NetworkResult.Loading -> {
                    Toast.makeText(this, "Please Wait", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    fun actionList() {
        // getting the recyclerview by its id
        val recyclerview = dataBinder.recycleviewBody

        // this creates a vertical layout Manager
        recyclerview.layoutManager = LinearLayoutManager(this)

        // ArrayList of class ItemsViewModel
        val data = ArrayList<Body>()
        data.add(Body(name = "پایه نگهدارنده قاب زنجیر"))
        data.add(Body(name = "تنه"))
        data.add(Body(name = "زنجیر"))
        data.add(Body(name = "قاب زنجیر"))
        data.add(Body(name = "قاب روی تنه راست"))
        data.add(Body(name = "قاب روی تنه چپ"))
        data.add(Body(name = "پیچ قاب تنه کوتاه"))
        data.add(Body(name = "پیچ قاب تنه بلند"))
        data.add(Body(name = "پیچ خودکار قاب تنه"))
      //  Log.e("ahmadreza", "fetchData: " + (viewModel.response.value?.data!!.lastIndex + 1))


        // This loop will create 20 Views containing
        // the image with the count of view
//        for (i in 1..20) {
//            data.add(NoteModel(R.drawable.ic_baseline_folder_24, "Item " + i))
//        }

        // This will pass the ArrayList to our Adapter
        val adapter = Adapter(data)

        // Setting the Adapter with the recyclerview
        recyclerview.adapter = adapter
    }

    private fun isCheck() {

        dataBinder.command.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                dataBinder.commandList.visibility = View.VISIBLE
            }else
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

//        dataBinder.frontWheel.setOnCheckedChangeListener { _, isChecked ->
//            if (isChecked) {
//                dataBinder.frontWheelList.visibility = View.VISIBLE
//            } else {
//                dataBinder.frontWheelList.visibility = View.GONE
//            }
    }


//        dataBinder.lock.setOnCheckedChangeListener { _, isChecked ->
//            if (isChecked) {
//                dataBinder.lockList.visibility = View.VISIBLE
//            } else {
//                dataBinder.lockList.visibility = View.GONE
//            }
//        }
//        dataBinder.theSaddle.setOnCheckedChangeListener { _, isChecked ->
//            if (isChecked) {
//                dataBinder.theSaddleList.visibility = View.VISIBLE
//            } else {
//                dataBinder.theSaddleList.visibility = View.GONE
//            }
//        }
//        dataBinder.stirrup.setOnCheckedChangeListener { _, isChecked ->
//            if (isChecked) {
//                dataBinder.stirrupList.visibility = View.VISIBLE
//            } else {
//                dataBinder.stirrupList.visibility = View.GONE
//            }
//        }
//    }

}