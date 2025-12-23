package com.sample.devtrack2.ui.detail

import com.sample.devtrack2.core.domain.model.User
import com.sample.devtrack2.core.domain.usecase.UserUseCase
import com.sample.devtrack2.core.utils.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

@OptIn(ExperimentalCoroutinesApi::class)
class DetailViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()
    private lateinit var userUseCase: UserUseCase
    private lateinit var viewModel: DetailViewModel

    private val dummyUser = User(
        id = 1,
        login = "testuser",
        avatarUrl = "https://avatar.com",
        htmlUrl = "https://github.com/testuser",
        type = "User",
        name = "Test User",
        company = "Test Company",
        bio = "Test Bio",
        followers = 100,
        following = 50,
        publicRepos = 20,
        isFavorite = false
    )

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        userUseCase = mock(UserUseCase::class.java)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `getUserDetail should emit Success state when user data is available`() = runTest {
        whenever(userUseCase.getUserDetail("testuser")).thenReturn(
            flowOf(Resource.Success(dummyUser))
        )
        whenever(userUseCase.isFavorite("testuser")).thenReturn(
            flowOf(false)
        )

        viewModel = DetailViewModel(userUseCase)
        viewModel.getUserDetail("testuser")

        val state = viewModel.uiState.value
        assertTrue(state is DetailUiState.Success)
        assertEquals("testuser", (state as DetailUiState.Success).user.login)
        assertEquals("Test User", state.user.name)
    }

    @Test
    fun `getUserDetail should emit Error state when user not found`() = runTest {
        whenever(userUseCase.getUserDetail("unknownuser")).thenReturn(
            flowOf(Resource.Error("User not found"))
        )

        viewModel = DetailViewModel(userUseCase)
        viewModel.getUserDetail("unknownuser")

        val state = viewModel.uiState.value
        assertTrue(state is DetailUiState.Error)
        assertEquals("User not found", (state as DetailUiState.Error).message)
    }

    @Test
    fun `getUserDetail should emit Loading state initially`() = runTest {
        whenever(userUseCase.getUserDetail("testuser")).thenReturn(
            flowOf(Resource.Loading())
        )

        viewModel = DetailViewModel(userUseCase)
        viewModel.getUserDetail("testuser")

        val state = viewModel.uiState.value
        assertTrue(state is DetailUiState.Loading)
    }

    @Test
    fun `isFavorite should be false initially`() = runTest {
        whenever(userUseCase.getUserDetail("testuser")).thenReturn(
            flowOf(Resource.Success(dummyUser))
        )
        whenever(userUseCase.isFavorite("testuser")).thenReturn(
            flowOf(false)
        )

        viewModel = DetailViewModel(userUseCase)
        viewModel.getUserDetail("testuser")

        assertFalse(viewModel.isFavorite.value)
    }

    @Test
    fun `isFavorite should be true when user is in favorites`() = runTest {
        val favoriteUser = dummyUser.copy(isFavorite = true)
        whenever(userUseCase.getUserDetail("testuser")).thenReturn(
            flowOf(Resource.Success(favoriteUser))
        )
        whenever(userUseCase.isFavorite("testuser")).thenReturn(
            flowOf(true)
        )

        viewModel = DetailViewModel(userUseCase)
        viewModel.getUserDetail("testuser")

        assertTrue(viewModel.isFavorite.value)
    }

    @Test
    fun `getFollowers should return followers flow`() = runTest {
        val followers = listOf(dummyUser)
        whenever(userUseCase.getUserFollowers("testuser")).thenReturn(
            flowOf(Resource.Success(followers))
        )

        viewModel = DetailViewModel(userUseCase)
        val result = viewModel.getFollowers("testuser")

        result.collect { resource ->
            assertTrue(resource is Resource.Success)
            assertEquals(1, (resource as Resource.Success).data?.size)
        }
    }

    @Test
    fun `getFollowing should return following flow`() = runTest {
        val following = listOf(dummyUser)
        whenever(userUseCase.getUserFollowing("testuser")).thenReturn(
            flowOf(Resource.Success(following))
        )

        viewModel = DetailViewModel(userUseCase)
        val result = viewModel.getFollowing("testuser")

        result.collect { resource ->
            assertTrue(resource is Resource.Success)
            assertEquals(1, (resource as Resource.Success).data?.size)
        }
    }
}
