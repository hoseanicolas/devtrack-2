package com.sample.devtrack2.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.sample.devtrack2.core.domain.model.User
import com.sample.devtrack2.databinding.FragmentHomeBinding
import com.sample.devtrack2.ui.adapter.CategoryUserAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by viewModels()

    private lateinit var globalAdapter: CategoryUserAdapter
    private lateinit var indonesianAdapter: CategoryUserAdapter
    private lateinit var androidAdapter: CategoryUserAdapter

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

        setupRecyclerViews()
        setupSwipeRefresh()
        setupRetryButtons()
        observeCategories()
    }

    private fun setupRecyclerViews() {
        val onUserClick: (User) -> Unit = { user ->
            val action = HomeFragmentDirections.actionHomeToDetail(user.login)
            findNavController().navigate(action)
        }

        globalAdapter = CategoryUserAdapter(onUserClick)
        indonesianAdapter = CategoryUserAdapter(onUserClick)
        androidAdapter = CategoryUserAdapter(onUserClick)

        binding.rvGlobal.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = globalAdapter
            setHasFixedSize(true)
        }

        binding.rvIndonesian.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = indonesianAdapter
            setHasFixedSize(true)
        }

        binding.rvAndroid.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = androidAdapter
            setHasFixedSize(true)
        }
    }

    private fun setupSwipeRefresh() {
        binding.swipeRefresh.setOnRefreshListener {
            viewModel.refresh()
        }
    }

    private fun setupRetryButtons() {
        binding.btnGlobalRetry.setOnClickListener {
            viewModel.loadAllCategories()
        }
        binding.btnIndonesianRetry.setOnClickListener {
            viewModel.loadAllCategories()
        }
        binding.btnAndroidRetry.setOnClickListener {
            viewModel.loadAllCategories()
        }
    }

    private fun observeCategories() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.globalPopularState.collectLatest { state ->
                        updateGlobalSection(state)
                    }
                }

                launch {
                    viewModel.indonesianDevState.collectLatest { state ->
                        updateIndonesianSection(state)
                    }
                }

                launch {
                    viewModel.androidDevState.collectLatest { state ->
                        updateAndroidSection(state)
                    }
                }

                launch {
                    viewModel.isRefreshing.collectLatest { isRefreshing ->
                        binding.swipeRefresh.isRefreshing = isRefreshing
                    }
                }
            }
        }
    }

    private fun updateGlobalSection(state: CategoryState) {
        with(binding) {
            when (state) {
                is CategoryState.Loading -> {
                    shimmerGlobal.isVisible = true
                    shimmerGlobal.startShimmer()
                    rvGlobal.isVisible = false
                    layoutGlobalEmpty.isVisible = false
                    layoutGlobalError.isVisible = false
                }
                is CategoryState.Success -> {
                    shimmerGlobal.stopShimmer()
                    shimmerGlobal.isVisible = false
                    rvGlobal.isVisible = true
                    layoutGlobalEmpty.isVisible = false
                    layoutGlobalError.isVisible = false
                    globalAdapter.submitList(state.users)
                }
                is CategoryState.Empty -> {
                    shimmerGlobal.stopShimmer()
                    shimmerGlobal.isVisible = false
                    rvGlobal.isVisible = false
                    layoutGlobalEmpty.isVisible = true
                    layoutGlobalError.isVisible = false
                }
                is CategoryState.Error -> {
                    shimmerGlobal.stopShimmer()
                    shimmerGlobal.isVisible = false
                    rvGlobal.isVisible = false
                    layoutGlobalEmpty.isVisible = false
                    layoutGlobalError.isVisible = true
                    tvGlobalError.text = state.message
                }
            }
        }
    }

    private fun updateIndonesianSection(state: CategoryState) {
        with(binding) {
            when (state) {
                is CategoryState.Loading -> {
                    shimmerIndonesian.isVisible = true
                    shimmerIndonesian.startShimmer()
                    rvIndonesian.isVisible = false
                    layoutIndonesianEmpty.isVisible = false
                    layoutIndonesianError.isVisible = false
                }
                is CategoryState.Success -> {
                    shimmerIndonesian.stopShimmer()
                    shimmerIndonesian.isVisible = false
                    rvIndonesian.isVisible = true
                    layoutIndonesianEmpty.isVisible = false
                    layoutIndonesianError.isVisible = false
                    indonesianAdapter.submitList(state.users)
                }
                is CategoryState.Empty -> {
                    shimmerIndonesian.stopShimmer()
                    shimmerIndonesian.isVisible = false
                    rvIndonesian.isVisible = false
                    layoutIndonesianEmpty.isVisible = true
                    layoutIndonesianError.isVisible = false
                }
                is CategoryState.Error -> {
                    shimmerIndonesian.stopShimmer()
                    shimmerIndonesian.isVisible = false
                    rvIndonesian.isVisible = false
                    layoutIndonesianEmpty.isVisible = false
                    layoutIndonesianError.isVisible = true
                    tvIndonesianError.text = state.message
                }
            }
        }
    }

    private fun updateAndroidSection(state: CategoryState) {
        with(binding) {
            when (state) {
                is CategoryState.Loading -> {
                    shimmerAndroid.isVisible = true
                    shimmerAndroid.startShimmer()
                    rvAndroid.isVisible = false
                    layoutAndroidEmpty.isVisible = false
                    layoutAndroidError.isVisible = false
                }
                is CategoryState.Success -> {
                    shimmerAndroid.stopShimmer()
                    shimmerAndroid.isVisible = false
                    rvAndroid.isVisible = true
                    layoutAndroidEmpty.isVisible = false
                    layoutAndroidError.isVisible = false
                    androidAdapter.submitList(state.users)
                }
                is CategoryState.Empty -> {
                    shimmerAndroid.stopShimmer()
                    shimmerAndroid.isVisible = false
                    rvAndroid.isVisible = false
                    layoutAndroidEmpty.isVisible = true
                    layoutAndroidError.isVisible = false
                }
                is CategoryState.Error -> {
                    shimmerAndroid.stopShimmer()
                    shimmerAndroid.isVisible = false
                    rvAndroid.isVisible = false
                    layoutAndroidEmpty.isVisible = false
                    layoutAndroidError.isVisible = true
                    tvAndroidError.text = state.message
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
