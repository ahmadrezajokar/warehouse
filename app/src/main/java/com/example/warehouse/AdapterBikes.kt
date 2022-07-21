package com.example.warehouse

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.warehouse.databinding.RecycelviewbikesBinding


class AdapterBikes(val context: Context,val list: List<Bikes>) : RecyclerView.Adapter<AdapterBikes.ViewHolder>() {


    inner class ViewHolder(var binding: RecycelviewbikesBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(bikes: Bikes){
            with(binding){
//                callbackInterface.passResultCallback(binding.text.text.toString().trim(),true,Bikes(
//                    id = fet))
                binding.textNumberBikes.text = bikes.numberBikes.toString().trim()
                binding.textDataTime.text = bikes.create
                binding.viewData.setOnClickListener {
                    val intent:Intent =Intent(context,EditActivity::class.java)
                    intent.putExtra("position",bikes.id)
                    context.startActivity(intent)
                }
                convertData(bikes.create.toString().trim())
            }
        }

        fun convertData(trim: String) {
            val yeas = trim.split("-").first().toString().trim()
//            val convert:ConvertTimeData = ConvertTimeData()
//            convert.gregorianToJalali(yeas.toInt())
        }
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding: RecycelviewbikesBinding = DataBindingUtil.inflate(
            LayoutInflater.from(parent.context),
            R.layout.recycelviewbikes,
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(list.get(position))
    }

    override fun getItemCount(): Int = list.size


 }
