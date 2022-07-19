package com.example.warehouse

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.warehouse.databinding.RecycleviewLayoutBinding


 class Adapter(val list: List<Body>, val fet:Int?,val callbackInterface:CallbackInterface) : RecyclerView.Adapter<Adapter.ViewHolder>() {


    inner class ViewHolder(var binding: RecycleviewLayoutBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(body: Body){
            with(binding){
                binding.text.text = body.name
                callbackInterface.passResultCallback(binding.text.text.toString().trim(),true,Bikes(
                    id = fet))
            }
        }

    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding: RecycleviewLayoutBinding = DataBindingUtil.inflate(
            LayoutInflater.from(parent.context),
            R.layout.recycleview_layout,
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(list.get(position))
    }

    override fun getItemCount(): Int = list.size



     interface CallbackInterface {
         fun passResultCallback(body: Body,bo: String,b: Boolean,bikes: Bikes)
     }
 }
