package com.example.warehouse.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.warehouse.Event
import com.example.warehouse.databinding.RecycleviewBinding
import com.example.warehouse.model.Model

class Adapter(
    val list: ArrayList<Model>? = null,
    val int: Int? = null,
    var event: Event?
) : RecyclerView.Adapter<Adapter.viewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): viewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = RecycleviewBinding.inflate(inflater)
        return viewHolder(binding)
    }

    override fun onBindViewHolder(holder: Adapter.viewHolder, position: Int) {
        holder.bind(list!![position],position)
    }

    override fun getItemCount(): Int = list!!.size


    inner class viewHolder(val binding: RecycleviewBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(model: Model,posi:Int) {
            binding.text.text = model.name
                if (binding.have.isChecked) {
                    binding.btn.check(binding.have.id)
                    val data = ArrayList<Model>()
                    data.add(Model(name = binding.text.text.toString(), anInt = 0))
                    event?.sendData(data,posi)
                }
            if (binding.notHave.isChecked) {
                binding.btn.check(binding.notHave.id)
                val data = ArrayList<Model>()
                data.add(Model(name = binding.text.text.toString(), anInt = 0))
                event?.sendData(data,posi)
            }
            if (binding.broken.isChecked) {
                binding.btn.check(binding.broken.id)
                val data = ArrayList<Model>()
                data.add(Model(name = binding.text.text.toString(), anInt = 0))
                event?.sendData(data,posi)
            }
            }
    }
}

