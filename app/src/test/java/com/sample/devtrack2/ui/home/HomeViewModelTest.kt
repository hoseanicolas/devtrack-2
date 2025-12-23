package com.sample.devtrack2.ui.home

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
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()
    private lateinit var userUseCase: UserUseCase
    private lateinit var viewModel: HomeViewModel

    private val dummyUsers = listOf(
        User(
            id = 1,
            login = "user1",
            avatarUrl = "https://avatar1.com",
            htmlUrl = "https://github.com/user1",
            type = "User"
        ),
        User(
            id = 2,
            login = "user2",
            avatarUrl = "https://avatar2.com",
            htmlUrl = "https://github.com/user2",
            type = "User"
        )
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

    private fun setupDefaultMocks() {
        whenever(userUseCase.getGlobalPopularUsers()).thenReturn(
            flowOf(Resource.Success(dummyUsers))
        )
        whenever(userUseCase.getIndonesianDevelopers()).thenReturn(
            flowOf(Resource.Success(dummyUsers))
        )
        whenever(userUseCase.getAndroidDevelopers()).thenReturn(
            flowOf(Resource.Success(dummyUsers))
        )
    }

    @Test
    fun `globalPopularState should emit Success state when data is available`() = runTest {
        setupDefaultMocks()

        viewModel = HomeViewModel(userUseCase)

        val state = viewModel.globalPopularState.value
        assertTrue(state is CategoryState.Success)
        assertEquals(2, (state as CategoryState.Success).users.size)
    }

    @Test
    fun `indonesianDevState should emit Success state when data is available`() = runTest {
        setupDefaultMocks()

        viewModel = HomeViewModel(userUseCase)

        val state = viewModel.indonesianDevState.value
        assertTrue(state is CategoryState.Success)
        assertEquals(2, (state as CategoryState.Success).users.size)
    }

    @Test
    fun `androidDevState should emit Success state when data is available`() = runTest {
        setupDefaultMocks()

        viewModel = HomeViewModel(userUseCase)

        val state = viewModel.androidDevState.value
        assertTrue(state is CategoryState.Success)
        assertEquals(2, (state as CategoryState.Success).users.size)
    }

    @Test
    fun `globalPopularState should emit Empty state when data is empty`() = runTest {
        whenever(userUseCase.getGlobalPopularUsers()).thenReturn(
            flowOf(Resource.Success(emptyList()))
        )
        whenever(userUseCase.getIndonesianDevelopers()).thenReturn(
            flowOf(Resource.Success(dummyUsers))
        )
        whenever(userUseCase.getAndroidDevelopers()).thenReturn(
            flowOf(Resource.Success(dummyUsers))
        )

        viewModel = HomeViewModel(userUseCase)

        val state = viewModel.globalPopularState.value
        assertTrue(state is CategoryState.Empty)
    }

    @Test
    fun `globalPopularState should emit Error state when error occurs`() = runTest {
        whenever(userUseCase.getGlobalPopularUsers()).thenReturn(
            flowOf(Resource.Error("Network error"))
        )
        whenever(userUseCase.getIndonesianDevelopers()).thenReturn(
            flowOf(Resource.Success(dummyUsers))
        )
        whenever(userUseCase.getAndroidDevelopers()).thenReturn(
            flowOf(Resource.Success(dummyUsers))
        )

        viewModel = HomeViewModel(userUseCase)

        val state = viewModel.globalPopularState.value
        assertTrue(state is CategoryState.Error)
        assertEquals("Network error", (state as CategoryState.Error).message)
    }

    @Test
    fun `indonesianDevState should emit Error state when error occurs`() = runTest {
        whenever(userUseCase.getGlobalPopularUsers()).thenReturn(
            flowOf(Resource.Success(dummyUsers))
        )
        whenever(userUseCase.getIndonesianDevelopers()).thenReturn(
            flowOf(Resource.Error("Network error"))
        )
        whenever(userUseCase.getAndroidDevelopers()).thenReturn(
            flowOf(Resource.Success(dummyUsers))
        )

        viewModel = HomeViewModel(userUseCase)

        val state = viewModel.indonesianDevState.value
        assertTrue(state is CategoryState.Error)
        assertEquals("Network error", (state as CategoryState.Error).message)
    }

    @Test
    fun `androidDevState should emit Error state when error occurs`() = runTest {
        whenever(userUseCase.getGlobalPopularUsers()).thenReturn(
            flowOf(Resource.Success(dummyUsers))
        )
        whenever(userUseCase.getIndonesianDevelopers()).thenReturn(
            flowOf(Resource.Success(dummyUsers))
        )
        whenever(userUseCase.getAndroidDevelopers()).thenReturn(
            flowOf(Resource.Error("Network error"))
        )

        viewModel = HomeViewModel(userUseCase)

        val state = viewModel.androidDevState.value
        assertTrue(state is CategoryState.Error)
        assertEquals("Network error", (state as CategoryState.Error).message)
    }

    @Test
    fun `isRefreshing should be false after all categories loaded`() = runTest {
        setupDefaultMocks()

        viewModel = HomeViewModel(userUseCase)

        val isRefreshing = viewModel.isRefreshing.value
        assertEquals(false, isRefreshing)
    }
}
