package com.sample.devtrack2.favorite

import android.os.Bundle
import androidx.navigation.NavDirections

object FavoriteFragmentDirections {
    fun actionFavoriteToDetail(username: String): NavDirections {
        return object : NavDirections {
            override val actionId: Int
                get() = R.id.action_favorite_to_detail
            override val arguments: Bundle
                get() = Bundle().apply {
                    putString("username", username)
                }
        }
    }
}
