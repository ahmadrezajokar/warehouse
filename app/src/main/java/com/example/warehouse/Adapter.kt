package com.example.warehouse

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.warehouse.databinding.RecycleviewLayoutBinding


class Adapter( val list: List<Body>) : RecyclerView.Adapter<viewHolder>() {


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


class viewHolder(val binding: RecycleviewLayoutBinding, val fet:FetchData) : RecyclerView.ViewHolder(binding.root){


    fun bind(body: Body) {
        val sharedPref:SharedPref
        with(binding) {
            text.text = body.name
            ct.setOnClickListener {
                fet.get(Body(name = binding.text.text.toString(), aboolean = true))
            }
            cf.setOnClickListener {
               // get(Body(name = body.name, aboolean = false))
            }

        }

        }

    interface FetchData {
        fun get(body: Body) = body
    }

}


