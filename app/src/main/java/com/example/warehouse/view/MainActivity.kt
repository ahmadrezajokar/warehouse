package com.example.warehouse.view

import android.content.Context
import android.content.Intent
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.utils.widget.MotionButton
import androidx.databinding.DataBindingUtil
import com.example.warehouse.Application
import com.example.warehouse.R
import com.example.warehouse.adapter.SpinnerAdapter
import com.example.warehouse.databinding.ActivityMainBinding
import com.example.warehouse.model.Bikes
import com.example.warehouse.model.Model
import com.example.warehouse.model.ModelS
import com.example.warehouse.network.NetworkResult
import com.example.warehouse.utils.SharedPref
import com.example.warehouse.viewmodel.viewModel
import com.google.android.material.bottomsheet.BottomSheetDialog
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var sharedPref: SharedPref
    private val viewModel by viewModels<viewModel>()
    lateinit var dataBinder: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        dataBinder = DataBindingUtil.setContentView(this, R.layout.activity_main)
        sharedPref = SharedPref(application as Application)
        dataBinder.textToolbar.text = intent.getStringExtra("numberBikes")
        isCheck()
        onClick()
        fetchDataId()
    }

    private fun fetchDataId() {
        viewModel.fetchResponse()
        viewModel.response.observe(this) { response ->
            when (response) {
                is NetworkResult.Success -> {
                    response.data?.lastIndex?.let { sharedPref.saveDataBody("dsn", 0, (it + 1)) }
                }
                is NetworkResult.Error -> {
                    Toast.makeText(this, response.message, Toast.LENGTH_SHORT).show()
                }
                is NetworkResult.Loading -> {
                    Toast.makeText(this, "Please Wait", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun onClick() {
        dataBinder.scanner.setOnClickListener {
            show(texts = "آیا مطمئن هستید؟")
        }
    }

    private fun isCheck() {
        dataBinder.body.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                val data = ArrayList<ModelS>()
                data.add(ModelS("1", "پایه نگهدارنده قاب زنجیر"))
                data.add(ModelS("2", "تنه"))
                data.add(ModelS("3", "زنجیر"))
                data.add(ModelS("4", "قاب زنجیر"))
                data.add(ModelS("5", "قاب روی تنه راست"))
                data.add(ModelS("6", "قاب روی تنه چپ"))
                data.add(ModelS("7", "پیچ قاب تنه کوتاه"))
                data.add(ModelS("8", "پیچ قاب تنه بلند"))
                data.add(ModelS("9", "پیچ خودکار قاب تنه"))
                data.add(ModelS("10", "پیچ  سبد"))
                data.add(ModelS("11", "واشر تخت سبد"))
                data.add(ModelS("12", "واشر فنری سبد"))
                data.add(ModelS("13", "کنس دوشاخه جلو"))
                data.add(ModelS("14", "مهره واشردار نصب دوشاخه"))
                data.add(ModelS("15", "مهره نصب دوشاخه"))
                data.add(ModelS("16", "واشر دوشاخه"))
                data.add(ModelS("17", "ساچمه ریلی دوشاخه"))
                showDialogOne(data, 2)
            }
        }
        dataBinder.command.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                val data = ArrayList<ModelS>()
                data.add(ModelS("1", "لاستیک دستگیره سمت چپ"))
                data.add(ModelS("2", "زنگ هشدار"))
                data.add(ModelS("3", "مکانیزم فرمان"))
                data.add(ModelS("4", "بارکد فرمان"))
                data.add(ModelS("5", "شیلد بارکد فرمان"))
                data.add(ModelS("6", "پرچ بارکد فرمان"))
                data.add(ModelS("7", "پین کتی"))
                data.add(ModelS("8", "پیچ رگلاژ سیم ترمز"))
                data.add(ModelS("9", "پیچ نصب کتی"))
                data.add(ModelS("10", "نگهدارنده فرمان"))
                data.add(ModelS("11", "پیچ نگهدارنده فرمان"))
                data.add(ModelS("12", "اسپیسر فرمان"))
                showDialogOne(data, 1)
            }
        }
        dataBinder.backWheel.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                val data = ArrayList<ModelS>()
                data.add(ModelS("1", "پین نصب لنت ترمز عقب"))
                data.add(ModelS("2", "فنر لنت ترمز عقب"))
                data.add(ModelS("3", "پین اهرم ترمز عقب"))
                data.add(ModelS("4", "مهره نگهدارنده اهرم ترمز عقب"))
                data.add(ModelS("5", "رینگ چرخ عقب"))
                data.add(ModelS("6", "کاسه ترمز چرخ عقب"))
                data.add(ModelS("7", "میل توپی چرخ عقب "))
                data.add(ModelS("8", "مهره نفس گیر عقب"))
                data.add(ModelS("9", "مهره پشت مهره نفس گیر چپ"))
                data.add(ModelS("10", "مهره پشت مهره نفس گیر راست"))
                data.add(ModelS("11", "خورشیدی عقب"))
                data.add(ModelS("12", "سفت کننده زنجیر"))
                data.add(ModelS("13", "سیم گیر عقب"))
                data.add(ModelS("14", "پیچ رگلاژ زنجیر"))
                data.add(ModelS("15", "مهره رگلاژ زنجیر"))
                data.add(ModelS("16", "پیچ مهره و واشر ترمز عقب"))
                data.add(ModelS("17", "پیچ و مهره اهرم بندی سیم ترمز عقب"))
                data.add(ModelS("18", "فنر برگشت ترمز عقب"))
                data.add(ModelS("19", "مهره چرخ عقب"))
                data.add(ModelS("20", "روکش سیم ترمز عقب فله "))
                showDialogOne(data, 3)
            }
        }
        dataBinder.frontWheel.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                val data = ArrayList<ModelS>()
                data.add(ModelS("1", "درب رینگ جلو"))
                data.add(ModelS("2", "لنت ترمز جلو"))
                data.add(ModelS("3", "فنر  لنت ترمز جلو"))
                data.add(ModelS("4", "اهرم بندی ترمز جلو"))
                data.add(ModelS("5", "پیچ و مهره رگلاژ اهرم بندی ترمز جلو"))
                data.add(ModelS("6", "هزار خاری ترمز جلو"))
                data.add(ModelS("7", "میل توپی چرخ جلو"))
                data.add(ModelS("8", "بلبرینگ چرخ جلو و عقب"))
                data.add(ModelS("9", "مهره نفس گیر 1"))
                data.add(ModelS("10", "مهره نفس گیر 2"))
                data.add(ModelS("11", "مهره چرخ جلو"))
                data.add(ModelS("12", "واشر خاردار"))
                data.add(ModelS("13", "واشر تخت چرخ جلو"))
                data.add(ModelS("14", "پیچ نصب گلگیر جلو"))
                data.add(ModelS("15", "سیم گیرچاک دار ترمز جلو"))
                showDialogOne(data, 4)
            }
        }
        dataBinder.lock.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                val data = ArrayList<ModelS>()
                data.add(ModelS("1", "درپوش آهنی قفل (کفی)"))
                data.add(ModelS("2", "نگهدارنده زبانه قفل راست سه سوراخ"))
                data.add(ModelS("3", "نگهدارنده زبانه قفل چپ دو سوراخ"))
                showDialogOne(data, 5)
            }
        }
        dataBinder.stirrup.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                val data = ArrayList<ModelS>()
                data.add(ModelS("1", "مهره کاسه ساچمه دوچاک"))
                data.add(ModelS("2", "واشر خاردار میل رکاب"))
                data.add(ModelS("3", "ساچمه ریلی"))
                data.add(ModelS("4", "مهره اورینگ دار"))
                data.add(ModelS("5", "کاسه ساچمه بزرگ"))
                data.add(ModelS("6", "پنجه رکاب راست"))
                data.add(ModelS("7", "پنجه رکاب چپ"))
                showDialogOne(data, 6)
            }
        }
        dataBinder.theSaddle.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                val data = ArrayList<ModelS>()
                data.add(ModelS("1", "نگهدارنده دستگیره زین"))
                data.add(ModelS("2", "شاسی زین"))
                data.add(ModelS("3", "مهره شاسی زین"))
                data.add(ModelS("4", "مهره بست زین"))
                data.add(ModelS("5", "پیچ بست زین"))
                data.add(ModelS("6", "نگهدارنده بست زین داخلی"))
                data.add(ModelS("7", "نگهدارنده بست زین خارجی"))
                data.add(ModelS("8", "نگهدارنده میله زین"))
                data.add(ModelS("9", "کشویی میله زین"))
                data.add(ModelS("10", "بدنه قفل زین"))
                data.add(ModelS("11", "دستگیره قفل زین"))
                data.add(ModelS("12", "پیچ بدنه قفل زین"))
                data.add(ModelS("13", "مهره بدنه قفل زین"))
                data.add(ModelS("14", "اسپیسر دستگیره قفل زین"))
                data.add(ModelS("15", "پیچ آلن"))
                data.add(ModelS("16", "پین دستگیره قفل زین"))
                data.add(ModelS("17", "بست سفت کننده زین "))
                showDialogOne(data, 7)
            }
        }

    }

    private fun showDialogOne(dataS: ArrayList<ModelS> = ArrayList<ModelS>(), int: Int) {
        val dialog = BottomSheetDialog(this)
        dialog.setContentView(R.layout.dialog_sheet)
        val btnSave = dialog.findViewById<MotionButton>(R.id.btnsave)
        val btncancel = dialog.findViewById<MotionButton>(R.id.btncancel)
        val spinner = dialog.findViewById<Spinner>(R.id.spinner)
        val text = dialog.findViewById<TextView>(R.id.textdata)
        val btnD = dialog.findViewById<RadioGroup>(R.id.btnD)
        val have = dialog.findViewById<RadioButton>(R.id.haveD)
        val notHave = dialog.findViewById<RadioButton>(R.id.notHaveD)
        val broken = dialog.findViewById<RadioButton>(R.id.brokenD)
        btnSave?.setOnClickListener {
            if (!isNetworkConnected()) {
                AlertDialog.Builder(this).setTitle("اتصال اینترنت قطع است")
                    .setMessage("اتصال اینترنت خود را بررسی کنید")
                    .setPositiveButton("متوجه شدم") { _, _ ->
                        finish()
                    }
                    .setPositiveButton("بررسی اتصال") { _, _ ->
                        if (!isNetworkConnected()) {
                            AlertDialog.Builder(this).setTitle("اتصال اینترنت قطع است")
                                .setMessage("اتصال اینترنت خود را بررسی کنید")
                                .setPositiveButton("متوجه شدم") { _, _ ->
                                    finish()
                                }
                                .setIcon(android.R.drawable.ic_dialog_alert)
                                .show()
                        } else {
                            Toast.makeText(this, "تبریک متصل هستید", Toast.LENGTH_SHORT).show()
                            if (int == 1) {
                                if (have?.isChecked == true) {
                                    btnD?.check(have.id)
                                    viewModel.createCommand(Model(name = text?.text.toString()
                                        .trim(),
                                        anInt = 0,
                                        users = Bikes(id = sharedPref.findUDataBody())))
                                    sharedPref.saveDataBody(name = text?.text.toString().trim(),
                                        anInt = 0,
                                        users = sharedPref.findUDataBody())
                                    dialog.dismiss()
                                    Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT)
                                        .show()
                                    dataBinder.command.isChecked = false
                                }
                                if (notHave?.isChecked == true) {
                                    btnD?.check(notHave.id)
                                    viewModel.createCommand(Model(name = text?.text.toString()
                                        .trim(),
                                        anInt = 1,
                                        users = Bikes(id = sharedPref.findUDataBody())))
                                    sharedPref.saveDataBody(name = text?.text.toString().trim(),
                                        anInt = 1,
                                        users = sharedPref.findUDataBody())
                                    dialog.dismiss()
                                    Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT)
                                        .show()
                                    dataBinder.command.isChecked = false
                                }
                                if (broken?.isChecked == true) {
                                    btnD?.check(broken.id)
                                    viewModel.createCommand(Model(name = text?.text.toString()
                                        .trim(),
                                        anInt = 2,
                                        users = Bikes(id = sharedPref.findUDataBody())))
                                    sharedPref.saveDataBody(name = text?.text.toString().trim(),
                                        anInt = 2,
                                        users = sharedPref.findUDataBody())
                                    dialog.dismiss()
                                    Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT)
                                        .show()
                                    dataBinder.command.isChecked = false
                                }
                            }
                            if (int == 2) {
                                if (have?.isChecked == true) {
                                    btnD?.check(have.id)
                                    viewModel.createBody(Model(name = text?.text.toString().trim(),
                                        anInt = 0,
                                        users = Bikes(id = sharedPref.findUDataBody())))
                                    sharedPref.saveDataBody(name = text?.text.toString().trim(),
                                        anInt = 0,
                                        users = sharedPref.findUDataBody())
                                    dialog.dismiss()
                                    Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT)
                                        .show()
                                    dataBinder.body.isChecked = false
                                }
                                if (notHave?.isChecked == true) {
                                    btnD?.check(notHave.id)
                                    viewModel.createBody(Model(name = text?.text.toString().trim(),
                                        anInt = 1,
                                        users = Bikes(id = sharedPref.findUDataBody())))
                                    sharedPref.saveDataBody(name = text?.text.toString().trim(),
                                        anInt = 1,
                                        users = sharedPref.findUDataBody())
                                    dialog.dismiss()
                                    Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT)
                                        .show()
                                    dataBinder.body.isChecked = false
                                }
                                if (broken?.isChecked == true) {
                                    btnD?.check(broken.id)
                                    viewModel.createBody(Model(name = text?.text.toString().trim(),
                                        anInt = 2,
                                        users = Bikes(id = sharedPref.findUDataBody())))
                                    sharedPref.saveDataBody(name = text?.text.toString().trim(),
                                        anInt = 2,
                                        users = sharedPref.findUDataBody())
                                    dialog.dismiss()
                                    Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT)
                                        .show()
                                    dataBinder.body.isChecked = false
                                }

                            }
                            if (int == 3) {
                                if (have?.isChecked == true) {
                                    btnD?.check(have.id)
                                    viewModel.createBackWheel(Model(name = text?.text.toString()
                                        .trim(),
                                        anInt = 0,
                                        users = Bikes(id = sharedPref.findUDataBody())))
                                    sharedPref.saveDataBody(name = text?.text.toString().trim(),
                                        anInt = 0,
                                        users = sharedPref.findUDataBody())
                                    dialog.dismiss()
                                    Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT)
                                        .show()
                                    dataBinder.backWheel.isChecked = false
                                }
                                if (notHave?.isChecked == true) {
                                    btnD?.check(notHave.id)
                                    viewModel.createBackWheel(Model(name = text?.text.toString()
                                        .trim(),
                                        anInt = 1,
                                        users = Bikes(id = sharedPref.findUDataBody())))
                                    sharedPref.saveDataBody(name = text?.text.toString().trim(),
                                        anInt = 1,
                                        users = sharedPref.findUDataBody())
                                    dialog.dismiss()
                                    Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT)
                                        .show()
                                    dataBinder.backWheel.isChecked = false
                                }
                                if (broken?.isChecked == true) {
                                    btnD?.check(broken.id)
                                    viewModel.createBackWheel(Model(name = text?.text.toString()
                                        .trim(),
                                        anInt = 2,
                                        users = Bikes(id = sharedPref.findUDataBody())))
                                    sharedPref.saveDataBody(name = text?.text.toString().trim(),
                                        anInt = 2,
                                        users = sharedPref.findUDataBody())
                                    dialog.dismiss()
                                    Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT)
                                        .show()
                                    dataBinder.backWheel.isChecked = false
                                }
                            }
                            if (int == 4) {
                                if (have?.isChecked == true) {
                                    btnD?.check(have.id)
                                    viewModel.createFrontWheel(Model(name = text?.text.toString()
                                        .trim(),
                                        anInt = 0,
                                        users = Bikes(id = sharedPref.findUDataBody())))
                                    sharedPref.saveDataBody(name = text?.text.toString().trim(),
                                        anInt = 0,
                                        users = sharedPref.findUDataBody())
                                    dialog.dismiss()
                                    Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT)
                                        .show()
                                    dataBinder.backWheel.isChecked = false
                                }
                                if (notHave?.isChecked == true) {
                                    btnD?.check(notHave.id)
                                    viewModel.createFrontWheel(Model(name = text?.text.toString()
                                        .trim(),
                                        anInt = 1,
                                        users = Bikes(id = sharedPref.findUDataBody())))
                                    sharedPref.saveDataBody(name = text?.text.toString().trim(),
                                        anInt = 1,
                                        users = sharedPref.findUDataBody())
                                    dialog.dismiss()
                                    Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT)
                                        .show()
                                    dataBinder.backWheel.isChecked = false
                                }
                                if (broken?.isChecked == true) {
                                    btnD?.check(broken.id)
                                    viewModel.createFrontWheel(Model(name = text?.text.toString()
                                        .trim(),
                                        anInt = 2,
                                        users = Bikes(id = sharedPref.findUDataBody())))
                                    sharedPref.saveDataBody(name = text?.text.toString().trim(),
                                        anInt = 2,
                                        users = sharedPref.findUDataBody())
                                    dialog.dismiss()
                                    Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT)
                                        .show()
                                    dataBinder.backWheel.isChecked = false
                                }
                            }
                            if (int == 5) {
                                if (have?.isChecked == true) {
                                    btnD?.check(have.id)
                                    viewModel.createLock(Model(name = text?.text.toString().trim(),
                                        anInt = 0,
                                        users = Bikes(id = sharedPref.findUDataBody())))
                                    sharedPref.saveDataBody(name = text?.text.toString().trim(),
                                        anInt = 0,
                                        users = sharedPref.findUDataBody())
                                    dialog.dismiss()
                                    Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT)
                                        .show()
                                    dataBinder.backWheel.isChecked = false
                                }
                                if (notHave?.isChecked == true) {
                                    btnD?.check(notHave.id)
                                    viewModel.createLock(Model(name = text?.text.toString().trim(),
                                        anInt = 1,
                                        users = Bikes(id = sharedPref.findUDataBody())))
                                    sharedPref.saveDataBody(name = text?.text.toString().trim(),
                                        anInt = 1,
                                        users = sharedPref.findUDataBody())
                                    dialog.dismiss()
                                    Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT)
                                        .show()
                                    dataBinder.backWheel.isChecked = false
                                }
                                if (broken?.isChecked == true) {
                                    btnD?.check(broken.id)
                                    viewModel.createLock(Model(name = text?.text.toString().trim(),
                                        anInt = 2,
                                        users = Bikes(id = sharedPref.findUDataBody())))
                                    sharedPref.saveDataBody(name = text?.text.toString().trim(),
                                        anInt = 2,
                                        users = sharedPref.findUDataBody())
                                    dialog.dismiss()
                                    Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT)
                                        .show()
                                    dataBinder.backWheel.isChecked = false
                                }
                            }
                            if (int == 6) {
                                if (have?.isChecked == true) {
                                    btnD?.check(have.id)
                                    viewModel.createStirrup(Model(name = text?.text.toString()
                                        .trim(),
                                        anInt = 0,
                                        users = Bikes(id = sharedPref.findUDataBody())))
                                    sharedPref.saveDataBody(name = text?.text.toString().trim(),
                                        anInt = 0,
                                        users = sharedPref.findUDataBody())
                                    dialog.dismiss()
                                    Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT)
                                        .show()
                                    dataBinder.backWheel.isChecked = false
                                }
                                if (notHave?.isChecked == true) {
                                    btnD?.check(notHave.id)
                                    viewModel.createStirrup(Model(name = text?.text.toString()
                                        .trim(),
                                        anInt = 1,
                                        users = Bikes(id = sharedPref.findUDataBody())))
                                    sharedPref.saveDataBody(name = text?.text.toString().trim(),
                                        anInt = 1,
                                        users = sharedPref.findUDataBody())
                                    dialog.dismiss()
                                    Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT)
                                        .show()
                                    dataBinder.backWheel.isChecked = false
                                }
                                if (broken?.isChecked == true) {
                                    btnD?.check(broken.id)
                                    viewModel.createStirrup(Model(name = text?.text.toString()
                                        .trim(),
                                        anInt = 2,
                                        users = Bikes(id = sharedPref.findUDataBody())))
                                    sharedPref.saveDataBody(name = text?.text.toString().trim(),
                                        anInt = 2,
                                        users = sharedPref.findUDataBody())
                                    dialog.dismiss()
                                    Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT)
                                        .show()
                                    dataBinder.backWheel.isChecked = false
                                }
                            }
                            if (int == 7) {
                                if (have?.isChecked == true) {
                                    btnD?.check(have.id)
                                    viewModel.createTheSaddle(Model(name = text?.text.toString()
                                        .trim(),
                                        anInt = 0,
                                        users = Bikes(id = sharedPref.findUDataBody())))
                                    sharedPref.saveDataBody(name = text?.text.toString().trim(),
                                        anInt = 0,
                                        users = sharedPref.findUDataBody())
                                    dialog.dismiss()
                                    Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT)
                                        .show()
                                    dataBinder.backWheel.isChecked = false
                                }
                                if (notHave?.isChecked == true) {
                                    btnD?.check(notHave.id)
                                    viewModel.createTheSaddle(Model(name = text?.text.toString()
                                        .trim(),
                                        anInt = 1,
                                        users = Bikes(id = sharedPref.findUDataBody())))
                                    sharedPref.saveDataBody(name = text?.text.toString().trim(),
                                        anInt = 1,
                                        users = sharedPref.findUDataBody())
                                    dialog.dismiss()
                                    Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT)
                                        .show()
                                    dataBinder.backWheel.isChecked = false
                                }
                                if (broken?.isChecked == true) {
                                    btnD?.check(broken.id)
                                    viewModel.createTheSaddle(Model(name = text?.text.toString()
                                        .trim(),
                                        anInt = 2,
                                        users = Bikes(id = sharedPref.findUDataBody())))
                                    sharedPref.saveDataBody(name = text?.text.toString().trim(),
                                        anInt = 2,
                                        users = sharedPref.findUDataBody())
                                    dialog.dismiss()
                                    Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT)
                                        .show()
                                    dataBinder.backWheel.isChecked = false
                                }
                            }
                        }
                    }
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .show()
            } else {
                if (int == 1) {
                    if (have?.isChecked == true) {
                        btnD?.check(have.id)
                        viewModel.createCommand(Model(name = text?.text.toString().trim(),
                            anInt = 0,
                            users = Bikes(id = sharedPref.findUDataBody())))
                        sharedPref.saveDataBody(name = text?.text.toString().trim(),
                            anInt = 0,
                            users = sharedPref.findUDataBody())
                        dialog.dismiss()
                        Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT).show()
                        dataBinder.command.isChecked = false
                    }
                    if (notHave?.isChecked == true) {
                        btnD?.check(notHave.id)
                        viewModel.createCommand(Model(name = text?.text.toString().trim(),
                            anInt = 1,
                            users = Bikes(id = sharedPref.findUDataBody())))
                        sharedPref.saveDataBody(name = text?.text.toString().trim(),
                            anInt = 1,
                            users = sharedPref.findUDataBody())
                        dialog.dismiss()
                        Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT).show()
                        dataBinder.command.isChecked = false
                    }
                    if (broken?.isChecked == true) {
                        btnD?.check(broken.id)
                        viewModel.createCommand(Model(name = text?.text.toString().trim(),
                            anInt = 2,
                            users = Bikes(id = sharedPref.findUDataBody())))
                        sharedPref.saveDataBody(name = text?.text.toString().trim(),
                            anInt = 2,
                            users = sharedPref.findUDataBody())
                        dialog.dismiss()
                        Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT).show()
                        dataBinder.command.isChecked = false
                    }
                }
                if (int == 2) {
                    if (have?.isChecked == true) {
                        btnD?.check(have.id)
                        viewModel.createBody(Model(name = text?.text.toString().trim(),
                            anInt = 0,
                            users = Bikes(id = sharedPref.findUDataBody())))
                        sharedPref.saveDataBody(name = text?.text.toString().trim(),
                            anInt = 0,
                            users = sharedPref.findUDataBody())
                        dialog.dismiss()
                        Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT).show()
                        dataBinder.body.isChecked = false
                    }
                    if (notHave?.isChecked == true) {
                        btnD?.check(notHave.id)
                        viewModel.createBody(Model(name = text?.text.toString().trim(),
                            anInt = 1,
                            users = Bikes(id = sharedPref.findUDataBody())))
                        sharedPref.saveDataBody(name = text?.text.toString().trim(),
                            anInt = 1,
                            users = sharedPref.findUDataBody())
                        dialog.dismiss()
                        Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT).show()
                        dataBinder.body.isChecked = false
                    }
                    if (broken?.isChecked == true) {
                        btnD?.check(broken.id)
                        viewModel.createBody(Model(name = text?.text.toString().trim(),
                            anInt = 2,
                            users = Bikes(id = sharedPref.findUDataBody())))
                        sharedPref.saveDataBody(name = text?.text.toString().trim(),
                            anInt = 2,
                            users = sharedPref.findUDataBody())
                        dialog.dismiss()
                        Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT).show()
                        dataBinder.body.isChecked = false
                    }

                }
                if (int == 3) {
                    if (have?.isChecked == true) {
                        btnD?.check(have.id)
                        viewModel.createBackWheel(Model(name = text?.text.toString().trim(),
                            anInt = 0,
                            users = Bikes(id = sharedPref.findUDataBody())))
                        sharedPref.saveDataBody(name = text?.text.toString().trim(),
                            anInt = 0,
                            users = sharedPref.findUDataBody())
                        dialog.dismiss()
                        Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT).show()
                        dataBinder.backWheel.isChecked = false
                    }
                    if (notHave?.isChecked == true) {
                        btnD?.check(notHave.id)
                        viewModel.createBackWheel(Model(name = text?.text.toString().trim(),
                            anInt = 1,
                            users = Bikes(id = sharedPref.findUDataBody())))
                        sharedPref.saveDataBody(name = text?.text.toString().trim(),
                            anInt = 1,
                            users = sharedPref.findUDataBody())
                        dialog.dismiss()
                        Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT).show()
                        dataBinder.backWheel.isChecked = false
                    }
                    if (broken?.isChecked == true) {
                        btnD?.check(broken.id)
                        viewModel.createBackWheel(Model(name = text?.text.toString().trim(),
                            anInt = 2,
                            users = Bikes(id = sharedPref.findUDataBody())))
                        sharedPref.saveDataBody(name = text?.text.toString().trim(),
                            anInt = 2,
                            users = sharedPref.findUDataBody())
                        dialog.dismiss()
                        Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT).show()
                        dataBinder.backWheel.isChecked = false
                    }
                }
                if (int == 4) {
                    if (have?.isChecked == true) {
                        btnD?.check(have.id)
                        viewModel.createFrontWheel(Model(name = text?.text.toString().trim(),
                            anInt = 0,
                            users = Bikes(id = sharedPref.findUDataBody())))
                        sharedPref.saveDataBody(name = text?.text.toString().trim(),
                            anInt = 0,
                            users = sharedPref.findUDataBody())
                        dialog.dismiss()
                        Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT).show()
                        dataBinder.frontWheel.isChecked = false
                    }
                    if (notHave?.isChecked == true) {
                        btnD?.check(notHave.id)
                        viewModel.createFrontWheel(Model(name = text?.text.toString().trim(),
                            anInt = 1,
                            users = Bikes(id = sharedPref.findUDataBody())))
                        sharedPref.saveDataBody(name = text?.text.toString().trim(),
                            anInt = 1,
                            users = sharedPref.findUDataBody())
                        dialog.dismiss()
                        Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT).show()
                        dataBinder.frontWheel.isChecked = false
                    }
                    if (broken?.isChecked == true) {
                        btnD?.check(broken.id)
                        viewModel.createFrontWheel(Model(name = text?.text.toString().trim(),
                            anInt = 2,
                            users = Bikes(id = sharedPref.findUDataBody())))
                        sharedPref.saveDataBody(name = text?.text.toString().trim(),
                            anInt = 2,
                            users = sharedPref.findUDataBody())
                        dialog.dismiss()
                        Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT).show()
                        dataBinder.frontWheel.isChecked = false
                    }
                }
                if (int == 5) {
                    if (have?.isChecked == true) {
                        btnD?.check(have.id)
                        viewModel.createLock(Model(name = text?.text.toString().trim(),
                            anInt = 0,
                            users = Bikes(id = sharedPref.findUDataBody())))
                        sharedPref.saveDataBody(name = text?.text.toString().trim(),
                            anInt = 0,
                            users = sharedPref.findUDataBody())
                        dialog.dismiss()
                        Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT).show()
                        dataBinder.lock.isChecked = false
                    }
                    if (notHave?.isChecked == true) {
                        btnD?.check(notHave.id)
                        viewModel.createLock(Model(name = text?.text.toString().trim(),
                            anInt = 1,
                            users = Bikes(id = sharedPref.findUDataBody())))
                        sharedPref.saveDataBody(name = text?.text.toString().trim(),
                            anInt = 1,
                            users = sharedPref.findUDataBody())
                        dialog.dismiss()
                        Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT).show()
                        dataBinder.lock.isChecked = false
                    }
                    if (broken?.isChecked == true) {
                        btnD?.check(broken.id)
                        viewModel.createLock(Model(name = text?.text.toString().trim(),
                            anInt = 2,
                            users = Bikes(id = sharedPref.findUDataBody())))
                        sharedPref.saveDataBody(name = text?.text.toString().trim(),
                            anInt = 2,
                            users = sharedPref.findUDataBody())
                        dialog.dismiss()
                        Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT).show()
                        dataBinder.lock.isChecked = false
                    }
                }
                if (int == 6) {
                    if (have?.isChecked == true) {
                        btnD?.check(have.id)
                        viewModel.createStirrup(Model(name = text?.text.toString().trim(),
                            anInt = 0,
                            users = Bikes(id = sharedPref.findUDataBody())))
                        sharedPref.saveDataBody(name = text?.text.toString().trim(),
                            anInt = 0,
                            users = sharedPref.findUDataBody())
                        dialog.dismiss()
                        Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT).show()
                        dataBinder.stirrup.isChecked = false
                    }
                    if (notHave?.isChecked == true) {
                        btnD?.check(notHave.id)
                        viewModel.createStirrup(Model(name = text?.text.toString().trim(),
                            anInt = 1,
                            users = Bikes(id = sharedPref.findUDataBody())))
                        sharedPref.saveDataBody(name = text?.text.toString().trim(),
                            anInt = 1,
                            users = sharedPref.findUDataBody())
                        dialog.dismiss()
                        Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT).show()
                        dataBinder.stirrup.isChecked = false
                    }
                    if (broken?.isChecked == true) {
                        btnD?.check(broken.id)
                        viewModel.createStirrup(Model(name = text?.text.toString().trim(),
                            anInt = 2,
                            users = Bikes(id = sharedPref.findUDataBody())))
                        sharedPref.saveDataBody(name = text?.text.toString().trim(),
                            anInt = 2,
                            users = sharedPref.findUDataBody())
                        dialog.dismiss()
                        Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT).show()
                        dataBinder.stirrup.isChecked = false
                    }
                }
                if (int == 7) {
                    if (have?.isChecked == true) {
                        btnD?.check(have.id)
                        viewModel.createTheSaddle(Model(name = text?.text.toString().trim(),
                            anInt = 0,
                            users = Bikes(id = sharedPref.findUDataBody())))
                        sharedPref.saveDataBody(name = text?.text.toString().trim(),
                            anInt = 0,
                            users = sharedPref.findUDataBody())
                        dialog.dismiss()
                        Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT).show()
                        dataBinder.theSaddle.isChecked = false
                    }
                    if (notHave?.isChecked == true) {
                        btnD?.check(notHave.id)
                        viewModel.createTheSaddle(Model(name = text?.text.toString().trim(),
                            anInt = 1,
                            users = Bikes(id = sharedPref.findUDataBody())))
                        sharedPref.saveDataBody(name = text?.text.toString().trim(),
                            anInt = 1,
                            users = sharedPref.findUDataBody())
                        dialog.dismiss()
                        Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT).show()
                        dataBinder.theSaddle.isChecked = false
                    }
                    if (broken?.isChecked == true) {
                        btnD?.check(broken.id)
                        viewModel.createTheSaddle(Model(name = text?.text.toString().trim(),
                            anInt = 2,
                            users = Bikes(id = sharedPref.findUDataBody())))
                        sharedPref.saveDataBody(name = text?.text.toString().trim(),
                            anInt = 2,
                            users = sharedPref.findUDataBody())
                        dialog.dismiss()
                        Toast.makeText(this, "با موفقیت ثبت شد", Toast.LENGTH_SHORT).show()
                        dataBinder.theSaddle.isChecked = false
                    }
                }
            }
        }
        btncancel?.setOnClickListener {
            if (int == 2) {
                dialog.dismiss()
                dataBinder.body.isChecked = false
            }
            if (int == 1) {
                dialog.dismiss()
                dataBinder.command.isChecked = false
            }
            if (int == 3) {
                dialog.dismiss()
                dataBinder.backWheel.isChecked = false
            }
            if (int == 4) {
                dialog.dismiss()
                dataBinder.frontWheel.isChecked = false
            }
            if (int == 5) {
                dialog.dismiss()
                dataBinder.lock.isChecked = false
            }
            if (int == 6) {
                dialog.dismiss()
                dataBinder.stirrup.isChecked = false
            }
            if (int == 7) {
                dialog.dismiss()
                dataBinder.theSaddle.isChecked = false
            }
        }
        if (text != null) {
            sPinner(spinner!!, text = text, dataS)
        }
        dialog.setCancelable(false)
        dialog.show()
    }

    private fun sPinner(
        spinner: Spinner,
        text: TextView,
        data: ArrayList<ModelS> = ArrayList<ModelS>(),
    ) {
        val spinnerAdapter = SpinnerAdapter(this, data)
        spinner.adapter = spinnerAdapter
        spinner.onItemSelectedListener = object :
            AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>,
                view: View, position: Int, id: Long,
            ) {
                text.text = data.get(position).text
            }

            override fun onNothingSelected(parent: AdapterView<*>) {

            }
        }
    }

    private fun show(texts: String) {
        val dialog = BottomSheetDialog(this)
        dialog.setContentView(R.layout.dialogshowqustion)
        val succee = dialog.findViewById<MotionButton>(R.id.succeeQ)
        val text = dialog.findViewById<TextView>(R.id.textQ)
        text?.text = texts
        succee?.setOnClickListener {
            val intent = Intent(this, ScanActivity::class.java)
            startActivity(intent)
            dialog.dismiss()
            finish()
        }

        dialog.show()
    }

    override fun onBackPressed() {
        finish()
    }

    private fun isNetworkConnected(): Boolean {
        val connectivityManager =
            getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val activeNetwork = connectivityManager.activeNetwork
        val networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)
        return networkCapabilities != null &&
                networkCapabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }
}