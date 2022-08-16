package com.example.warehouse.view

import android.os.Bundle
import android.util.Log
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.warehouse.R.*
import com.example.warehouse.adapter.Adapter
import com.example.warehouse.databinding.ActivityMainBinding
import com.example.warehouse.model.Bikes
import com.example.warehouse.model.Documents
import com.example.warehouse.model.Model
import com.example.warehouse.model.User
import com.example.warehouse.network.NetworkResult
import com.example.warehouse.utils.SharedPref
import com.example.warehouse.viewmodel.viewModel
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.pranavpandey.android.dynamic.toasts.DynamicToast
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MainActivity() : AppCompatActivity() {

    private var s = 0
    private var ischeckBody = 0
    private var ischeckCommand = 0
    private var ischeckBackWheel = 0
    private var ischeckFrontWheel = 0
    private var ischeckLock = 0
    private var ischeckStirrup = 0
    private var ischeckTSaddle = 0
    val data = ArrayList<Model>()
    private lateinit var sharedPref: SharedPref
    private var adapter: Adapter? = null
    val viewmodel by viewModels<viewModel>()
    private val viewModel by viewModels<viewModel>()
    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, layout.activity_main)
        sharedPref = SharedPref(this)
        binding.textToolbar.text = sharedPref.findNumberBikes().toString()
        onclick()

    }

    override fun onStart() {
        super.onStart()
        fetchDataUser()
    }

    private fun onclick() {
        binding.textBody.setOnClickListener {
            data.clear()
            data.add(Model(name = "پایه نگهدارنده قاب زنجیر", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "تنه", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "زنجیر", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "قاب زنجیر", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "قاب روی تنه راست", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "قاب روی تنه چپ", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "پیچ قاب تنه کوتاه", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "پیچ قاب تنه بلند", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "پیچ خودکار قاب تنه", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "پیچ  سبد", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "واشر تخت سبد", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "واشر فنری سبد", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "کنس دوشاخه جلو", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "مهره واشردار نصب دوشاخه", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "مهره نصب دوشاخه", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "واشر دوشاخه", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "ساچمه ریلی دوشاخه", bikes = Bikes(id = sharedPref.findidBikes())))
            showBottomSheetDialog(1)
        }
        binding.textCommand.setOnClickListener {
            data.clear()
            data.add(Model(name = "لاستیک دستگیره سمت چپ", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "زنگ هشدار", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "مکانیزم فرمان", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "بارکد فرمان", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "شیلد بارکد فرمان", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "پرچ بارکد فرمان", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "پین کتی", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "پیچ رگلاژ سیم ترمز", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "پیچ نصب کتی", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "نگهدارنده فرمان", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "پیچ نگهدارنده فرمان", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "اسپیسر فرمان", bikes = Bikes(id = sharedPref.findidBikes())))
            showBottomSheetDialog(2)
        }
        binding.textBackWheel.setOnClickListener {
            data.clear()
            data.add(Model(name = "پین نصب لنت ترمز عقب", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "فنر لنت ترمز عقب", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "پین اهرم ترمز عقب", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "مهره نگهدارنده اهرم ترمز عقب", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "رینگ چرخ عقب", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "کاسه ترمز چرخ عقب", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "میل توپی چرخ عقب ", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "مهره نفس گیر عقب", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "مهره پشت مهره نفس گیر چپ", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "مهره پشت مهره نفس گیر راست", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "خورشیدی عقب", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "سفت کننده زنجیر", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "سیم گیر عقب", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "پیچ رگلاژ زنجیر", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "مهره رگلاژ زنجیر", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "پیچ مهره و واشر ترمز عقب", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "پیچ و مهره اهرم بندی سیم ترمز عقب", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "فنر برگشت ترمز عقب", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "مهره چرخ عقب", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "روکش سیم ترمز عقب فله ", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "لاستیک عقب", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "جک", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "محافظ میل لنگ عقب", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "گلگیر عقب", bikes = Bikes(id = sharedPref.findidBikes())))
            showBottomSheetDialog(3)
        }
        binding.textFrontWheel.setOnClickListener {
            data.clear()
            data.add(Model(name = "درب رینگ جلو", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "لنت ترمز جلو", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "فنر  لنت ترمز جلو", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "اهرم بندی ترمز جلو", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "پیچ و مهره رگلاژ اهرم بندی ترمز جلو", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "هزار خاری ترمز جلو", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "میل توپی چرخ جلو", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "بلبرینگ چرخ جلو و عقب", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "مهره نفس گیر 1", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "مهره نفس گیر 2", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "مهره چرخ جلو", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "واشر خاردار", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "واشر تخت چرخ جلو", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "پیچ نصب گلگیر جلو", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "سیم گیرچاک دار ترمز جلو", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "لاستیک جلو", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "گلگیر جلو", bikes = Bikes(id = sharedPref.findidBikes())))
            showBottomSheetDialog(4)
        }
        binding.textLock.setOnClickListener {
            data.clear()
            data.add(Model(name = "درپوش آهنی قفل (کفی)", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "نگهدارنده زبانه قفل راست سه سوراخ", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "نگهدارنده زبانه قفل چپ دو سوراخ", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "بارکد قفل", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "شیشه قفل", bikes = Bikes(id = sharedPref.findidBikes())))
            showBottomSheetDialog(5)
        }
        binding.textStirrup.setOnClickListener {
            data.clear()
            data.add(Model(name = "مهره کاسه ساچمه دوچاک", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "واشر خاردار میل رکاب", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "ساچمه ریلی", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "مهره اورینگ دار", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "کاسه ساچمه بزرگ", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "پنجه رکاب راست", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "پنجه رکاب چپ", bikes = Bikes(id = sharedPref.findidBikes())))
            showBottomSheetDialog(6)
        }
        binding.textSaddle.setOnClickListener {
            data.clear()
            data.add(Model(name = "نگهدارنده دستگیره زین", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "شاسی زین", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "مهره شاسی زین", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "مهره بست زین", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "پیچ بست زین", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "نگهدارنده بست زین داخلی", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "نگهدارنده بست زین خارجی", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "نگهدارنده میله زین", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "کشویی میله زین", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "بدنه قفل زین", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "دستگیره قفل زین", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "پیچ بدنه قفل زین", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "مهره بدنه قفل زین", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "اسپیسر دستگیره قفل زین", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "پیچ آلن", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "پین دستگیره قفل زین", bikes = Bikes(id = sharedPref.findidBikes())))
            data.add(Model(name = "بست سفت کننده زین ", bikes = Bikes(id = sharedPref.findidBikes())))
            showBottomSheetDialog(7)
        }


        binding.btnSussesRegister.setOnClickListener {
            viewModel.createDocuments(Documents(text = binding.editTxtDocument.text.toString()
                .trim(), bikes = Bikes(id = sharedPref.findidBikes())))
            sharedPref.saveNumberSaveBikes(sharedPref.findNumberSaveBikes().plus(1))
            DynamicToast.makeSuccess(this, "با موفقیت ثبت شد").show()
            sharedPref.clearNumberBikes()
            Log.e("ahmadreza", "onclick: " + sharedPref.findNumberBikes() )
            finish()
        }
    }

    private fun showBottomSheetDialog(a: Int) {
        val bottomSheetDialog = BottomSheetDialog(this)
        bottomSheetDialog.setContentView(layout.bottom_sheet_behavior)
        val recyclerView = bottomSheetDialog.findViewById<RecyclerView>(id.recyclerView)
        recyclerView?.let { idSetRecycleview(it, data) }
        val btnSaveBroken = bottomSheetDialog.findViewById<FloatingActionButton>(id.btn_save_broken)
        val list: ArrayList<Model> = ArrayList()
        btnSaveBroken?.setOnClickListener {

            data.forEach { lis ->

                list.add(lis)

            }

            sendDataToServer(list, a, bottomSheetDialog)

        }

        bottomSheetDialog.show()

    }


    private fun idSetRecycleview(
        recyclerview: RecyclerView,
        data: ArrayList<Model>,
    ) {

        recyclerview.layoutManager = LinearLayoutManager(this)
//        for (i in 1..20) {
//           data.add(NoteModel(R.drawable.ic_baseline_folder_24, "Item " + i))
//        }
        adapter = Adapter(data)
        recyclerview.adapter = adapter
    }


    fun sendDataToServer(data: List<Model>, a: Int, bottomSheetDialog: BottomSheetDialog) {
        if (a == 1) {
            data.forEach {
                viewModel.createBody(it)
               // DynamicToast.makeSuccess(this,"با موفقیت قطعه ${it.name} ارسال شد").show()
            }
            DynamicToast.makeSuccess(this, "با موفقبت ثبت شد").show()
            bottomSheetDialog.dismiss()
        }
        if (a == 2) {
            data.forEach {
                viewModel.createCommand(it)
               // DynamicToast.makeSuccess(this,"با موفقیت قطعه ${it.name} ارسال شد").show()
            }
            DynamicToast.makeSuccess(this, "با موفقبت ثبت شد").show()
            bottomSheetDialog.dismiss()
        }
        if (a == 3) {
            data.forEach {
                viewModel.createBackWheel(it)
             //   DynamicToast.makeSuccess(this,"با موفقیت قطعه ${it.name} ارسال شد").show()
            }
            DynamicToast.makeSuccess(this, "با موفقبت ثبت شد").show()
            bottomSheetDialog.dismiss()
        }
        if (a == 4) {
            data.forEach {
                viewModel.createFrontWheel(it)
              //  DynamicToast.makeSuccess(this,"با موفقیت قطعه ${it.name} ارسال شد").show()
            }
//            viewModel.batchCreateFrontWheel(data)
            DynamicToast.makeSuccess(this, "با موفقبت ثبت شد").show()
            bottomSheetDialog.dismiss()
        }
        if (a == 5) {
            data.forEach {
                viewModel.createLock(it)
               // DynamicToast.makeSuccess(this,"با موفقیت قطعه ${it.name} ارسال شد").show()
            }
            DynamicToast.makeSuccess(this, "با موفقبت ثبت شد").show()
            bottomSheetDialog.dismiss()
        }
        if (a == 6) {
            data.forEach {
                viewModel.createStirrup(it)
              //  DynamicToast.makeSuccess(this,"با موفقیت قطعه ${it.name} ارسال شد").show()
            }
            DynamicToast.makeSuccess(this, "با موفقبت ثبت شد").show()
            bottomSheetDialog.dismiss()
        }
        if (a == 7) {
            data.forEach {
                viewModel.createTheSaddle(it)
              //  DynamicToast.makeSuccess(this,"با موفقیت قطعه ${it.name} ارسال شد").show()
            }
            DynamicToast.makeSuccess(this, "با موفقبت ثبت شد").show()
            bottomSheetDialog.dismiss()
        }
    }

    override fun onBackPressed() {
        DynamicToast.makeWarning(this,"لطفا گزینه ثبت خرابی را بزنید").show()
    }

    private fun fetchDataUser() {
        sharedPref.findNumberBikes().let { viewmodel.fetchResponseNumberBikes(it) }
        viewmodel.responseNumberBikes.observe(this) { response ->
            when (response) {
                is NetworkResult.Success -> {
                    sharedPref.saveidBikes(response.data?.lastIndex?.let {
                        response.data.get(it).id
                    })
                }
                is NetworkResult.Error -> {
                    DynamicToast.makeError(this,
                        "بارکد تکراری میباشد قبلا ثبت شده است").show()
                    finish()

                }
                is NetworkResult.Loading -> {
                    DynamicToast.make(this, "Please Wait").show()
                }
            }
        }
    }

}
//    override fun onStart() {
//        super.onStart()
//        fetchDataId()
//    }
//    override fun onDestroy() {
//        super.onDestroy()
//        finish()
//    }
//    private fun fetchDataId() {
//        viewModel.fetchResponse()
//        viewModel.response.observe(this) { response ->
//            when (response) {
//                is NetworkResult.Success -> {
//                    response.data?.lastIndex?.let { s = (it + 1) }
//                    DynamicToast.makeSuccess(this, "با موفقیت ارسال شد").show()
//                }
//                is NetworkResult.Error -> {
//                    DynamicToast.makeError(this,
//                        " لطفا اینترنت خود را چک کنید و از دوباره اسکن کنید").show()
//                    val intent = Intent(this, ChassisNumberActivity::class.java)
//                    startActivity(intent)
//                    finish()
//                }
//                is NetworkResult.Loading -> {
//                    DynamicToast.make(this, "Please Wait").show()
//                }
//            }
//        }
//    }
////        if (!isNetworkConnected()) {
////            AlertDialog.Builder(this).setTitle("اتصال اینترنت قطع است")
////                .setMessage("اتصال اینترنت خود را بررسی کنید")
////                .setNegativeButton("متوجه شدم") { _, _ ->
////                    finish()
////                }
////                .setPositiveButton("بررسی اتصال") { _, _ ->
////                    if (!isNetworkConnected()) {
////                        AlertDialog.Builder(this).setTitle("اتصال اینترنت قطع است")
////                            .setMessage("اتصال اینترنت خود را بررسی کنید")
////                            .setNegativeButton("متوجه شدم") { _, _ ->
////                                finish()
////                            }
////                            .setIcon(android.R.drawable.ic_dialog_alert)
////                            .show()
////                    } else {
////                        try {
////                            DynamicToast.makeSuccess(this, "تبریک متصل هستید").show()
////                            if (id == 1) {
////                                val list = ArrayList<Model>()
////                                list.addAll(Model(name = name,
////                                    anInt = anInt,
////                                    users = Bikes(id = s)))
////                                viewModel.batchCreateBody()
////                            }
////                            if (id == 2) {
////                                viewModel.createCommand(Model(name = name,
////                                    anInt = anInt,
////                                    users = Bikes(id = s)))
////                            }
////                            if (id == 3) {
////                                viewModel.createBackWheel(Model(name = name,
////                                    anInt = anInt,
////                                    users = Bikes(id = s)))
////                            }
////                            if (id == 4) {
////                                viewModel.createFrontWheel(Model(name = name,
////                                    anInt = anInt,
////                                    users = Bikes(id = s)))
////                            }
////                            if (id == 5) {
////                                viewModel.createLock(Model(name = name,
////                                    anInt = anInt,
////                                    users = Bikes(id = s)))
////                            }
////                            if (id == 6) {
////                                viewModel.createStirrup(Model(name = name,
////                                    anInt = anInt,
////                                    users = Bikes(id = s)))
////                            }
////                            if (id == 7) {
////                                viewModel.createTheSaddle(Model(name = name,
////                                    anInt = anInt,
////                                    users = Bikes(id = s)))
////                            }
////                        } catch (exception: Exception) {
////                            DynamicToast.makeSuccess(this, "ارتباط شما قطع میباشد").show()
////                        }
////                    }
////                }
////                .setIcon(android.R.drawable.ic_dialog_alert)
////                .show()
////        } else {
////            try {
////                if (id == 1) {
////                    viewModel.createBody(Model(name = name,
////                        anInt = anInt,
////                        users = Bikes(id = s)))
////                }
////                if (id == 2) {
////                    viewModel.createCommand(Model(name = name,
////                        anInt = anInt,
////                        users = Bikes(id = s)))
////                }
////                if (id == 3) {
////                    viewModel.createBackWheel(Model(name = name,
////                        anInt = anInt,
////                        users = Bikes(id = s)))
////                }
////                if (id == 4) {
////                    viewModel.createFrontWheel(Model(name = name,
////                        anInt = anInt,
////                        users = Bikes(id = s)))
////                }
////                if (id == 5) {
////                    viewModel.createLock(Model(name = name,
////                        anInt = anInt,
////                        users = Bikes(id = s)))
////                }
////                if (id == 6) {
////                    viewModel.createStirrup(Model(name = name,
////                        anInt = anInt,
////                        users = Bikes(id = s)))
////                }
////                if (id == 7) {
////                    viewModel.createTheSaddle(Model(name = name,
////                        anInt = anInt,
////                        users = Bikes(id = s)))
////                }
////            } catch (exception: Exception) {
////                DynamicToast.makeSuccess(this, "ارتباط شما قطع میباشد").show()
////            }
////        }
////
////    }
//
//    private fun onClick() {
//        dataBinder.succesB.setOnCheckedChangeListener { _, isChecked ->
//            if (isChecked) {
//                showSendData("ایا مطمئن هستید از ارسال دیتا؟",1)
//            }
//        }
//        dataBinder.succesC.setOnCheckedChangeListener { _, isChecked ->
//            if (isChecked) {
//                showSendData("ایا مطمئن هستید از ارسال دیتا؟", 2)
//            }
//        }
//        dataBinder.succesBW.setOnCheckedChangeListener { _, isChecked ->
//            if (isChecked) {
//                showSendData("ایا مطمئن هستید از ارسال دیتا؟", 3)
//            }
//        }
//        dataBinder.succesFW.setOnCheckedChangeListener { _, isChecked ->
//            if (isChecked) {
//                showSendData("ایا مطمئن هستید از ارسال دیتا؟", 4)
//            }
//        }
//        dataBinder.succesL.setOnCheckedChangeListener { _, isChecked ->
//            if (isChecked) {
//                showSendData("ایا مطمئن هستید از ارسال دیتا؟", 5)
//            }
//        }
//        dataBinder.succesS.setOnCheckedChangeListener { _, isChecked ->
//            if (isChecked) {
//                showSendData("ایا مطمئن هستید از ارسال دیتا؟", 6)
//            }
//        }
//        dataBinder.succesTS.setOnCheckedChangeListener { _, isChecked ->
//            if (isChecked) {
//                showSendData("ایا مطمئن هستید از ارسال دیتا؟", 7)
//            }
//        }
//        dataBinder.editB.setOnClickListener {
//            dataBinder.succesB.isChecked = false
//            dataBinder.succesB.isClickable = true
//            dataBinder.recycleviewBody.visibility = View.VISIBLE
//            dataBinder.radioBody.setBackgroundResource(R.drawable.cover)
//        }
//        dataBinder.editC.setOnClickListener {
//            dataBinder.succesC.isChecked = false
//            dataBinder.succesC.isClickable = true
//            dataBinder.recycleviewCommand.visibility = View.VISIBLE
//            dataBinder.radioCommand.setBackgroundResource(R.drawable.cover)
//        }
//        dataBinder.editBW.setOnClickListener {
//            dataBinder.succesBW.isChecked = false
//            dataBinder.succesBW.isClickable = true
//            dataBinder.recycleviewBackwheel.visibility = View.VISIBLE
//            dataBinder.radioBackWheel.setBackgroundResource(R.drawable.cover)
//        }
//        dataBinder.editFW.setOnClickListener {
//            dataBinder.succesFW.isChecked = false
//            dataBinder.succesFW.isClickable = true
//            dataBinder.recycleviewFrontWheel.visibility = View.VISIBLE
//            dataBinder.radioFrontWheel.setBackgroundResource(R.drawable.cover)
//        }
//        dataBinder.editL.setOnClickListener {
//            dataBinder.succesL.isChecked = false
//            dataBinder.succesL.isClickable = true
//            dataBinder.recycleviewlock.visibility = View.VISIBLE
//            dataBinder.radioLock.setBackgroundResource(R.drawable.cover)
//        }
//        dataBinder.editS.setOnClickListener {
//            dataBinder.succesS.isChecked = false
//            dataBinder.succesS.isClickable = true
//            dataBinder.recycleviewStirrup.visibility = View.VISIBLE
//            dataBinder.radioStirrup.setBackgroundResource(R.drawable.cover)
//        }
//        dataBinder.editTS.setOnClickListener {
//            dataBinder.succesTS.isChecked = false
//            dataBinder.succesTS.isClickable = true
//            dataBinder.recycleviewTheSaddle.visibility = View.VISIBLE
//            dataBinder.radioTheSaddle.setBackgroundResource(R.drawable.cover)
//        }
//        dataBinder.scanner.setOnClickListener {
//            show(texts = "آیا مطمئن هستید؟")
//        }
//        dataBinder.btnsave.setOnClickListener {
//
//        }
//        dataBinder.crdBody.setOnClickListener {
//            if (!dataBinder.succesB.isChecked) {
//                if (ischeckB == 0) {
//                    val data = ArrayList<Model>()
//                    data.add(Model(name = "پایه نگهدارنده قاب زنجیر"))
//                    data.add(Model(name = "تنه"))
//                    data.add(Model(name = "زنجیر"))
//                    data.add(Model(name = "قاب زنجیر"))
//                    data.add(Model(name = "قاب روی تنه راست"))
//                    data.add(Model(name = "قاب روی تنه چپ"))
//                    data.add(Model(name = "پیچ قاب تنه کوتاه"))
//                    data.add(Model(name = "پیچ قاب تنه بلند"))
//                    data.add(Model(name = "پیچ خودکار قاب تنه"))
//                    data.add(Model(name = "پیچ  سبد"))
//                    data.add(Model(name = "واشر تخت سبد"))
//                    data.add(Model(name = "واشر فنری سبد"))
//                    data.add(Model(name = "کنس دوشاخه جلو"))
//                    data.add(Model(name = "مهره واشردار نصب دوشاخه"))
//                    data.add(Model(name = "مهره نصب دوشاخه"))
//                    data.add(Model(name = "واشر دوشاخه"))
//                    data.add(Model(name = "ساچمه ریلی دوشاخه"))
//                    showDialogOne(data, 1)
//                    dataBinder.succesB.visibility = View.VISIBLE
//                    dataBinder.editB.visibility = View.VISIBLE
//                    ischeckB = 1
//                    dataBinder.recycleviewBody.visibility = View.VISIBLE
//                } else {
//                    dataBinder.recycleviewBody.visibility = View.GONE
//                    dataBinder.succesB.visibility = View.GONE
//                    dataBinder.editB.visibility = View.GONE
//                    ischeckB = 0
//                }
//            }
//        }
//        dataBinder.crdCommand.setOnClickListener {
//            if (!dataBinder.succesC.isChecked) {
//            if (ischeckC == 0) {
//                val data = ArrayList<Model>()
//                data.add(Model(name = "لاستیک دستگیره سمت چپ"))
//                data.add(Model(name = "زنگ هشدار"))
//                data.add(Model(name = "مکانیزم فرمان"))
//                data.add(Model(name = "بارکد فرمان"))
//                data.add(Model(name = "شیلد بارکد فرمان"))
//                data.add(Model(name = "پرچ بارکد فرمان"))
//                data.add(Model(name = "پین کتی"))
//                data.add(Model(name = "پیچ رگلاژ سیم ترمز"))
//                data.add(Model(name = "پیچ نصب کتی"))
//                data.add(Model(name = "نگهدارنده فرمان"))
//                data.add(Model(name = "پیچ نگهدارنده فرمان"))
//                data.add(Model(name = "اسپیسر فرمان"))
//                showDialogOne(data, 2)
//                ischeckC = 1
//                dataBinder.recycleviewCommand.visibility = View.VISIBLE
//                dataBinder.succesC.visibility = View.VISIBLE
//                dataBinder.editC.visibility = View.VISIBLE
//            } else {
//                ischeckC = 0
//                dataBinder.recycleviewCommand.visibility = View.GONE
//                dataBinder.succesC.visibility = View.GONE
//                dataBinder.editC.visibility = View.GONE
//            }
//         }
//        }
//        dataBinder.crdBackWheel.setOnClickListener {
//            if (!dataBinder.succesBW.isChecked) {
//                if (ischeckBW == 0) {
//                    val data = ArrayList<Model>()
//                    data.add(Model(name = "پین نصب لنت ترمز عقب"))
//                    data.add(Model(name = "فنر لنت ترمز عقب"))
//                    data.add(Model(name = "پین اهرم ترمز عقب"))
//                    data.add(Model(name = "مهره نگهدارنده اهرم ترمز عقب"))
//                    data.add(Model(name = "رینگ چرخ عقب"))
//                    data.add(Model(name = "کاسه ترمز چرخ عقب"))
//                    data.add(Model(name = "میل توپی چرخ عقب "))
//                    data.add(Model(name = "مهره نفس گیر عقب"))
//                    data.add(Model(name = "مهره پشت مهره نفس گیر چپ"))
//                    data.add(Model(name = "مهره پشت مهره نفس گیر راست"))
//                    data.add(Model(name = "خورشیدی عقب"))
//                    data.add(Model(name = "سفت کننده زنجیر"))
//                    data.add(Model(name = "سیم گیر عقب"))
//                    data.add(Model(name = "پیچ رگلاژ زنجیر"))
//                    data.add(Model(name = "مهره رگلاژ زنجیر"))
//                    data.add(Model(name = "پیچ مهره و واشر ترمز عقب"))
//                    data.add(Model(name = "پیچ و مهره اهرم بندی سیم ترمز عقب"))
//                    data.add(Model(name = "فنر برگشت ترمز عقب"))
//                    data.add(Model(name = "مهره چرخ عقب"))
//                    data.add(Model(name = "روکش سیم ترمز عقب فله "))
//                    showDialogOne(data, 3)
//                    ischeckBW = 1
//                    dataBinder.recycleviewBackwheel.visibility = View.VISIBLE
//                    dataBinder.succesBW.visibility = View.VISIBLE
//                    dataBinder.editBW.visibility = View.VISIBLE
//                } else {
//                    ischeckBW = 0
//                    dataBinder.recycleviewBackwheel.visibility = View.GONE
//                    dataBinder.succesBW.visibility = View.GONE
//                    dataBinder.editBW.visibility = View.GONE
//                }
//            }
//        }
//        dataBinder.crdFrontWheel.setOnClickListener {
//            if (!dataBinder.succesFW.isChecked) {
//                if (ischeckFW == 0) {
//                    val data = ArrayList<Model>()
//                    data.add(Model(name = "درب رینگ جلو"))
//                    data.add(Model(name = "لنت ترمز جلو"))
//                    data.add(Model(name = "فنر  لنت ترمز جلو"))
//                    data.add(Model(name = "اهرم بندی ترمز جلو"))
//                    data.add(Model(name = "پیچ و مهره رگلاژ اهرم بندی ترمز جلو"))
//                    data.add(Model(name = "هزار خاری ترمز جلو"))
//                    data.add(Model(name = "میل توپی چرخ جلو"))
//                    data.add(Model(name = "بلبرینگ چرخ جلو و عقب"))
//                    data.add(Model(name = "مهره نفس گیر 1"))
//                    data.add(Model(name = "مهره نفس گیر 2"))
//                    data.add(Model(name = "مهره چرخ جلو"))
//                    data.add(Model(name = "واشر خاردار"))
//                    data.add(Model(name = "واشر تخت چرخ جلو"))
//                    data.add(Model(name = "پیچ نصب گلگیر جلو"))
//                    data.add(Model(name = "سیم گیرچاک دار ترمز جلو"))
//                    showDialogOne(data, 4)
//                    ischeckFW = 1
//                    dataBinder.recycleviewFrontWheel.visibility = View.VISIBLE
//                    dataBinder.succesFW.visibility = View.VISIBLE
//                    dataBinder.editFW.visibility = View.VISIBLE
//                } else {
//                    ischeckFW = 0
//                    dataBinder.recycleviewFrontWheel.visibility = View.GONE
//                    dataBinder.succesFW.visibility = View.GONE
//                    dataBinder.editFW.visibility = View.GONE
//                }
//            }
//        }
//        dataBinder.crdLock.setOnClickListener {
//            if (!dataBinder.succesL.isChecked) {
//                if (ischeckL == 0) {
//                    val data = ArrayList<Model>()
//                    data.add(Model(name = "درپوش آهنی قفل (کفی)"))
//                    data.add(Model(name = "نگهدارنده زبانه قفل راست سه سوراخ"))
//                    data.add(Model(name = "نگهدارنده زبانه قفل چپ دو سوراخ"))
//                    showDialogOne(data, 5)
//                    ischeckL = 1
//                    dataBinder.recycleviewlock.visibility = View.VISIBLE
//                    dataBinder.succesL.visibility = View.VISIBLE
//                    dataBinder.editL.visibility = View.VISIBLE
//                } else {
//                    ischeckL = 0
//                    dataBinder.recycleviewlock.visibility = View.GONE
//                    dataBinder.succesL.visibility = View.GONE
//                    dataBinder.editL.visibility = View.GONE
//                }
//            }
//        }
//        dataBinder.crdStirrup.setOnClickListener {
//            if (!dataBinder.succesS.isChecked) {
//                if (ischeckS == 0) {
//                    val data = ArrayList<Model>()
//                    data.add(Model(name = "مهره کاسه ساچمه دوچاک"))
//                    data.add(Model(name = "واشر خاردار میل رکاب"))
//                    data.add(Model(name = "ساچمه ریلی"))
//                    data.add(Model(name = "مهره اورینگ دار"))
//                    data.add(Model(name = "کاسه ساچمه بزرگ"))
//                    data.add(Model(name = "پنجه رکاب راست"))
//                    data.add(Model(name = "پنجه رکاب چپ"))
//                    showDialogOne(data, 6)
//                    ischeckS = 1
//                    dataBinder.recycleviewStirrup.visibility = View.VISIBLE
//                    dataBinder.succesS.visibility = View.VISIBLE
//                    dataBinder.editS.visibility = View.VISIBLE
//                } else {
//                    ischeckS = 0
//                    dataBinder.recycleviewStirrup.visibility = View.GONE
//                    dataBinder.succesS.visibility = View.GONE
//                    dataBinder.editS.visibility = View.GONE
//                }
//            }
//        }
//        dataBinder.crdTheSaddle.setOnClickListener {
//            if (!dataBinder.succesTS.isChecked) {
//                if (ischeckTS == 0) {
//                    val data = ArrayList<Model>()
//                    data.add(Model(name = "نگهدارنده دستگیره زین"))
//                    data.add(Model(name = "شاسی زین"))
//                    data.add(Model(name = "مهره شاسی زین"))
//                    data.add(Model(name = "مهره بست زین"))
//                    data.add(Model(name = "پیچ بست زین"))
//                    data.add(Model(name = "نگهدارنده بست زین داخلی"))
//                    data.add(Model(name = "نگهدارنده بست زین خارجی"))
//                    data.add(Model(name = "نگهدارنده میله زین"))
//                    data.add(Model(name = "کشویی میله زین"))
//                    data.add(Model(name = "بدنه قفل زین"))
//                    data.add(Model(name = "دستگیره قفل زین"))
//                    data.add(Model(name = "پیچ بدنه قفل زین"))
//                    data.add(Model(name = "مهره بدنه قفل زین"))
//                    data.add(Model(name = "اسپیسر دستگیره قفل زین"))
//                    data.add(Model(name = "پیچ آلن"))
//                    data.add(Model(name = "پین دستگیره قفل زین"))
//                    data.add(Model(name = "بست سفت کننده زین "))
//                    showDialogOne(data, 7)
//                    ischeckTS = 1
//                    dataBinder.recycleviewTheSaddle.visibility = View.VISIBLE
//                    dataBinder.succesTS.visibility = View.VISIBLE
//                    dataBinder.editTS.visibility = View.VISIBLE
//                } else {
//                    ischeckTS = 0
//                    dataBinder.recycleviewTheSaddle.visibility = View.GONE
//                    dataBinder.succesTS.visibility = View.GONE
//                    dataBinder.editTS.visibility = View.GONE
//                }
//            }
//        }
//    }
////    private fun isCheck() {
////        dataBinder.body.setOnCheckedChangeListener { _, isChecked ->
////            if (isChecked) {
////                val data = ArrayList<Model>()
////                data.add(Model(name = "پایه نگهدارنده قاب زنجیر"))
////                data.add(Model(name = "تنه"))
////                data.add(Model(name = "زنجیر"))
////                data.add(Model(name = "قاب زنجیر"))
////                data.add(Model(name = "قاب روی تنه راست"))
////                data.add(Model(name = "قاب روی تنه چپ"))
////                data.add(Model(name = "پیچ قاب تنه کوتاه"))
////                data.add(Model(name = "پیچ قاب تنه بلند"))
////                data.add(Model(name = "پیچ خودکار قاب تنه"))
////                data.add(Model(name = "پیچ  سبد"))
////                data.add(Model(name = "واشر تخت سبد"))
////                data.add(Model(name = "واشر فنری سبد"))
////                data.add(Model(name = "کنس دوشاخه جلو"))
////                data.add(Model(name = "مهره واشردار نصب دوشاخه"))
////                data.add(Model(name = "مهره نصب دوشاخه"))
////                data.add(Model(name = "واشر دوشاخه"))
////                data.add(Model(name = "ساچمه ریلی دوشاخه"))
////                showDialogOne(data, 1)
////            } else {
////                dataBinder.body.isChecked = false
////                dataBinder.recycleviewBody.visibility = View.GONE
////            }
////        }
////        dataBinder.command.setOnCheckedChangeListener { _, isChecked ->
////            if (isChecked) {
////                val data = ArrayList<Model>()
////                data.add(Model(name = "لاستیک دستگیره سمت چپ"))
////                data.add(Model(name = "زنگ هشدار"))
////                data.add(Model(name = "مکانیزم فرمان"))
////                data.add(Model(name = "بارکد فرمان"))
////                data.add(Model(name = "شیلد بارکد فرمان"))
////                data.add(Model(name = "پرچ بارکد فرمان"))
////                data.add(Model(name = "پین کتی"))
////                data.add(Model(name = "پیچ رگلاژ سیم ترمز"))
////                data.add(Model(name = "پیچ نصب کتی"))
////                data.add(Model(name = "نگهدارنده فرمان"))
////                data.add(Model(name = "پیچ نگهدارنده فرمان"))
////                data.add(Model(name = "اسپیسر فرمان"))
////                showDialogOne(data, 2)
////            } else {
////                dataBinder.command.isChecked = false
////                dataBinder.recycleviewCommand.visibility = View.GONE
////            }
////        }
////        dataBinder.backWheel.setOnCheckedChangeListener { _, isChecked ->
////            if (isChecked) {
////                val data = ArrayList<Model>()
////                data.add(Model(name = "پین نصب لنت ترمز عقب"))
////                data.add(Model(name = "فنر لنت ترمز عقب"))
////                data.add(Model(name = "پین اهرم ترمز عقب"))
////                data.add(Model(name = "مهره نگهدارنده اهرم ترمز عقب"))
////                data.add(Model(name = "رینگ چرخ عقب"))
////                data.add(Model(name = "کاسه ترمز چرخ عقب"))
////                data.add(Model(name = "میل توپی چرخ عقب "))
////                data.add(Model(name = "مهره نفس گیر عقب"))
////                data.add(Model(name = "مهره پشت مهره نفس گیر چپ"))
////                data.add(Model(name = "مهره پشت مهره نفس گیر راست"))
////                data.add(Model(name = "خورشیدی عقب"))
////                data.add(Model(name = "سفت کننده زنجیر"))
////                data.add(Model(name = "سیم گیر عقب"))
////                data.add(Model(name = "پیچ رگلاژ زنجیر"))
////                data.add(Model(name = "مهره رگلاژ زنجیر"))
////                data.add(Model(name = "پیچ مهره و واشر ترمز عقب"))
////                data.add(Model(name = "پیچ و مهره اهرم بندی سیم ترمز عقب"))
////                data.add(Model(name = "فنر برگشت ترمز عقب"))
////                data.add(Model(name = "مهره چرخ عقب"))
////                data.add(Model(name = "روکش سیم ترمز عقب فله "))
////                showDialogOne(data, 3)
////            } else {
////                dataBinder.backWheel.isChecked = false
////                dataBinder.recycleviewBackwheel.visibility = View.GONE
////            }
////        }
////        dataBinder.frontWheel.setOnCheckedChangeListener { _, isChecked ->
////            if (isChecked) {
////                val data = ArrayList<Model>()
////                data.add(Model(name = "درب رینگ جلو"))
////                data.add(Model(name = "لنت ترمز جلو"))
////                data.add(Model(name = "فنر  لنت ترمز جلو"))
////                data.add(Model(name = "اهرم بندی ترمز جلو"))
////                data.add(Model(name = "پیچ و مهره رگلاژ اهرم بندی ترمز جلو"))
////                data.add(Model(name = "هزار خاری ترمز جلو"))
////                data.add(Model(name = "میل توپی چرخ جلو"))
////                data.add(Model(name = "بلبرینگ چرخ جلو و عقب"))
////                data.add(Model(name = "مهره نفس گیر 1"))
////                data.add(Model(name = "مهره نفس گیر 2"))
////                data.add(Model(name = "مهره چرخ جلو"))
////                data.add(Model(name = "واشر خاردار"))
////                data.add(Model(name = "واشر تخت چرخ جلو"))
////                data.add(Model(name = "پیچ نصب گلگیر جلو"))
////                data.add(Model(name = "سیم گیرچاک دار ترمز جلو"))
////                showDialogOne(data, 4)
////            } else {
////                dataBinder.frontWheel.isChecked = false
////                dataBinder.recycleviewFrontWheel.visibility = View.GONE
////            }
////        }
////        dataBinder.lock.setOnCheckedChangeListener { _, isChecked ->
////            if (isChecked) {
////                val data = ArrayList<Model>()
////                data.add(Model(name = "درپوش آهنی قفل (کفی)"))
////                data.add(Model(name = "نگهدارنده زبانه قفل راست سه سوراخ"))
////                data.add(Model(name = "نگهدارنده زبانه قفل چپ دو سوراخ"))
////                showDialogOne(data, 5)
////            } else {
////                dataBinder.lock.isChecked = false
////                dataBinder.recycleviewlock.visibility = View.GONE
////            }
////        }
////        dataBinder.stirrup.setOnCheckedChangeListener { _, isChecked ->
////            if (isChecked) {
////                val data = ArrayList<Model>()
////                data.add(Model(name = "مهره کاسه ساچمه دوچاک"))
////                data.add(Model(name = "واشر خاردار میل رکاب"))
////                data.add(Model(name = "ساچمه ریلی"))
////                data.add(Model(name = "مهره اورینگ دار"))
////                data.add(Model(name = "کاسه ساچمه بزرگ"))
////                data.add(Model(name = "پنجه رکاب راست"))
////                data.add(Model(name = "پنجه رکاب چپ"))
////                showDialogOne(data, 6)
////            } else {
////                dataBinder.stirrup.isChecked = false
////                dataBinder.recycleviewStirrup.visibility = View.GONE
////            }
////        }
////        dataBinder.theSaddle.setOnCheckedChangeListener { _, isChecked ->
////            if (isChecked) {
////                val data = ArrayList<Model>()
////                data.add(Model(name = "نگهدارنده دستگیره زین"))
////                data.add(Model(name = "شاسی زین"))
////                data.add(Model(name = "مهره شاسی زین"))
////                data.add(Model(name = "مهره بست زین"))
////                data.add(Model(name = "پیچ بست زین"))
////                data.add(Model(name = "نگهدارنده بست زین داخلی"))
////                data.add(Model(name = "نگهدارنده بست زین خارجی"))
////                data.add(Model(name = "نگهدارنده میله زین"))
////                data.add(Model(name = "کشویی میله زین"))
////                data.add(Model(name = "بدنه قفل زین"))
////                data.add(Model(name = "دستگیره قفل زین"))
////                data.add(Model(name = "پیچ بدنه قفل زین"))
////                data.add(Model(name = "مهره بدنه قفل زین"))
////                data.add(Model(name = "اسپیسر دستگیره قفل زین"))
////                data.add(Model(name = "پیچ آلن"))
////                data.add(Model(name = "پین دستگیره قفل زین"))
////                data.add(Model(name = "بست سفت کننده زین "))
////                showDialogOne(data, 7)
////            } else {
////                dataBinder.theSaddle.isChecked = false
////                dataBinder.recycleviewcrdTheSaddle.visibility = View.GONE
////            }
////        }
////
////    }
//
//
//    private fun showDialogOne(dataS: ArrayList<Model> = ArrayList<Model>(), int: Int) {
//        if (!isNetworkConnected()) {
//            AlertDialog.Builder(this).setTitle("اتصال اینترنت قطع است")
//                .setMessage("اتصال اینترنت خود را بررسی کنید")
//                .setNegativeButton("متوجه شدم") { _, _ ->
//                    finish()
//                }
//                .setPositiveButton("بررسی اتصال") { _, _ ->
//                    if (!isNetworkConnected()) {
//                        AlertDialog.Builder(this).setTitle("اتصال اینترنت قطع است")
//                            .setMessage("اتصال اینترنت خود را بررسی کنید")
//                            .setNegativeButton("متوجه شدم") { _, _ ->
//                                finish()
//                            }
//                            .setIcon(android.R.drawable.ic_dialog_alert)
//                            .show()
//                    } else {
//                        try {
//                            DynamicToast.makeSuccess(this, "تبریک متصل هستید").show()
//                            if (int == 1) {
//                                val recyclerview = findViewById<RecyclerView>(R.id.listB)
//                                recyclerview.visibility = View.VISIBLE
//                                idSetRecycleview(recyclerview, dataS,int)
//                            }
//                            if (int == 2) {
//                                val recyclerview =
//                                    findViewById<RecyclerView>(R.id.recycleviewCommand)
//                                recyclerview.visibility = View.VISIBLE
//                                idSetRecycleview(recyclerview, dataS,int)
//                            }
//                            if (int == 3) {
//                                val recyclerview =
//                                    findViewById<RecyclerView>(R.id.recycleviewBackwheel)
//                                recyclerview.visibility = View.VISIBLE
//                                idSetRecycleview(recyclerview, dataS,int)
//                            }
//                            if (int == 4) {
//                                val recyclerview =
//                                    findViewById<RecyclerView>(R.id.recycleviewFrontWheel)
//                                recyclerview.visibility = View.VISIBLE
//                                idSetRecycleview(recyclerview, dataS,int)
//                            }
//                            if (int == 5) {
//                                val recyclerview = findViewById<RecyclerView>(R.id.recycleviewlock)
//                                recyclerview.visibility = View.VISIBLE
//                                idSetRecycleview(recyclerview, dataS,int)
//                            }
//                            if (int == 6) {
//                                val recyclerview =
//                                    findViewById<RecyclerView>(R.id.recycleviewStirrup)
//                                recyclerview.visibility = View.VISIBLE
//                                idSetRecycleview(recyclerview, dataS,int)
//                            }
//                            if (int == 7) {
//                                val recyclerview =
//                                    findViewById<RecyclerView>(R.id.recycleview_the_saddle)
//                                recyclerview.visibility = View.VISIBLE
//                                idSetRecycleview(recyclerview, dataS,int)
//                            }
//                        } catch (exception: Exception) {
//                            DynamicToast.makeSuccess(this, "ارتباط شما قطع میباشد").show()
//                        }
//                    }
//                }
//                .setIcon(android.R.drawable.ic_dialog_alert)
//                .show()
//        } else {
//                if (int == 1) {
//                    val recyclerview = findViewById<RecyclerView>(R.id.listB)
//                    recyclerview.visibility = View.VISIBLE
//                    idSetRecycleview(recyclerview, dataS,int)
//                }
//                if (int == 2) {
//                    val recyclerview =
//                        findViewById<RecyclerView>(R.id.recycleviewCommand)
//                    recyclerview.visibility = View.VISIBLE
//                    idSetRecycleview(recyclerview, dataS,int)
//                }
//                if (int == 3) {
//                    val recyclerview =
//                        findViewById<RecyclerView>(R.id.recycleviewBackwheel)
//                    recyclerview.visibility = View.VISIBLE
//                    idSetRecycleview(recyclerview, dataS,int)
//                }
//                if (int == 4) {
//                    val recyclerview =
//                        findViewById<RecyclerView>(R.id.recycleviewFrontWheel)
//                    recyclerview.visibility = View.VISIBLE
//                    idSetRecycleview(recyclerview, dataS,int)
//                }
//                if (int == 5) {
//                    val recyclerview = findViewById<RecyclerView>(R.id.recycleviewlock)
//                    recyclerview.visibility = View.VISIBLE
//                    idSetRecycleview(recyclerview, dataS,int)
//                }
//                if (int == 6) {
//                    val recyclerview =
//                        findViewById<RecyclerView>(R.id.recycleviewStirrup)
//                    recyclerview.visibility = View.VISIBLE
//                    idSetRecycleview(recyclerview, dataS,int)
//                }
//                if (int == 7) {
//                    val recyclerview =
//                        findViewById<RecyclerView>(R.id.recycleview_the_saddle)
//                    recyclerview.visibility = View.VISIBLE
//                    idSetRecycleview(recyclerview, dataS,int)
//                }
//        }
//    }
//
//    private fun show(texts: String) {
//        val dialog = BottomSheetDialog(this)
//        dialog.setContentView(R.layout.dialogshowqustion)
//        val succee = dialog.findViewById<MotionButton>(R.id.succeeQ)
//        val cancel = dialog.findViewById<MotionButton>(R.id.cancelQ)
//        val text = dialog.findViewById<TextView>(R.id.textQ)
//        text?.text = texts
//        succee?.setOnClickListener {
//            val intent = Intent(this, ChassisNumberActivity::class.java)
//            startActivity(intent)
//            dialog.dismiss()
//            finish()
//        }
//        cancel?.setOnClickListener {
//            dialog.dismiss()
//        }
//        dialog.setCancelable(false)
//        dialog.show()
//    }
//
//    private fun idSetRecycleview(
//        recyclerview: RecyclerView,
//        data: ArrayList<Model>,
//        int: Int
//    ) {
//
//        recyclerview.layoutManager = LinearLayoutManager(this)
////        for (i in 1..20) {
////           data.add(NoteModel(R.drawable.ic_baseline_folder_24, "Item " + i))
////        }
//        adapter = Adapter(data,int,s)
//
//        recyclerview.adapter = adapter
//    }
//
//    private fun showSendData(texts: String, int: Int) {
//        val dialog = BottomSheetDialog(this)
//        dialog.setContentView(R.layout.dialogshowqustion)
//        val succee = dialog.findViewById<MotionButton>(R.id.succeeQ)
//        val cancel = dialog.findViewById<MotionButton>(R.id.cancelQ)
//        val text = dialog.findViewById<TextView>(R.id.textQ)
//        text?.text = texts
//        succee?.setOnClickListener {
//            if (int == 1){
//                dataBinder.radioBody.setBackgroundResource(R.color.Green)
//                dataBinder.succesB.isChecked = true
//                dataBinder.succesB.isClickable = false
//                dataBinder.recycleviewBody.visibility = View.GONE
//                dataBinder.succesB.outlineAmbientShadowColor = R.color.Green
//                try {
////                    seleckInterface = object : Event {
////                        override fun sendData(anInt: Int, name: String, id: Int) {
////                            viewModel.createBody(Model(name = sharedPref.findNameDataBody(),
////                                anInt = sharedPref.findAnIntDataBody(),
////                                users = Bikes(id = s)))
////                    }
////                    (seleckInterface as Event).sendData()
//                    DynamicToast.makeSuccess(this, "با موفقیت ارسال شد").show()
//                    dialog.dismiss()
//                } catch (exception: Exception) {
//                    DynamicToast.makeError(this, "متاسفانه مشکلی پیش آمده").show()
//                    dialog.dismiss()
//                }
//            }
//            if (int == 2){
//                dataBinder.radioCommand.setBackgroundResource(R.color.Green)
//                dataBinder.succesC.isChecked = true
//                dataBinder.succesC.isClickable = false
//                dataBinder.recycleviewCommand.visibility = View.GONE
//                dataBinder.succesC.outlineAmbientShadowColor = R.color.Green
//                try {
////                     seleckInterface = object : Event {
////                        override fun sendData(anInt: Int, name: String, id: Int) {
//                            viewModel.createCommand(Model(name = sharedPref.findNameDataBody(),
//                                anInt = sharedPref.findAnIntDataBody(),
//                                users = Bikes(id = s)))
////                    }
////                    (seleckInterface as Event).sendData()
//                    DynamicToast.makeSuccess(this, "با موفقیت ارسال شد").show()
//                    dialog.dismiss()
//                } catch (exception: Exception) {
//                    DynamicToast.makeError(this, "متاسفانه مشکلی پیش آمده").show()
//                    dialog.dismiss()
//                }
//            }
//            if (int == 3){
//                dataBinder.radioBackWheel.setBackgroundResource(R.color.Green)
//                dataBinder.succesBW.isChecked = true
//                dataBinder.succesBW.isClickable = false
//                dataBinder.recycleviewBackwheel.visibility = View.GONE
//                dataBinder.succesBW.outlineAmbientShadowColor = R.color.Green
//                try {
////                    seleckInterface = object : Event {
////                        override fun sendData(anInt: Int, name: String, id: Int) {
//                            viewModel.createBackWheel(Model(name = sharedPref.findNameDataBody(),
//                                anInt = sharedPref.findAnIntDataBody(),
//                                users = Bikes(id = s)))
////                    }
////                    (seleckInterface as Event).sendData()
//                    DynamicToast.makeSuccess(this, "با موفقیت ارسال شد").show()
//                    dialog.dismiss()
//                } catch (exception: Exception) {
//                    DynamicToast.makeError(this, "متاسفانه مشکلی پیش آمده").show()
//                    dialog.dismiss()
//                }
//            }
//            if (int == 4){
//                dataBinder.radioFrontWheel.setBackgroundResource(R.color.Green)
//                dataBinder.succesFW.isChecked = true
//                dataBinder.succesFW.isClickable = false
//                dataBinder.recycleviewFrontWheel.visibility = View.GONE
//                dataBinder.succesFW.outlineAmbientShadowColor = R.color.Green
//                try {
////                     seleckInterface = object : Event {
////                        override fun sendData(anInt: Int, name: String, id: Int) {
//                            viewModel.createFrontWheel(Model(name = sharedPref.findNameDataBody(),
//                                anInt = sharedPref.findAnIntDataBody(),
//                                users = Bikes(id = s)))
////                    }
////                    (seleckInterface as Event).sendData()
//                    DynamicToast.makeSuccess(this, "با موفقیت ارسال شد").show()
//                    dialog.dismiss()
//                } catch (exception: Exception) {
//                    DynamicToast.makeError(this, "متاسفانه مشکلی پیش آمده").show()
//                    dialog.dismiss()
//                }
//            }
//            if (int == 5){
//                dataBinder.radioLock.setBackgroundResource(R.color.Green)
//                dataBinder.succesL.isChecked = true
//                dataBinder.succesL.isClickable = false
//                dataBinder.recycleviewlock.visibility = View.GONE
//                dataBinder.succesL.outlineAmbientShadowColor = R.color.Green
//                try {
////                     seleckInterface = object : Event {
////                        override fun sendData(anInt: Int, name: String, id: Int) {
//                            viewModel.createLock(Model(name = sharedPref.findNameDataBody(),
//                                anInt = sharedPref.findAnIntDataBody(),
//                                users = Bikes(id = s)))
////                    }
////                    (seleckInterface as Event).sendData()
//                    DynamicToast.makeSuccess(this, "با موفقیت ارسال شد").show()
//                    dialog.dismiss()
//                } catch (exception: Exception) {
//                    DynamicToast.makeError(this, "متاسفانه مشکلی پیش آمده").show()
//                    dialog.dismiss()
//                }
//            }
//            if (int == 6){
//                dataBinder.radioStirrup.setBackgroundResource(R.color.Green)
//                dataBinder.succesS.isChecked = true
//                dataBinder.succesS.isClickable = false
//                dataBinder.recycleviewStirrup.visibility = View.GONE
//                dataBinder.succesS.outlineAmbientShadowColor = R.color.Green
//                try {
////                     seleckInterface = object : Event {
////                        override fun sendData(anInt: Int, name: String, id: Int) {
//                            viewModel.createStirrup(Model(name = sharedPref.findNameDataBody(),
//                                anInt = sharedPref.findAnIntDataBody(),
//                                users = Bikes(id = s)))
////                    }
////                    (seleckInterface as Event).sendData()
//                    DynamicToast.makeSuccess(this, "با موفقیت ارسال شد").show()
//                    dialog.dismiss()
//                } catch (exception: Exception) {
//                    DynamicToast.makeError(this, "متاسفانه مشکلی پیش آمده").show()
//                    dialog.dismiss()
//                }
//            }
//            if (int == 7){
//                dataBinder.radioTheSaddle.setBackgroundResource(R.color.Green)
//                dataBinder.succesTS.isChecked = true
//                dataBinder.succesTS.isClickable = false
//                dataBinder.recycleviewTheSaddle.visibility = View.GONE
//                dataBinder.succesTS.outlineAmbientShadowColor = R.color.Green
//                try {
////                     seleckInterface = object : Event {
////                        override fun sendData(anInt: Int, name: String, id: Int) {
//                            viewModel.createTheSaddle(Model(name = sharedPref.findNameDataBody(),
//                                anInt = sharedPref.findAnIntDataBody(),
//                                users = Bikes(id = s)))
////                    }
////                    (seleckInterface as Event).sendData()
//                    DynamicToast.makeSuccess(this, "با موفقیت ارسال شد").show()
//                    dialog.dismiss()
//                } catch (exception: Exception) {
//                    DynamicToast.makeError(this, "متاسفانه مشکلی پیش آمده").show()
//                    dialog.dismiss()
//                }
//            }
//        }
//        cancel?.setOnClickListener {
//            if (int == 1){
//                dataBinder.succesB.isChecked = false
//                dataBinder.succesB.isClickable = true
//                dialog.dismiss()
//            }
//            if (int == 2){
//                dataBinder.succesC.isChecked = false
//                dataBinder.succesC.isClickable = true
//                dialog.dismiss()
//            }
//            if (int == 3){
//                dataBinder.succesBW.isChecked = false
//                dataBinder.succesBW.isClickable = true
//                dialog.dismiss()
//            }
//            if (int == 4){
//                dataBinder.succesFW.isChecked = false
//                dataBinder.succesFW.isClickable = true
//                dialog.dismiss()
//            }
//            if (int == 5){
//                dataBinder.succesL.isChecked = false
//                dataBinder.succesL.isClickable = true
//                dialog.dismiss()
//            }
//            if (int == 6){
//                dataBinder.succesS.isChecked = false
//                dataBinder.succesS.isClickable = true
//                dialog.dismiss()
//            }
//            if (int == 7){
//                dataBinder.succesTS.isChecked = false
//                dataBinder.succesTS.isClickable = true
//                dialog.dismiss()
//            }
//        }
//        dialog.setCancelable(false)
//        dialog.show()
//    }
//
//    override fun onBackPressed() {
//        finish()
//    }
//
//    private fun isNetworkConnected(): Boolean {
//        val connectivityManager =
//            getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
//        val activeNetwork = connectivityManager.activeNetwork
//        val networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)
//        return networkCapabilities != null &&
//                networkCapabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
//    }
//
//}
//
