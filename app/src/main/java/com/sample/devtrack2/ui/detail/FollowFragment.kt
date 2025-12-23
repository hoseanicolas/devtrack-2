package com.sample.devtrack2.ui.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.sample.devtrack2.R
import com.sample.devtrack2.core.domain.model.User
import com.sample.devtrack2.core.utils.Resource
import com.sample.devtrack2.databinding.FragmentFollowBinding
import com.sample.devtrack2.ui.adapter.UserAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class FollowFragment : Fragment() {

    private var _binding: FragmentFollowBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DetailViewModel by viewModels({ requireParentFragment() })
    private lateinit var userAdapter: UserAdapter

    private var username: String = ""
    private var position: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            username = it.getString(ARG_USERNAME, "")
            position = it.getInt(ARG_POSITION, 0)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFollowBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        loadData()
    }

    private fun setupRecyclerView() {
        userAdapter = UserAdapter { user ->
            navigateToUserDetail(user.login)
        }

        binding.rvFollow.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = userAdapter
            setHasFixedSize(true)
        }
    }

    /**
     * Navigate to user detail safely - works from both main and favorite module graphs
     */
    private fun navigateToUserDetail(username: String) {
        val args = bundleOf("username" to username)
        try {
            // Try using action from current graph (works for both nav_main and nav_favorite)
            findNavController().navigate(R.id.action_detail_self, args)
        } catch (e: IllegalArgumentException) {
            // Fallback: navigate to main detail fragment directly
            try {
                findNavController().navigate(R.id.detailFragment, args)
            } catch (e2: IllegalArgumentException) {
                // If all else fails, log error
                e2.printStackTrace()
            }
        }
    }

    private fun loadData() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                val flow = if (position == 0) {
                    viewModel.getFollowers(username)
                } else {
                    viewModel.getFollowing(username)
                }

                flow.collect { result ->
                    when (result) {
                        is Resource.Loading -> showLoading()
                        is Resource.Success -> {
                            if (result.data.isNullOrEmpty()) {
                                showEmpty()
                            } else {
                                showContent(result.data!!)
                            }
                        }
                        is Resource.Error -> showError()
                    }
                }
            }
        }
    }

    private fun showLoading() {
        with(binding) {
            progressBar.isVisible = true
            rvFollow.isVisible = false
            layoutEmpty.isVisible = false
        }
    }

    private fun showContent(users: List<User>) {
        with(binding) {
            progressBar.isVisible = false
            rvFollow.isVisible = true
            layoutEmpty.isVisible = false
        }
        userAdapter.submitList(users)
    }

    private fun showEmpty() {
        with(binding) {
            progressBar.isVisible = false
            rvFollow.isVisible = false
            layoutEmpty.isVisible = true
        }
    }

    private fun showError() {
        with(binding) {
            progressBar.isVisible = false
            rvFollow.isVisible = false
            layoutEmpty.isVisible = true
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val ARG_USERNAME = "username"
        const val ARG_POSITION = "position"
    }
}
