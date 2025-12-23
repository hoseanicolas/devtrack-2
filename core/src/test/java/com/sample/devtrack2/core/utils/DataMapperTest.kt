package com.sample.devtrack2.core.utils

import com.sample.devtrack2.core.data.source.local.entity.UserEntity
import com.sample.devtrack2.core.data.source.remote.response.UserDetailResponse
import com.sample.devtrack2.core.data.source.remote.response.UserResponse
import com.sample.devtrack2.core.domain.model.User
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DataMapperTest {

    @Test
    fun `mapResponsesToEntities should map UserResponse list to UserEntity list`() {
        val responses = listOf(
            UserResponse(
                id = 1,
                login = "user1",
                avatarUrl = "https://avatar1.com",
                htmlUrl = "https://github.com/user1",
                type = "User"
            ),
            UserResponse(
                id = 2,
                login = "user2",
                avatarUrl = "https://avatar2.com",
                htmlUrl = "https://github.com/user2",
                type = "Organization"
            )
        )

        val entities = DataMapper.mapResponsesToEntities(responses)

        assertEquals(2, entities.size)
        assertEquals(1, entities[0].id)
        assertEquals("user1", entities[0].login)
        assertEquals("https://avatar1.com", entities[0].avatarUrl)
        assertEquals("User", entities[0].type)
        assertFalse(entities[0].isFavorite)
    }

    @Test
    fun `mapEntitiesToDomain should map UserEntity list to User list`() {
        val entities = listOf(
            UserEntity(
                id = 1,
                login = "user1",
                avatarUrl = "https://avatar1.com",
                htmlUrl = "https://github.com/user1",
                type = "User",
                name = "User One",
                company = "Company One",
                isFavorite = true
            )
        )

        val users = DataMapper.mapEntitiesToDomain(entities)

        assertEquals(1, users.size)
        assertEquals(1, users[0].id)
        assertEquals("user1", users[0].login)
        assertEquals("User One", users[0].name)
        assertEquals("Company One", users[0].company)
        assertTrue(users[0].isFavorite)
    }

    @Test
    fun `mapEntityToDomain should map single UserEntity to User`() {
        val entity = UserEntity(
            id = 1,
            login = "testuser",
            avatarUrl = "https://avatar.com",
            htmlUrl = "https://github.com/testuser",
            type = "User",
            name = "Test User",
            bio = "Bio here",
            followers = 100,
            following = 50,
            isFavorite = false
        )

        val user = DataMapper.mapEntityToDomain(entity)

        assertEquals(1, user.id)
        assertEquals("testuser", user.login)
        assertEquals("Test User", user.name)
        assertEquals("Bio here", user.bio)
        assertEquals(100, user.followers)
        assertEquals(50, user.following)
        assertFalse(user.isFavorite)
    }

    @Test
    fun `mapDomainToEntity should map User to UserEntity`() {
        val user = User(
            id = 1,
            login = "testuser",
            avatarUrl = "https://avatar.com",
            htmlUrl = "https://github.com/testuser",
            type = "User",
            name = "Test User",
            isFavorite = true
        )

        val entity = DataMapper.mapDomainToEntity(user)

        assertEquals(1, entity.id)
        assertEquals("testuser", entity.login)
        assertEquals("Test User", entity.name)
        assertTrue(entity.isFavorite)
    }

    @Test
    fun `mapDetailResponseToEntity should map UserDetailResponse to UserEntity`() {
        val response = UserDetailResponse(
            id = 1,
            login = "detailuser",
            avatarUrl = "https://avatar.com",
            htmlUrl = "https://github.com/detailuser",
            name = "Detail User",
            company = "@company",
            blog = "https://blog.com",
            location = "Jakarta",
            email = "user@email.com",
            bio = "A developer",
            publicRepos = 10,
            publicGists = 5,
            followers = 100,
            following = 50,
            createdAt = "2020-01-01",
            type = "User"
        )

        val entity = DataMapper.mapDetailResponseToEntity(response, true)

        assertEquals(1, entity.id)
        assertEquals("detailuser", entity.login)
        assertEquals("Detail User", entity.name)
        assertEquals("@company", entity.company)
        assertEquals("Jakarta", entity.location)
        assertEquals(100, entity.followers)
        assertTrue(entity.isFavorite)
    }

    @Test
    fun `mapDetailResponseToDomain should map UserDetailResponse to User`() {
        val response = UserDetailResponse(
            id = 1,
            login = "domainuser",
            avatarUrl = "https://avatar.com",
            htmlUrl = "https://github.com/domainuser",
            name = "Domain User",
            company = null,
            blog = null,
            location = "Bandung",
            email = null,
            bio = "Developer",
            publicRepos = 20,
            publicGists = 3,
            followers = 200,
            following = 100,
            createdAt = "2021-01-01",
            type = "User"
        )

        val user = DataMapper.mapDetailResponseToDomain(response, false)

        assertEquals(1, user.id)
        assertEquals("domainuser", user.login)
        assertEquals("Domain User", user.name)
        assertEquals("Bandung", user.location)
        assertEquals(200, user.followers)
        assertFalse(user.isFavorite)
    }

    @Test
    fun `mapResponsesToDomain should map UserResponse list to User list`() {
        val responses = listOf(
            UserResponse(
                id = 1,
                login = "user1",
                avatarUrl = "https://avatar1.com",
                htmlUrl = "https://github.com/user1",
                type = "User"
            )
        )

        val users = DataMapper.mapResponsesToDomain(responses)

        assertEquals(1, users.size)
        assertEquals("user1", users[0].login)
        assertFalse(users[0].isFavorite)
    }
}
