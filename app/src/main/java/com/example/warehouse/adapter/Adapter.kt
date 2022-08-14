package com.example.warehouse.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.warehouse.databinding.RecycleviewBinding
import com.example.warehouse.model.Bikes
import com.example.warehouse.model.Model
import com.pranavpandey.android.dynamic.toasts.DynamicToast

class Adapter(
    val list: ArrayList<Model>? = null
) : RecyclerView.Adapter<Adapter.viewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): viewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = RecycleviewBinding.inflate(inflater)
        return viewHolder(binding)
    }

    override fun onBindViewHolder(holder: Adapter.viewHolder, position: Int) {
        holder.bind(list!![position], position)
    }

    override fun getItemCount(): Int = list!!.size

    inner class viewHolder(val binding: RecycleviewBinding) :
        RecyclerView.ViewHolder(binding.root) {
        private var pos = 0
        init {
            binding.text.setOnClickListener {
                list?.get(pos)?.anInt = 0
            }
            binding.have.setOnClickListener {
                list?.get(pos)?.anInt = if (binding.have.isChecked) 0 else -1
                list?.get(pos)?.click = binding.have.isChecked
            }
            binding.notHave.setOnClickListener {
                list?.get(pos)?.anInt = if (binding.notHave.isChecked) 1 else -1
                list?.get(pos)?.click = binding.notHave.isChecked
            }
            binding.broken.setOnClickListener {
                list?.get(pos)?.anInt = if (binding.broken.isChecked) 2 else -1
                list?.get(pos)?.click = binding.broken.isChecked
            }
        }

        fun bind(model: Model, position: Int) {
            binding.text.text = model.name
            this.pos = position
            binding.btn.check(if (model.anInt == 0) {
                binding.have.id
            } else if (model.anInt == 1) {
                binding.notHave.id
            } else {
                binding.broken.id
            })
            if (model.anInt == -1)
                binding.btn.clearCheck()

        }
    }
}

