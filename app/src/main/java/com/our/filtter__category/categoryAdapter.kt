package com.our.filtter__category

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.viewbinding.ViewBinding
import com.our.filtter__category.databinding.CategoryRowBinding

class categoryAdapter(private val categories : List<Category>, private val onClickCategory : (String) -> Unit)
    : RecyclerView.Adapter<categoryAdapter.categoryViewHolder>() {

        private var selectorPosition = 0

    inner class categoryViewHolder(val binding: CategoryRowBinding): RecyclerView.ViewHolder(binding.root){
        fun bind(category: Category,isSelector : Boolean){
            binding.categoryText.text = category.category

            binding.categoryText.setBackgroundResource(if (isSelector) R.drawable.select_background else R.drawable.unselect_background)

            binding.categoryText.setOnClickListener {
                val currentPosition = adapterPosition
                if (currentPosition != RecyclerView.NO_POSITION){
                    val previousPosition = selectorPosition
                    selectorPosition = currentPosition
                    notifyItemChanged(previousPosition)
                    notifyItemChanged(selectorPosition)
                    onClickCategory(categories[currentPosition].category)
                }
            }
        }
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): categoryViewHolder {
        val binding = CategoryRowBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return categoryViewHolder(binding)
    }
    override fun onBindViewHolder(holder: categoryViewHolder, position: Int) {
        val category = categories[position]
        holder.bind(category,position == selectorPosition)
    }

    override fun getItemCount() = categories.size


}