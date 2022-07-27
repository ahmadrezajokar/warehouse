package com.example.warehouse.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.warehouse.Event
import com.example.warehouse.EventD
import com.example.warehouse.databinding.RecycleviewBinding
import com.example.warehouse.model.Model

class Adapter(
    val list: ArrayList<Model>? = null,
    val itemClickListener: Event,
    val int: Int? = null,
    var eventd: Boolean = false
) :
    RecyclerView.Adapter<Adapter.viewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): viewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = RecycleviewBinding.inflate(inflater)
        return viewHolder(binding,eventd)
    }

    override fun onBindViewHolder(holder: Adapter.viewHolder, position: Int) {
        holder.bind(list!![position])
    }

    override fun getItemCount(): Int = list!!.size

    fun onRefresh(t:Boolean){
        eventd = t
        notifyDataSetChanged()
    }

    inner class viewHolder(val binding: RecycleviewBinding,eventd: Boolean) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(model: Model) {
            binding.text.text = model.name
            if (eventd){
                if (binding.have.isChecked) {
                    binding.btn.check(binding.have.id)
                    itemClickListener.sendData(name = binding.text.text.toString().trim(),
                        anInt = 0,
                        id = int!!)
                }
                if (binding.notHave.isChecked) {
                    binding.btn.check(binding.notHave.id)
                    itemClickListener.sendData(name = binding.text.text.toString().trim(),
                        anInt = 1,
                        id = int!!)
                }
                if (binding.broken.isChecked) {
                    binding.btn.check(binding.broken.id)
                    itemClickListener.sendData(name = binding.text.text.toString().trim(),
                        anInt = 2,
                        id = int!!)
                }
            }

        }
    }
}

