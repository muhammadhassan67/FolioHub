package com.foliohub.app.ui.explore

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.foliohub.app.R
import com.foliohub.app.adapter.BookAdapter
import com.foliohub.app.data.model.Book
import com.foliohub.app.data.repository.BookRepository
import com.foliohub.app.databinding.FragmentExploreBinding
import com.foliohub.app.ui.detail.BookDetailActivity
import com.foliohub.app.utils.DownloadUtils

class ExploreFragment : Fragment() {

    private var _binding: FragmentExploreBinding? = null
    private val binding get() = _binding!!
    private lateinit var bookAdapter: BookAdapter
    private var selectedCategory = "All"
    private var allBooks = listOf<Book>()

    companion object {
        fun newInstance(category: String): ExploreFragment {
            return ExploreFragment().apply {
                arguments = Bundle().apply {
                    putString("category", category)
                }
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentExploreBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        allBooks = BookRepository.getAllBooks(requireContext())
        selectedCategory = arguments?.getString("category") ?: "All"

        setupRecyclerView()
        setupCategoryChips()
        setupSearch()
        filterBooks()
    }

    private fun setupRecyclerView() {
        bookAdapter = BookAdapter(
            allBooks,
            onBookClick = { book ->
                val intent = Intent(requireContext(), BookDetailActivity::class.java)
                intent.putExtra("book_id", book.id)
                startActivity(intent)
            },
            onDownloadClick = { book ->
                DownloadUtils.downloadBook(requireContext(), book)
            }
        )
        binding.rvBooks.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = bookAdapter
        }
    }

    private fun setupCategoryChips() {
        val categories = listOf("All", "Python", "C++", "Kotlin", "SQL", "Android", "Java", "DSA", "Web")

        categories.forEach { category ->
            val chip = layoutInflater.inflate(
                R.layout.item_chip, binding.llCategoryChips, false
            ) as TextView
            chip.text = category
            updateChipStyle(chip, category == selectedCategory)
            chip.setOnClickListener {
                selectedCategory = category
                updateAllChips()
                filterBooks()
            }
            binding.llCategoryChips.addView(chip)
        }
    }

    private fun updateAllChips() {
        for (i in 0 until binding.llCategoryChips.childCount) {
            val chip = binding.llCategoryChips.getChildAt(i) as TextView
            updateChipStyle(chip, chip.text == selectedCategory)
        }
    }

    private fun updateChipStyle(chip: TextView, isSelected: Boolean) {
        if (isSelected) {
            chip.setBackgroundResource(R.drawable.bg_chip_selected)
            chip.setTextColor(ContextCompat.getColor(requireContext(), R.color.bg_primary))
        } else {
            chip.setBackgroundResource(R.drawable.bg_chip_unselected)
            chip.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_secondary))
        }
    }

    private fun setupSearch() {
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filterBooks()
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun filterBooks() {
        val query = binding.etSearch.text.toString()
        var filtered = if (selectedCategory == "All") allBooks
        else BookRepository.getBooksByCategory(requireContext(), selectedCategory)

        if (query.isNotEmpty()) {
            filtered = BookRepository.searchBooks(requireContext(), query)
                .filter { if (selectedCategory == "All") true else it.category == selectedCategory }
        }

        bookAdapter.updateBooks(filtered)
        binding.tvResultCount.text = "${filtered.size} books found"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}