package com.example.warehouse.body//package com.example.warehouse.body
//
//import android.view.LayoutInflater
//import android.view.ViewGroup
//import androidx.core.view.isInvisible
//import androidx.core.view.isVisible
//import androidx.databinding.DataBindingUtil
//import androidx.recyclerview.widget.RecyclerView
//import com.example.warehouse.R
//import com.example.warehouse.SharedPref
//import com.example.warehouse.databinding.RecycleviewbodyBinding
//
//
//class AdapterBody(val itemViewModels: List<Body>, val sharedPref: SharedPref) : RecyclerView.Adapter<viewHolder>() {
//
//
//    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): viewHolder {
//        val binding: RecycleviewbodyBinding = DataBindingUtil.inflate(
//            LayoutInflater.from(parent.context),
//            R.layout.recycleviewbody,
//            parent,
//            false)
//        return viewHolder(binding,sharedPref)
//    }
//
//    override fun getItemCount(): Int = itemViewModels.size
//
//    override fun onBindViewHolder(holder: viewHolder, position: Int) {
//        holder.bind(itemViewModels[position])
//    }
//}
//
//class viewHolder(val binding: RecycleviewbodyBinding,val Pref: SharedPref) : RecyclerView.ViewHolder(binding.root) {
//
//    fun bind(body: Body) {
//        with(binding){
//
//        }
//    }
//
//    fun check() {
//      binding.checkboxTrue.setOnClickListener {
//          if (it.isVisible) {
//              Pref.setData(true)
//          }
//          if (it.isInvisible) {
//              Pref.setData(false)
//          }
//
//      }
//    }
//}