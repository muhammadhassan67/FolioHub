package com.foliohub.app.ui.library

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.foliohub.app.adapter.BookAdapter
import com.foliohub.app.data.repository.BookRepository
import com.foliohub.app.databinding.FragmentLibraryBinding
import com.foliohub.app.ui.detail.BookDetailActivity
import com.foliohub.app.utils.DownloadUtils

class LibraryFragment : Fragment() {

    private var _binding: FragmentLibraryBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLibraryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        loadDownloadedBooks()
    }

    private fun loadDownloadedBooks() {
        val allBooks = BookRepository.getAllBooks(requireContext())
        val downloadedBooks = allBooks.filter {
            DownloadUtils.isBookDownloaded(requireContext(), it)
        }

        if (downloadedBooks.isEmpty()) {
            binding.rvDownloaded.visibility = View.GONE
            binding.llEmpty.visibility = View.VISIBLE
        } else {
            binding.rvDownloaded.visibility = View.VISIBLE
            binding.llEmpty.visibility = View.GONE

            val adapter = BookAdapter(
                downloadedBooks,
                onBookClick = { book ->
                    DownloadUtils.openDownloadedBook(requireContext(), book)
                },
                onDownloadClick = { book ->
                    DownloadUtils.openDownloadedBook(requireContext(), book)
                }
            )
            binding.rvDownloaded.apply {
                layoutManager = LinearLayoutManager(context)
                this.adapter = adapter
            }
        }
    }

    override fun onResume() {
        super.onResume()
        loadDownloadedBooks()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}