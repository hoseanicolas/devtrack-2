package com.sample.devtrack2.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.sample.devtrack2.R
import com.sample.devtrack2.core.domain.model.User
import com.sample.devtrack2.databinding.ItemUserHorizontalBinding

class CategoryUserAdapter(
    private val onItemClick: (User) -> Unit
) : ListAdapter<User, CategoryUserAdapter.CategoryUserViewHolder>(UserDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryUserViewHolder {
        val binding = ItemUserHorizontalBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CategoryUserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CategoryUserViewHolder, position: Int) {
        holder.bind(getItem(position), position + 1)
    }

    inner class CategoryUserViewHolder(
        private val binding: ItemUserHorizontalBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(user: User, rank: Int) {
            with(binding) {
                tvRank.text = rank.toString()
                tvUsername.text = user.login
                tvType.text = user.type ?: "User"

                Glide.with(itemView.context)
                    .load(user.avatarUrl)
                    .transition(DrawableTransitionOptions.withCrossFade())
                    .placeholder(R.drawable.ic_user_placeholder)
                    .error(R.drawable.ic_user_placeholder)
                    .circleCrop()
                    .into(ivAvatar)

                root.setOnClickListener {
                    onItemClick(user)
                }
            }
        }
    }

    class UserDiffCallback : DiffUtil.ItemCallback<User>() {
        override fun areItemsTheSame(oldItem: User, newItem: User): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: User, newItem: User): Boolean =
            oldItem == newItem
    }
}
