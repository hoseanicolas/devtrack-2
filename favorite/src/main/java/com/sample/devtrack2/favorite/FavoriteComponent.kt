package com.sample.devtrack2.favorite

import android.content.Context
import com.sample.devtrack2.di.FavoriteModuleDependencies
import dagger.BindsInstance
import dagger.Component

@Component(dependencies = [FavoriteModuleDependencies::class])
interface FavoriteComponent {

    fun inject(fragment: FavoriteFragment)

    @Component.Builder
    interface Builder {
        fun context(@BindsInstance context: Context): Builder
        fun appDependencies(dependencies: FavoriteModuleDependencies): Builder
        fun build(): FavoriteComponent
    }
}
