package com.example.warehouse.view

import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.Drawable
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.utils.widget.MotionButton
import androidx.databinding.DataBindingUtil
import com.example.warehouse.Application
import com.example.warehouse.R
import com.example.warehouse.SpinnerAdapter
import com.example.warehouse.databinding.ActivityMainBinding
import com.example.warehouse.model.Bikes
import com.example.warehouse.model.Model
import com.example.warehouse.network.NetworkResult
import com.example.warehouse.utils.SharedPref
import com.example.warehouse.viewmodel.viewModel
import com.google.android.material.bottomsheet.BottomSheetDialog
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MainActivity : AppCompatActivity() {


    private lateinit var sharedPref: SharedPref
    private var adapter: Adapter? = null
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
                    //     Log.e("ahmadreza", "fetchData: " + response.message.toString() )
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
            show("آیا مطمئن هستید؟")
        }
    }

    private fun isCheck() {

        dataBinder.command.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                val data = ArrayList<String>()
                data.add("لاستیک دستگیره سمت چپ")
                data.add("زنگ هشدار")
                data.add("مکانیزم فرمان")
                data.add("بارکد فرمان")
                data.add("شیلد بارکد فرمان")
                data.add("پرچ بارکد فرمان")
                data.add("پین کتی")
                data.add("پیچ رگلاژ سیم ترمز")
                data.add("پیچ نصب کتی")
                data.add("نگهدارنده فرمان")
                data.add("پیچ نگهدارنده فرمان")
                data.add("اسپیسر فرمان")
                showDialogOne(data, 1)
            }
        }

        dataBinder.body.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                val data = ArrayList<String>()
                data.add("پایه نگهدارنده قاب زنجیر")
                data.add("تنه")
                data.add("زنجیر")
                data.add("قاب زنجیر")
                data.add("قاب روی تنه راست")
                data.add("قاب روی تنه چپ")
                data.add("پیچ قاب تنه کوتاه")
                data.add("پیچ قاب تنه بلند")
                data.add("پیچ خودکار قاب تنه")
                showDialogOne(data, 2)
            }
        }

        dataBinder.backWheel.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                val data = ArrayList<String>()
                data.add("پین نصب لنت ترمز عقب")
                data.add("فنر لنت ترمز عقب")
                data.add("پین اهرم ترمز عقب")
                data.add("مهره نگهدارنده اهرم ترمز عقب")
                data.add("رینگ چرخ عقب")
                data.add("کاسه ترمز چرخ عقب")
                data.add("میل توپی چرخ عقب ")
                data.add("مهره نفس گیر عقب")
                data.add("مهره پشت مهره نفس گیر چپ")
                data.add("مهره پشت مهره نفس گیر راست")
                data.add("خورشیدی عقب")
                data.add("سفت کننده زنجیر")
                data.add("سیم گیر عقب")
                data.add("پیچ رگلاژ زنجیر")
                data.add("مهره رگلاژ زنجیر")
                data.add("پیچ مهره و واشر ترمز عقب")
                data.add("پیچ و مهره اهرم بندی سیم ترمز عقب")
                data.add("فنر برگشت ترمز عقب")
                data.add("مهره چرخ عقب")
                data.add("روکش سیم ترمز عقب فله ")
                showDialogOne(data, 3)
            }
        }

    }

    fun showDialogOne(dataS: ArrayList<String> = ArrayList<String>(), int: Int) {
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
                        Toast.makeText(this,"با موفقیت ثبت شد",Toast.LENGTH_SHORT).show()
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
                        Toast.makeText(this,"با موفقیت ثبت شد",Toast.LENGTH_SHORT).show()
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
                        Toast.makeText(this,"با موفقیت ثبت شد",Toast.LENGTH_SHORT).show()
                        dataBinder.body.isChecked = false
                    }

            }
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
                    Toast.makeText(this,"با موفقیت ثبت شد",Toast.LENGTH_SHORT).show()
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
                    Toast.makeText(this,"با موفقیت ثبت شد",Toast.LENGTH_SHORT).show()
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
                    Toast.makeText(this,"با موفقیت ثبت شد",Toast.LENGTH_SHORT).show()
                    dataBinder.command.isChecked = false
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
                    Toast.makeText(this,"با موفقیت ثبت شد",Toast.LENGTH_SHORT).show()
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
                    Toast.makeText(this,"با موفقیت ثبت شد",Toast.LENGTH_SHORT).show()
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
                    Toast.makeText(this,"با موفقیت ثبت شد",Toast.LENGTH_SHORT).show()
                    dataBinder.backWheel.isChecked = false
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
        }
        if (text != null) {
            sPinner(spinner!!, text = text, dataS)
        }
        dialog.setCancelable(false)
        dialog.show()
    }

    fun sPinner(spinner: Spinner, text: TextView, dataS: ArrayList<String> = ArrayList<String>()) {
        val data = ArrayList<String>()
        data.addAll(dataS)
        val adapter = ArrayAdapter(this,
            android.R.layout.simple_spinner_dropdown_item, data)
        spinner.adapter = adapter

        spinner.onItemSelectedListener = object :
            AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>,
                view: View, position: Int, id: Long,
            ) {
                text.text = data.get(position)
            }

            override fun onNothingSelected(parent: AdapterView<*>) {

            }
        }

    }

    fun show(t: String) {
        val dialog = BottomSheetDialog(this)
        dialog.setContentView(R.layout.dialogshowqustion)
        val succee = dialog.findViewById<MotionButton>(R.id.succeeQ)
        val text = dialog.findViewById<TextView>(R.id.textQ)
        text?.text = t
        succee?.setOnClickListener {
            val intent: Intent = Intent(this, ScanActivity::class.java)
            startActivity(intent)
            dialog.dismiss()
            finish()
        }

        dialog.show()
    }

    override fun onBackPressed() {
        finish()
    }

}