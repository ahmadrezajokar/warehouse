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
import com.example.warehouse.databinding.ActivityFailureRecordBinding
import com.example.warehouse.model.Bikes
import com.example.warehouse.model.Documents
import com.example.warehouse.model.Model
import com.example.warehouse.network.NetworkResult
import com.example.warehouse.utils.SharedPref
import com.example.warehouse.viewmodel.ViewModelServer
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.pranavpandey.android.dynamic.toasts.DynamicToast
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class RecordFailure() : AppCompatActivity() {

    private val data = ArrayList<Model>()
    private lateinit var sharedPref: SharedPref
    private var adapter: Adapter? = null
    private val viewModelServer by viewModels<ViewModelServer>()
    private lateinit var binding: ActivityFailureRecordBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, layout.activity_failure_record)
        sharedPref = SharedPref(this)
        onClickEvent()

    }

    override fun onStart() {
        super.onStart()
        binding.txtToolbarRecordFailure.text = sharedPref.findNumberBikes().toString()
        findNumberBikes()
    }

    private fun onClickEvent() {
        binding.txtBodyRecordFailure.setOnClickListener {
            data.clear()
            data.add(
                Model(
                    name = "پایه نگهدارنده قاب زنجیر",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "تنه",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "زنجیر",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "قاب زنجیر",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "قاب روی تنه راست",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "قاب روی تنه چپ",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "پیچ قاب تنه کوتاه",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "پیچ قاب تنه بلند",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "پیچ خودکار قاب تنه",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "پیچ  سبد",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "واشر تخت سبد",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "واشر فنری سبد",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "کنس دوشاخه جلو",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "مهره واشردار نصب دوشاخه",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "مهره نصب دوشاخه",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "واشر دوشاخه",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "ساچمه ریلی دوشاخه",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            showBottomSheetDialog(1)
        }
        binding.txtCommandRecordFailure.setOnClickListener {
            data.clear()
            data.add(
                Model(
                    name = "لاستیک دستگیره سمت چپ",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "زنگ هشدار",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "مکانیزم فرمان",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "بارکد فرمان",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "شیلد بارکد فرمان",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "پرچ بارکد فرمان",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "پین کتی",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "پیچ رگلاژ سیم ترمز",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "پیچ نصب کتی",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "نگهدارنده فرمان",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "پیچ نگهدارنده فرمان",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "اسپیسر فرمان",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            showBottomSheetDialog(2)
        }
        binding.txtBackWheelRecordFailure.setOnClickListener {
            data.clear()
            data.add(
                Model(
                    name = "پین نصب لنت ترمز عقب",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "فنر لنت ترمز عقب",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "پین اهرم ترمز عقب",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "مهره نگهدارنده اهرم ترمز عقب",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "رینگ چرخ عقب",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "کاسه ترمز چرخ عقب",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "میل توپی چرخ عقب ",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "مهره نفس گیر عقب",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "مهره پشت مهره نفس گیر چپ",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "مهره پشت مهره نفس گیر راست",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "خورشیدی عقب",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "سفت کننده زنجیر",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "سیم گیر عقب",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "پیچ رگلاژ زنجیر",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "مهره رگلاژ زنجیر",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "پیچ مهره و واشر ترمز عقب",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "پیچ و مهره اهرم بندی سیم ترمز عقب",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "فنر برگشت ترمز عقب",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "مهره چرخ عقب",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "روکش سیم ترمز عقب فله ",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "لاستیک عقب",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "جک",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "محافظ میل لنگ عقب",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "گلگیر عقب",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            showBottomSheetDialog(3)
        }
        binding.txtFrontWheelRecordFailure.setOnClickListener {
            data.clear()
            data.add(
                Model(
                    name = "درب رینگ جلو",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "لنت ترمز جلو",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "فنر  لنت ترمز جلو",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "اهرم بندی ترمز جلو",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "پیچ و مهره رگلاژ اهرم بندی ترمز جلو",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "هزار خاری ترمز جلو",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "میل توپی چرخ جلو",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "بلبرینگ چرخ جلو و عقب",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "مهره نفس گیر 1",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "مهره نفس گیر 2",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "مهره چرخ جلو",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "واشر خاردار",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "واشر تخت چرخ جلو",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "پیچ نصب گلگیر جلو",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "سیم گیرچاک دار ترمز جلو",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "لاستیک جلو",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "گلگیر جلو",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            showBottomSheetDialog(4)
        }
        binding.txtLockRecordFailure.setOnClickListener {
            data.clear()
            data.add(
                Model(
                    name = "درپوش آهنی قفل (کفی)",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "نگهدارنده زبانه قفل راست سه سوراخ",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "نگهدارنده زبانه قفل چپ دو سوراخ",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "بارکد قفل",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "شیشه قفل",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            showBottomSheetDialog(5)
        }
        binding.txtStirrupRecordFailure.setOnClickListener {
            data.clear()
            data.add(
                Model(
                    name = "مهره کاسه ساچمه دوچاک",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "واشر خاردار میل رکاب",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(Model(name = "ساچمه ریلی", numberBikes = Bikes(id = sharedPref.findidBikes())))
            data.add(
                Model(
                    name = "مهره اورینگ دار",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "کاسه ساچمه بزرگ",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "پنجه رکاب راست",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "پنجه رکاب چپ",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            showBottomSheetDialog(6)
        }
        binding.txtSaddleRecordFailure.setOnClickListener {
            data.clear()
            data.add(
                Model(
                    name = "نگهدارنده دستگیره زین",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "شاسی زین",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "مهره شاسی زین",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "مهره بست زین",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "پیچ بست زین",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "نگهدارنده بست زین داخلی",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "نگهدارنده بست زین خارجی",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "نگهدارنده میله زین",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "کشویی میله زین",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "بدنه قفل زین",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "دستگیره قفل زین",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "پیچ بدنه قفل زین",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "مهره بدنه قفل زین",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "اسپیسر دستگیره قفل زین",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "پیچ آلن",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "پین دستگیره قفل زین",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            data.add(
                Model(
                    name = "بست سفت کننده زین ",
                    numberBikes = Bikes(id = sharedPref.findidBikes())
                )
            )
            showBottomSheetDialog(7)
        }


        binding.btnCreateAccountRecordFailure.setOnClickListener {
            try {
                this.viewModelServer.createDocuments(
                    Documents(
                        text = binding.editDocumentRecordFailure.text.toString()
                            .trim(),
                        numberBikes = Bikes(id = sharedPref.findidBikes())
                    )
                )
                sharedPref.saveNumberSaveBikes(sharedPref.findNumberSaveBikes().plus(1))
                DynamicToast.makeSuccess(this, "با موفقیت ثبت شد").show()
                Log.e("ahmadreza", "onclick: " + sharedPref.findNumberBikes())
                sharedPref.saveNumberBikes("00")
                finish()
            } catch (exception: Exception) {
                DynamicToast.makeSuccess(this, "متسفانه مشکلی از سمت سرور پیش آمده").show()
            }
        }
    }

    private fun showBottomSheetDialog(idCheck: Int) {
        val dialog = BottomSheetDialog(this)
        dialog.setContentView(layout.bottom_sheet)
        val recyclerView = dialog.findViewById<RecyclerView>(id.recyclerView_bottom_sheet)
        recyclerView?.let { setRecyclerview(it, data) }
        val btnSaveBroken = dialog.findViewById<FloatingActionButton>(id.btn_save_bottom_sheet)
        val list: ArrayList<Model> = ArrayList()
        btnSaveBroken?.setOnClickListener {

            data.forEach { lis ->

                list.add(lis)

            }

            fetchSendDataServer(list, idCheck, dialog)

        }

        dialog.show()

    }


    private fun setRecyclerview(
        recyclerview: RecyclerView,
        data: ArrayList<Model>,
    ) {
        recyclerview.layoutManager = LinearLayoutManager(this)
        adapter = Adapter(data)
        recyclerview.adapter = adapter
    }


    fun fetchSendDataServer(data: List<Model>, idCheck: Int, dialog: BottomSheetDialog) {
        if (idCheck == 1) {
            data.forEach {
                this.viewModelServer.createBody(it)
            }
            DynamicToast.makeSuccess(this, "با موفقبت ثبت شد").show()
            dialog.dismiss()
        }
        if (idCheck == 2) {
            data.forEach {
                this.viewModelServer.createCommand(it)
            }
            DynamicToast.makeSuccess(this, "با موفقبت ثبت شد").show()
            dialog.dismiss()
        }
        if (idCheck == 3) {
            data.forEach {
                this.viewModelServer.createBackWheel(it)
            }
            DynamicToast.makeSuccess(this, "با موفقبت ثبت شد").show()
            dialog.dismiss()
        }
        if (idCheck == 4) {
            data.forEach {
                this.viewModelServer.createFrontWheel(it)
            }
            DynamicToast.makeSuccess(this, "با موفقبت ثبت شد").show()
            dialog.dismiss()
        }
        if (idCheck == 5) {
            data.forEach {
                this.viewModelServer.createLock(it)
            }
            DynamicToast.makeSuccess(this, "با موفقبت ثبت شد").show()
            dialog.dismiss()
        }
        if (idCheck == 6) {
            data.forEach {
                this.viewModelServer.createStirrup(it)
            }
            DynamicToast.makeSuccess(this, "با موفقبت ثبت شد").show()
            dialog.dismiss()
        }
        if (idCheck == 7) {
            data.forEach {
                this.viewModelServer.createTheSaddle(it)
            }
            DynamicToast.makeSuccess(this, "با موفقبت ثبت شد").show()
            dialog.dismiss()
        }
    }

    override fun onBackPressed() {
        DynamicToast.makeWarning(this, "لطفا گزینه ثبت خرابی را بزنید").show()
    }

    private fun findNumberBikes() {
        intent.getStringExtra("numberBikes")?.toLong()
            ?.let { viewModelServer.fetchResponseNumberBikes(it) }
        this.viewModelServer.responseNumberBikes.observe(this) { response ->
            when (response) {
                is NetworkResult.Success -> {
                        response.data?.lastIndex?.let { response.data[it].id }.toString()
                }
                is NetworkResult.Error -> {
                    DynamicToast.makeError(
                        this,
                        "بارکد تکراری میباشد قبلا ثبت شده است"
                    ).show()
                    finish()

                }
                is NetworkResult.Loading -> {
                    DynamicToast.make(this, "صبر کنید...").show()
                }
            }
        }
    }

}
