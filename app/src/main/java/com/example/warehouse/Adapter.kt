package com.example.warehouse

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.RadioGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.warehouse.databinding.RecycleviewLayoutBinding


class Adapter( val list: List<Products>) : RecyclerView.Adapter<viewHolder>() {


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): viewHolder {
        val binding: RecycleviewLayoutBinding = DataBindingUtil.inflate(
            LayoutInflater.from(parent.context),
            R.layout.recycleview_layout,
            parent,
            false
        )
        return viewHolder(binding)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: viewHolder, position: Int) {
        holder.bind(list[position])
    }
}


class viewHolder(val binding: RecycleviewLayoutBinding) : RecyclerView.ViewHolder(binding.root),
    DataPro {

    fun bind(products: Products) {
        with(binding) {
            text.text = products.name
            ct.setOnClickListener {
                getData(name = text.text.toString().trim(), aboolean = true)
            }
            cf.setOnClickListener {
                getData(name = text.text.toString().trim(), aboolean = false)
            }
        }

        }




}
interface DataPro{
    fun getData(name:String = "",aboolean:Boolean = false):Products{
        return Products(name = name, aboolean = aboolean)
    }
}