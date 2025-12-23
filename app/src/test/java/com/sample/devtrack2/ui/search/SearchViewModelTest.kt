package com.sample.devtrack2.ui.search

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
import org.mockito.kotlin.any
import org.mockito.kotlin.whenever

@OptIn(ExperimentalCoroutinesApi::class)
class SearchViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()
    private lateinit var userUseCase: UserUseCase
    private lateinit var viewModel: SearchViewModel

    private val dummySearchResults = listOf(
        User(
            id = 1,
            login = "searchuser1",
            avatarUrl = "https://avatar1.com",
            htmlUrl = "https://github.com/searchuser1",
            type = "User"
        ),
        User(
            id = 2,
            login = "searchuser2",
            avatarUrl = "https://avatar2.com",
            htmlUrl = "https://github.com/searchuser2",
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

    @Test
    fun `initial state should be Initial`() = runTest {
        whenever(userUseCase.searchUsers(any())).thenReturn(
            flowOf(Resource.Success(dummySearchResults))
        )

        viewModel = SearchViewModel(userUseCase)

        val state = viewModel.uiState.value
        assertTrue(state is SearchUiState.Initial)
    }

    @Test
    fun `setSearchQuery with empty string should emit Initial state`() = runTest {
        whenever(userUseCase.searchUsers(any())).thenReturn(
            flowOf(Resource.Success(dummySearchResults))
        )

        viewModel = SearchViewModel(userUseCase)
        viewModel.setSearchQuery("")

        val state = viewModel.uiState.value
        assertTrue(state is SearchUiState.Initial)
    }

    @Test
    fun `searchQuery should be updated when setSearchQuery is called`() = runTest {
        whenever(userUseCase.searchUsers(any())).thenReturn(
            flowOf(Resource.Success(dummySearchResults))
        )

        viewModel = SearchViewModel(userUseCase)
        viewModel.setSearchQuery("newquery")

        assertEquals("newquery", viewModel.searchQuery.value)
    }

    @Test
    fun `setSearchQuery should update query value`() = runTest {
        whenever(userUseCase.searchUsers(any())).thenReturn(
            flowOf(Resource.Success(dummySearchResults))
        )

        viewModel = SearchViewModel(userUseCase)
        viewModel.setSearchQuery("test")

        assertEquals("test", viewModel.searchQuery.value)
    }

    @Test
    fun `setSearchQuery with blank should set Initial state`() = runTest {
        whenever(userUseCase.searchUsers(any())).thenReturn(
            flowOf(Resource.Success(dummySearchResults))
        )

        viewModel = SearchViewModel(userUseCase)
        viewModel.setSearchQuery("   ")

        val state = viewModel.uiState.value
        assertTrue(state is SearchUiState.Initial)
    }
}
