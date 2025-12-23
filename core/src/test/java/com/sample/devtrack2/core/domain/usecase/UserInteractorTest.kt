package com.sample.devtrack2.core.domain.usecase

import com.sample.devtrack2.core.domain.model.User
import com.sample.devtrack2.core.domain.repository.IUserRepository
import com.sample.devtrack2.core.utils.Resource
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

@OptIn(ExperimentalCoroutinesApi::class)
class UserInteractorTest {

    @Mock
    private lateinit var userRepository: IUserRepository

    private lateinit var userInteractor: UserInteractor

    private val dummyUser = User(
        id = 1,
        login = "testuser",
        avatarUrl = "https://avatar.com",
        htmlUrl = "https://github.com/testuser",
        type = "User",
        name = "Test User",
        isFavorite = false
    )

    private val dummyUsers = listOf(dummyUser)

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        userInteractor = UserInteractor(userRepository)
    }

    @Test
    fun `getUsers should return users from repository`() = runTest {
        whenever(userRepository.getUsers()).thenReturn(
            flowOf(Resource.Success(dummyUsers))
        )

        val result = userInteractor.getUsers().first()

        assertTrue(result is Resource.Success)
        assertEquals(1, (result as Resource.Success).data?.size)
        assertEquals("testuser", result.data?.first()?.login)
    }

    @Test
    fun `getUserDetail should return user detail from repository`() = runTest {
        whenever(userRepository.getUserDetail("testuser")).thenReturn(
            flowOf(Resource.Success(dummyUser))
        )

        val result = userInteractor.getUserDetail("testuser").first()

        assertTrue(result is Resource.Success)
        assertEquals("testuser", (result as Resource.Success).data?.login)
        assertEquals("Test User", result.data?.name)
    }

    @Test
    fun `searchUsers should return search results from repository`() = runTest {
        whenever(userRepository.searchUsers("test")).thenReturn(
            flowOf(Resource.Success(dummyUsers))
        )

        val result = userInteractor.searchUsers("test").first()

        assertTrue(result is Resource.Success)
        assertEquals(1, (result as Resource.Success).data?.size)
    }

    @Test
    fun `getFavoriteUsers should return favorite users from repository`() = runTest {
        val favoriteUsers = listOf(dummyUser.copy(isFavorite = true))
        whenever(userRepository.getFavoriteUsers()).thenReturn(
            flowOf(favoriteUsers)
        )

        val result = userInteractor.getFavoriteUsers().first()

        assertEquals(1, result.size)
        assertTrue(result.first().isFavorite)
    }

    @Test
    fun `getUserFollowers should return followers from repository`() = runTest {
        whenever(userRepository.getUserFollowers("testuser")).thenReturn(
            flowOf(Resource.Success(dummyUsers))
        )

        val result = userInteractor.getUserFollowers("testuser").first()

        assertTrue(result is Resource.Success)
        assertEquals(1, (result as Resource.Success).data?.size)
    }

    @Test
    fun `getUserFollowing should return following from repository`() = runTest {
        whenever(userRepository.getUserFollowing("testuser")).thenReturn(
            flowOf(Resource.Success(dummyUsers))
        )

        val result = userInteractor.getUserFollowing("testuser").first()

        assertTrue(result is Resource.Success)
        assertEquals(1, (result as Resource.Success).data?.size)
    }

    @Test
    fun `setFavoriteUser should call repository setFavoriteUser`() = runTest {
        userInteractor.setFavoriteUser(dummyUser, true)

        verify(userRepository).setFavoriteUser(dummyUser, true)
    }

    @Test
    fun `isFavorite should return favorite status from repository`() = runTest {
        whenever(userRepository.isFavorite("testuser")).thenReturn(
            flowOf(true)
        )

        val result = userInteractor.isFavorite("testuser").first()

        assertTrue(result)
    }

    @Test
    fun `isFavorite should return false when user is not favorite`() = runTest {
        whenever(userRepository.isFavorite("notfavorite")).thenReturn(
            flowOf(false)
        )

        val result = userInteractor.isFavorite("notfavorite").first()

        assertFalse(result)
    }

    @Test
    fun `getUsers should return error when repository fails`() = runTest {
        whenever(userRepository.getUsers()).thenReturn(
            flowOf(Resource.Error("Network error"))
        )

        val result = userInteractor.getUsers().first()

        assertTrue(result is Resource.Error)
        assertEquals("Network error", (result as Resource.Error).message)
    }
}
