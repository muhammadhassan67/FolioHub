package com.foliohub.app.ui.home

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.foliohub.app.adapter.CategoryAdapter
import com.foliohub.app.adapter.FeaturedBookAdapter
import com.foliohub.app.adapter.TrendingBookAdapter
import com.foliohub.app.data.model.Book
import com.foliohub.app.data.repository.BookRepository
import com.foliohub.app.databinding.FragmentHomeBinding
import com.foliohub.app.ui.detail.BookDetailActivity
import com.foliohub.app.ui.explore.ExploreFragment
import com.foliohub.app.ui.main.MainActivity
import com.foliohub.app.utils.DownloadUtils
import java.util.Calendar

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setGreeting()
        setupFeaturedBooks()
        setupCategories()
        setupTrendingBooks()
        setupClickListeners()
    }

    private fun setGreeting() {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        binding.tvGreeting.text = when {
            hour < 12 -> "Good Morning 👋"
            hour < 17 -> "Good Afternoon 👋"
            else -> "Good Evening 👋"
        }
    }

    private fun setupFeaturedBooks() {
        val books = BookRepository.getFeaturedBooks(requireContext())
        val adapter = FeaturedBookAdapter(books) { book ->
            openBookDetail(book)
        }
        binding.rvFeatured.apply {
            layoutManager = LinearLayoutManager(
                context, LinearLayoutManager.HORIZONTAL, false
            )
            this.adapter = adapter
        }
    }

    private fun setupCategories() {
        val categories = BookRepository.getCategories(requireContext())
        val adapter = CategoryAdapter(categories) { category ->
            // Navigate to Explore with category filter
            val exploreFragment = ExploreFragment.newInstance(category.name)
            (activity as MainActivity).loadFragmentFromHome(exploreFragment)
        }
        binding.rvCategories.apply {
            layoutManager = LinearLayoutManager(
                context, LinearLayoutManager.HORIZONTAL, false
            )
            this.adapter = adapter
        }
    }

    private fun setupTrendingBooks() {
        val books = BookRepository.getTrendingBooks(requireContext())
        val adapter = TrendingBookAdapter(
            books,
            onBookClick = { book -> openBookDetail(book) },
            onDownloadClick = { book ->
                DownloadUtils.downloadBook(requireContext(), book)
            }
        )
        binding.rvTrending.apply {
            layoutManager = LinearLayoutManager(context)
            this.adapter = adapter
        }
    }

    private fun setupClickListeners() {
        binding.cardSearch.setOnClickListener {
            (activity as MainActivity).loadFragmentFromHome(ExploreFragment())
        }
        binding.tvSeeAllFeatured.setOnClickListener {
            (activity as MainActivity).loadFragmentFromHome(ExploreFragment())
        }
        binding.tvSeeAllTrending.setOnClickListener {
            (activity as MainActivity).loadFragmentFromHome(ExploreFragment())
        }
    }

    private fun openBookDetail(book: Book) {
        val intent = Intent(requireContext(), BookDetailActivity::class.java)
        intent.putExtra("book_id", book.id)
        startActivity(intent)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}