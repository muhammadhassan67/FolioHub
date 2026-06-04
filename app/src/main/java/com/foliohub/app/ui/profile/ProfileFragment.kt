package com.foliohub.app.ui.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.foliohub.app.data.repository.BookRepository
import com.foliohub.app.databinding.FragmentProfileBinding
import com.foliohub.app.utils.DownloadUtils

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val allBooks = BookRepository.getAllBooks(requireContext())
        val downloadedCount = allBooks.count {
            DownloadUtils.isBookDownloaded(requireContext(), it)
        }
        binding.tvTotalBooks.text = allBooks.size.toString()
        binding.tvDownloaded.text = downloadedCount.toString()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}