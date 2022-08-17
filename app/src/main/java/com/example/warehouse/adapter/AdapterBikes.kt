package com.example.warehouse.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.warehouse.databinding.RecycleviewbikesBinding
import com.example.warehouse.model.Bikes

class AdapterBikes(
    val list: ArrayList<Bikes>? = null
) : RecyclerView.Adapter<AdapterBikes.viewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): viewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = RecycleviewbikesBinding.inflate(inflater)
        return viewHolder(binding)
    }

    override fun onBindViewHolder(holder: AdapterBikes.viewHolder, position: Int) {
        holder.bind(list!![position])
    }

    override fun getItemCount(): Int = list!!.size


    inner class viewHolder(val binding: RecycleviewbikesBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(bikes: Bikes) {
            binding.textNumberBikes.text = bikes.numberBikes.toString()
            binding.textChassisNumber.text = bikes.chassisNumber.toString()
            }
    }
}

