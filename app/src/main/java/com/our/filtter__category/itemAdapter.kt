package com.our.filtter__category

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.our.filtter__category.databinding.ItemListBinding

class itemAdapter(private val filter : List<item>): RecyclerView.Adapter<itemAdapter.itemViewHolder>() {

    private var allFilter = filter

    inner class itemViewHolder(val binding : ItemListBinding): RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): itemViewHolder {
        val binding = ItemListBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return itemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: itemViewHolder, position: Int) {
        val item = allFilter[position]
        holder.binding.name.text = item.name
        holder.binding.category.text = item.category
    }

    override fun getItemCount() = allFilter.size

    fun filterByCategory(category: String){
        allFilter = if (category == "All") filter
        else filter.filter { it.category == category }
        notifyDataSetChanged()
    }
}