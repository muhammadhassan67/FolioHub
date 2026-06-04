package com.foliohub.app.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.foliohub.app.R
import com.foliohub.app.data.model.Book
import com.foliohub.app.databinding.ItemFeaturedBookBinding

class FeaturedBookAdapter(
    private val books: List<Book>,
    private val onBookClick: (Book) -> Unit
) : RecyclerView.Adapter<FeaturedBookAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemFeaturedBookBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemFeaturedBookBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val book = books[position]
        with(holder.binding) {
            tvTitle.text = book.title
            tvAuthor.text = book.author
            tvRating.text = book.rating.toString()
            tvCategory.text = book.category
            tvCategory.setBackgroundColor(book.categoryColor)

            Glide.with(root.context)
                .load(book.coverUrl)
                .placeholder(R.drawable.ic_foliohub_logo)
                .transition(DrawableTransitionOptions.withCrossFade())
                .centerCrop()
                .into(ivBookCover)

            root.setOnClickListener { onBookClick(book) }
        }
    }

    override fun getItemCount() = books.size
}