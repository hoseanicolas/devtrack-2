package com.sample.devtrack2.ui.search

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.SearchView
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.sample.devtrack2.databinding.FragmentSearchBinding
import com.sample.devtrack2.ui.adapter.UserAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SearchFragment : Fragment() {

    private var _binding: FragmentSearchBinding? = null
    private val binding get() = _binding!!

    private val viewModel: SearchViewModel by viewModels()
    private lateinit var userAdapter: UserAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSearchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupSearchView()
        observeUiState()
    }

    private fun setupRecyclerView() {
        userAdapter = UserAdapter { user ->
            val action = SearchFragmentDirections.actionSearchToDetail(user.login)
            findNavController().navigate(action)
        }

        binding.rvSearchResults.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = userAdapter
            setHasFixedSize(true)
        }
    }

    private fun setupSearchView() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                query?.let { viewModel.setSearchQuery(it) }
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                viewModel.setSearchQuery(newText ?: "")
                return true
            }
        })
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    when (state) {
                        is SearchUiState.Initial -> showInitial()
                        is SearchUiState.Loading -> showLoading()
                        is SearchUiState.Success -> showContent(state.users)
                        is SearchUiState.Empty -> showEmpty()
                        is SearchUiState.Error -> showError(state.message)
                    }
                }
            }
        }
    }

    private fun showInitial() {
        with(binding) {
            progressBar.isVisible = false
            rvSearchResults.isVisible = false
            layoutEmpty.isVisible = false
            layoutError.isVisible = false
            layoutInitial.isVisible = true
        }
    }

    private fun showLoading() {
        with(binding) {
            progressBar.isVisible = true
            rvSearchResults.isVisible = false
            layoutEmpty.isVisible = false
            layoutError.isVisible = false
            layoutInitial.isVisible = false
        }
    }

    private fun showContent(users: List<com.sample.devtrack2.core.domain.model.User>) {
        with(binding) {
            progressBar.isVisible = false
            rvSearchResults.isVisible = true
            layoutEmpty.isVisible = false
            layoutError.isVisible = false
            layoutInitial.isVisible = false
        }
        userAdapter.submitList(users)
    }

    private fun showEmpty() {
        with(binding) {
            progressBar.isVisible = false
            rvSearchResults.isVisible = false
            layoutEmpty.isVisible = true
            layoutError.isVisible = false
            layoutInitial.isVisible = false
        }
    }

    private fun showError(message: String) {
        with(binding) {
            progressBar.isVisible = false
            rvSearchResults.isVisible = false
            layoutEmpty.isVisible = false
            layoutError.isVisible = true
            layoutInitial.isVisible = false
            layoutError.text = message
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
