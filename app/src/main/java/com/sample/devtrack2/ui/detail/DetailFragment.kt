package com.sample.devtrack2.ui.detail

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.google.android.material.tabs.TabLayoutMediator
import com.sample.devtrack2.R
import com.sample.devtrack2.core.domain.model.User
import com.sample.devtrack2.databinding.FragmentDetailBinding
import com.sample.devtrack2.ui.adapter.FollowPagerAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import androidx.core.net.toUri

@AndroidEntryPoint
class DetailFragment : Fragment() {

    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DetailViewModel by viewModels()
    private val args: DetailFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupToolbar()
        setupViewPager()
        observeUiState()
        observeFavoriteState()

        viewModel.getUserDetail(args.username)
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            findNavController().navigateUp()
        }
    }

    private fun setupViewPager() {
        val pagerAdapter = FollowPagerAdapter(this, args.username)
        binding.viewPager.adapter = pagerAdapter

        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = when (position) {
                0 -> getString(R.string.followers)
                1 -> getString(R.string.following)
                else -> null
            }
        }.attach()
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    when (state) {
                        is DetailUiState.Loading -> showLoading()
                        is DetailUiState.Success -> showContent(state.user)
                        is DetailUiState.Error -> showError(state.message)
                    }
                }
            }
        }
    }

    private fun observeFavoriteState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.isFavorite.collect { isFavorite ->
                    updateFavoriteButton(isFavorite)
                }
            }
        }
    }

    private fun showLoading() {
        with(binding) {
            progressBar.isVisible = true
            contentLayout.isVisible = false
            layoutError.isVisible = false
        }
    }

    private fun showContent(user: User) {
        with(binding) {
            progressBar.isVisible = false
            contentLayout.isVisible = true
            layoutError.isVisible = false

            toolbar.title = user.login

            Glide.with(requireContext())
                .load(user.avatarUrl)
                .transition(DrawableTransitionOptions.withCrossFade())
                .placeholder(R.drawable.ic_user_placeholder)
                .error(R.drawable.ic_user_placeholder)
                .circleCrop()
                .into(ivAvatar)

            tvName.text = user.name ?: user.login
            tvUsername.text = getString(R.string.username_format, user.login)
            tvBio.text = user.bio ?: getString(R.string.no_bio)
            tvBio.isVisible = !user.bio.isNullOrEmpty()

            tvCompany.text = user.company ?: "-"
            tvLocation.text = user.location ?: "-"
            tvBlog.text = user.blog.takeIf { !it.isNullOrEmpty() } ?: "-"
            tvEmail.text = user.email ?: "-"

            tvRepos.text = (user.publicRepos ?: 0).toString()
            tvGists.text = (user.publicGists ?: 0).toString()
            tvFollowers.text = (user.followers ?: 0).toString()
            tvFollowing.text = (user.following ?: 0).toString()

            btnGithub.setOnClickListener {
                user.htmlUrl?.let { url ->
                    val intent = Intent(Intent.ACTION_VIEW, url.toUri())
                    startActivity(intent)
                }
            }

            fabFavorite.setOnClickListener {
                viewModel.toggleFavorite()
            }
        }
    }

    private fun updateFavoriteButton(isFavorite: Boolean) {
        val iconRes = if (isFavorite) {
            R.drawable.ic_favorite_filled
        } else {
            R.drawable.ic_favorite_border
        }
        binding.fabFavorite.setImageDrawable(
            ContextCompat.getDrawable(requireContext(), iconRes)
        )
    }

    private fun showError(message: String) {
        with(binding) {
            progressBar.isVisible = false
            contentLayout.isVisible = false
            layoutError.isVisible = true
            tvError.text = message
            btnRetry.setOnClickListener {
                viewModel.getUserDetail(args.username)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
