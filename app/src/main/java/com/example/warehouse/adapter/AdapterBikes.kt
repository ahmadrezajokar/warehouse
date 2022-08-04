package com.example.warehouse.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.warehouse.Event
import com.example.warehouse.databinding.RecycleviewBinding
import com.example.warehouse.databinding.RecycleviewuserBinding
import com.example.warehouse.model.Model
import com.example.warehouse.model.User

class AdapterBikes(
    val list: ArrayList<User>? = null
) : RecyclerView.Adapter<AdapterBikes.viewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): viewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = RecycleviewuserBinding.inflate(inflater)
        return viewHolder(binding)
    }

    override fun onBindViewHolder(holder: AdapterBikes.viewHolder, position: Int) {
        holder.bind(list!![position])
    }

    override fun getItemCount(): Int = list!!.size


    inner class viewHolder(val binding: RecycleviewuserBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(model: User) {
            binding.text.text = model.bikes.id.toString()
            binding.textNumberBikes.text = model.bikes.numberBikes.toString()
            binding.textChassisNumber.text = model.bikes.chassisNumber.toString()
            }
    }
}

