package com.foliohub.app.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.foliohub.app.R
import com.foliohub.app.data.model.Book
import com.foliohub.app.databinding.ItemTrendingBookBinding

class BookAdapter(
    private var books: List<Book>,
    private val onBookClick: (Book) -> Unit,
    private val onDownloadClick: (Book) -> Unit
) : RecyclerView.Adapter<BookAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemTrendingBookBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemTrendingBookBinding.inflate(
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
            tvPages.text = "${book.pages} pages"
            tvCategory.text = book.category
            tvCategory.setBackgroundColor(book.categoryColor)

            Glide.with(root.context)
                .load(book.coverUrl)
                .placeholder(R.drawable.ic_foliohub_logo)
                .transition(DrawableTransitionOptions.withCrossFade())
                .centerCrop()
                .into(ivBookCover)

            root.setOnClickListener { onBookClick(book) }
            ivDownload.setOnClickListener { onDownloadClick(book) }
        }
    }

    override fun getItemCount() = books.size

    fun updateBooks(newBooks: List<Book>) {
        books = newBooks
        notifyDataSetChanged()
    }
}