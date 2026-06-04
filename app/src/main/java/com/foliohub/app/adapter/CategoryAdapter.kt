package com.foliohub.app.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.foliohub.app.data.model.Category
import com.foliohub.app.databinding.ItemCategoryBinding

class CategoryAdapter(
    private val categories: List<Category>,
    private val onCategoryClick: (Category) -> Unit
) : RecyclerView.Adapter<CategoryAdapter.ViewHolder>() {

    private var selectedPosition = 0

    inner class ViewHolder(val binding: ItemCategoryBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemCategoryBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val category = categories[position]
        with(holder.binding) {
            tvIcon.text = category.icon
            tvName.text = category.name
            tvCount.text = "${category.bookCount} books"

            // Selected state
            if (position == selectedPosition) {
                root.setCardBackgroundColor(category.color)
                tvName.alpha = 1f
            } else {
                root.setCardBackgroundColor(
                    root.context.getColor(com.foliohub.app.R.color.bg_card)
                )
                tvName.alpha = 0.7f
            }

            root.setOnClickListener {
                val prev = selectedPosition
                selectedPosition = position
                notifyItemChanged(prev)
                notifyItemChanged(position)
                onCategoryClick(category)
            }
        }
    }

    override fun getItemCount() = categories.size
}