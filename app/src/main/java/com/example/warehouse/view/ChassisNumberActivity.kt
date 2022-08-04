package com.example.warehouse.view

import android.content.Context
import android.content.Intent
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.utils.widget.MotionButton
import com.example.warehouse.R
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.button.MaterialButton
import com.pranavpandey.android.dynamic.toasts.DynamicToast
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ChassisNumberActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (!isNetworkConnected()) {
            AlertDialog.Builder(this).setTitle("اتصال اینترنت قطع است")
                .setMessage("اتصال اینترنت خود را بررسی کنید")
                .setNegativeButton("متوجه شدم") { _, _ ->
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
                        chassisDialog("لطفا 4 شماره آخر شماره شاسی را وارد کنید")
                    }
                }
                .setIcon(android.R.drawable.ic_dialog_alert)
                .show()
        } else {
            chassisDialog("لطفا 4 شماره آخر شماره شاسی را وارد کنید")
        }

    }

    private fun chassisDialog(texts: String) {
        val dialog = BottomSheetDialog(this)
        dialog.setContentView(R.layout.dialogshowqustionchassisnumber)
        val succee = dialog.findViewById<MaterialButton>(R.id.succeChassis)
        val cancelChassis = dialog.findViewById<MaterialButton>(R.id.cancelChassis)
        val text = dialog.findViewById<TextView>(R.id.text_chassis_number)
        val textn = dialog.findViewById<TextView>(R.id.textn)
        val edittext = dialog.findViewById<EditText>(R.id.edittext)
        val int = intent.getStringExtra("chassisNumberB")
        if (edittext != null){
            edittext.setText(int)
        }
        cancelChassis?.text = "خروج"
        text?.text = texts
        textn?.text = "223911712B0"
        succee?.setOnClickListener {
            if (edittext?.text.toString().trim().isNullOrEmpty()) {
                DynamicToast.makeWarning(this, "لطفا شماره شاسی را وارد کنید").show()
            } else {
                if (!isNetworkConnected()) {
                    AlertDialog.Builder(this).setTitle("اتصال اینترنت قطع است")
                        .setMessage("اتصال اینترنت خود را بررسی کنید")
                        .setNegativeButton("متوجه شدم") { _, _ ->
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
                                DynamicToast.makeSuccess(this, "تبریک متصل هستید", Toast.LENGTH_SHORT)
                                DynamicToast.makeSuccess(this, "با موفقیت کد شاسی ثبت شد").show()
                                val textf = "223911712B0${edittext?.text.toString().trim()}"
                                val intent = Intent(this, ScanActivity::class.java)
                                intent.putExtra("chassisNumber", textf.trim())
                                intent.putExtra("backChassisNumber", edittext?.text.toString().trim())
                                startActivity(intent)
                                dialog.dismiss()
                                finish()
                            }
                        }
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .show()
                } else {
                    DynamicToast.makeSuccess(this, "با موفقیت کد شاسی ثبت شد").show()
                    val textf = "223911712B0${edittext?.text.toString().trim()}"
                    val intent = Intent(this, ScanActivity::class.java)
                    intent.putExtra("chassisNumber", textf.trim())
                    intent.putExtra("backChassisNumber", edittext?.text.toString().trim())
                    startActivity(intent)
                    dialog.dismiss()
                    finish()
                }
            }
        }
        cancelChassis?.setOnClickListener {
            DynamicToast.make(this, "ممنونم از همراهیتون").show()
            finish()
        }
        dialog.setCancelable(false)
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