package com.example.warehouse

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.warehouse.databinding.RecycleviewLayoutBinding


 class Adapter(val context: Context,val list: List<Model>) : RecyclerView.Adapter<Adapter.ViewHolder>() {


    inner class ViewHolder(var binding: RecycleviewLayoutBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(model: Model){
            with(binding){
                binding.text.text = model.name

                if(model.anInt == 0){
                    binding.btn.check(binding.have.id)
                }

                if(model.anInt == 1){
                    binding.btn.check(binding.notHave.id)
                }

                if(model.anInt == 2){
                    binding.btn.check(binding.broken.id)
                }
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
         fun passResultCallback(model: List<Model>? = null) = model
     }
 }
