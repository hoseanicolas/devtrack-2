package com.sample.devtrack2.core.utils

import com.sample.devtrack2.core.data.source.local.entity.UserEntity
import com.sample.devtrack2.core.data.source.remote.response.UserDetailResponse
import com.sample.devtrack2.core.data.source.remote.response.UserResponse
import com.sample.devtrack2.core.domain.model.User

object DataMapper {

    fun mapResponsesToEntities(input: List<UserResponse>): List<UserEntity> =
        input.map { response ->
            UserEntity(
                id = response.id,
                login = response.login,
                avatarUrl = response.avatarUrl,
                htmlUrl = response.htmlUrl,
                type = response.type,
                isFavorite = false
            )
        }

    fun mapEntitiesToDomain(input: List<UserEntity>): List<User> =
        input.map { entity ->
            User(
                id = entity.id,
                login = entity.login,
                avatarUrl = entity.avatarUrl,
                htmlUrl = entity.htmlUrl,
                type = entity.type,
                name = entity.name,
                company = entity.company,
                blog = entity.blog,
                location = entity.location,
                email = entity.email,
                bio = entity.bio,
                publicRepos = entity.publicRepos,
                publicGists = entity.publicGists,
                followers = entity.followers,
                following = entity.following,
                isFavorite = entity.isFavorite
            )
        }

    fun mapEntityToDomain(entity: UserEntity): User =
        User(
            id = entity.id,
            login = entity.login,
            avatarUrl = entity.avatarUrl,
            htmlUrl = entity.htmlUrl,
            type = entity.type,
            name = entity.name,
            company = entity.company,
            blog = entity.blog,
            location = entity.location,
            email = entity.email,
            bio = entity.bio,
            publicRepos = entity.publicRepos,
            publicGists = entity.publicGists,
            followers = entity.followers,
            following = entity.following,
            isFavorite = entity.isFavorite
        )

    fun mapDomainToEntity(domain: User): UserEntity =
        UserEntity(
            id = domain.id,
            login = domain.login,
            avatarUrl = domain.avatarUrl,
            htmlUrl = domain.htmlUrl,
            type = domain.type,
            name = domain.name,
            company = domain.company,
            blog = domain.blog,
            location = domain.location,
            email = domain.email,
            bio = domain.bio,
            publicRepos = domain.publicRepos,
            publicGists = domain.publicGists,
            followers = domain.followers,
            following = domain.following,
            isFavorite = domain.isFavorite
        )

    fun mapDetailResponseToEntity(response: UserDetailResponse, isFavorite: Boolean = false): UserEntity =
        UserEntity(
            id = response.id,
            login = response.login,
            avatarUrl = response.avatarUrl,
            htmlUrl = response.htmlUrl,
            type = response.type,
            name = response.name,
            company = response.company,
            blog = response.blog,
            location = response.location,
            email = response.email,
            bio = response.bio,
            publicRepos = response.publicRepos,
            publicGists = response.publicGists,
            followers = response.followers,
            following = response.following,
            isFavorite = isFavorite
        )

    fun mapDetailResponseToDomain(response: UserDetailResponse, isFavorite: Boolean = false): User =
        User(
            id = response.id,
            login = response.login,
            avatarUrl = response.avatarUrl,
            htmlUrl = response.htmlUrl,
            type = response.type,
            name = response.name,
            company = response.company,
            blog = response.blog,
            location = response.location,
            email = response.email,
            bio = response.bio,
            publicRepos = response.publicRepos,
            publicGists = response.publicGists,
            followers = response.followers,
            following = response.following,
            isFavorite = isFavorite
        )

    fun mapResponsesToDomain(input: List<UserResponse>): List<User> =
        input.map { response ->
            User(
                id = response.id,
                login = response.login,
                avatarUrl = response.avatarUrl,
                htmlUrl = response.htmlUrl,
                type = response.type,
                isFavorite = false
            )
        }
}
