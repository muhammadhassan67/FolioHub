package com.foliohub.app.ui.detail

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.foliohub.app.R
import com.foliohub.app.data.repository.BookRepository
import com.foliohub.app.databinding.ActivityBookDetailBinding
import com.foliohub.app.utils.DownloadUtils

class BookDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBookDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBookDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val bookId = intent.getIntExtra("book_id", -1)
        val book = BookRepository.getAllBooks(this).find { it.id == bookId }

        book?.let {
            // Toolbar
            setSupportActionBar(binding.toolbar)
            supportActionBar?.setDisplayHomeAsUpEnabled(true)
            supportActionBar?.setDisplayShowTitleEnabled(false)
            binding.toolbar.navigationIcon?.setTint(
                ContextCompat.getColor(this, R.color.text_primary)
            )
            binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

            // Cover Images
            Glide.with(this)
                .load(it.coverUrl)
                .transition(DrawableTransitionOptions.withCrossFade())
                .into(binding.ivBookCover)

            Glide.with(this)
                .load(it.coverUrl)
                .transition(DrawableTransitionOptions.withCrossFade())
                .into(binding.ivCoverBg)

            // Book Info
            binding.tvTitle.text = it.title
            binding.tvAuthor.text = it.author
            binding.tvRating.text = it.rating.toString()
            binding.tvYear.text = it.year.toString()
            binding.tvCategory.text = it.category
            binding.tvCategory.setBackgroundColor(it.categoryColor)
            binding.tvPages.text = it.pages.toString()
            binding.tvLanguage.text = it.language
            binding.tvFileSize.text = it.fileSize
            binding.tvDescription.text = it.description

            // Tags
            it.tags.forEach { tag ->
                val tagView = TextView(this).apply {
                    text = tag
                    textSize = 11f
                    setTextColor(ContextCompat.getColor(context, R.color.text_secondary))
                    setBackgroundResource(R.drawable.bg_tag)
                    setPadding(20, 8, 20, 8)
                    val params = com.google.android.flexbox.FlexboxLayout.LayoutParams(
                        com.google.android.flexbox.FlexboxLayout.LayoutParams.WRAP_CONTENT,
                        com.google.android.flexbox.FlexboxLayout.LayoutParams.WRAP_CONTENT
                    )
                    params.setMargins(0, 0, 12, 12)
                    layoutParams = params
                }
                binding.flexTags.addView(tagView)
            }

            // Download Button
            updateDownloadButton(it.id)

            binding.btnDownload.setOnClickListener { _ ->
                if (DownloadUtils.isBookDownloaded(this, it)) {
                    DownloadUtils.openDownloadedBook(this, it)
                } else {
                    DownloadUtils.downloadBook(this, it)
                    android.os.Handler(android.os.Looper.getMainLooper())
                        .postDelayed({ updateDownloadButton(it.id) }, 2000)
                }
            }
        }
    }

    private fun updateDownloadButton(bookId: Int) {
        val book = BookRepository.getAllBooks(this).find { it.id == bookId } ?: return
        if (DownloadUtils.isBookDownloaded(this, book)) {
            binding.btnDownload.text = "📖  Read Now"
            binding.btnDownload.backgroundTintList =
                ContextCompat.getColorStateList(this, R.color.accent_blue)
        } else {
            binding.btnDownload.text = "⬇️  Download PDF"
            binding.btnDownload.backgroundTintList =
                ContextCompat.getColorStateList(this, R.color.accent_teal)
        }
    }
}