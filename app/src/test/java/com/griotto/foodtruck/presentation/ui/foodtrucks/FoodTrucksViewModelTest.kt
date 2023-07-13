package com.griotto.foodtruck.presentation.ui.foodtrucks

import app.cash.turbine.test
import com.griotto.foodtruck.domain.model.FoodTruck
import com.griotto.foodtruck.domain.usecase.FetchOpenFoodTrucksUseCase
import com.griotto.foodtruck.domain.util.Response
import com.griotto.foodtruck.presentation.ui.foodtrucks.adapter.toFoodTruckDisplayModel
import com.griotto.foodtruck.presentation.utils.errorfactory.AppError
import com.griotto.foodtruck.util.MainDispatcherRule
import io.mockk.MockKAnnotations
import io.mockk.coEvery
import io.mockk.impl.annotations.MockK
import kotlinx.coroutines.test.runTest
import org.hamcrest.MatcherAssert
import org.hamcrest.core.IsInstanceOf.instanceOf
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import java.net.ConnectException

private const val EMPTY_STRING = ""

internal class FoodTrucksViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var viewModel: FoodTrucksViewModel

    @MockK
    private lateinit var fetchOpenFoodTrucksUseCase: FetchOpenFoodTrucksUseCase

    @Before
    fun setUp() {
        MockKAnnotations.init(this, relaxed = true)
        viewModel = FoodTrucksViewModel(fetchOpenFoodTrucksUseCase)
    }

    @Test
    fun `should await no open food trucks when fetching is success and empty data`() =
        runTest {
            val response = emptyList<FoodTruck>()
            coEvery { fetchOpenFoodTrucksUseCase.execute(true) } returns Response.Success(response)
            viewModel.uiState.test {
                viewModel.fetchOpenFoodTrucks()
                val loading = awaitItem()
                MatcherAssert.assertThat(
                    loading,
                    instanceOf(FoodTruckScreenState.Loading::class.java)
                )
                val success = awaitItem()
                MatcherAssert.assertThat(
                    success,
                    instanceOf(FoodTruckScreenState.NoOpenFoodTrucks::class.java)
                )
            }
        }

    @Test
    fun `should await food trucks when fetching is success and have data`() =
        runTest {
            val mockFoodTruck = FoodTruck(
                EMPTY_STRING, EMPTY_STRING, EMPTY_STRING, EMPTY_STRING, EMPTY_STRING,
                EMPTY_STRING, EMPTY_STRING, EMPTY_STRING, EMPTY_STRING, EMPTY_STRING
            )
            val response = listOf(mockFoodTruck)
            coEvery { fetchOpenFoodTrucksUseCase.execute(true) } returns Response.Success(response)
            viewModel.uiState.test {
                viewModel.fetchOpenFoodTrucks()
                val loading = awaitItem()
                MatcherAssert.assertThat(
                    loading,
                    instanceOf(FoodTruckScreenState.Loading::class.java)
                )
                val success = awaitItem()
                MatcherAssert.assertThat(
                    success,
                    instanceOf(FoodTruckScreenState.Success::class.java)
                )
                val expectedData = response.map { it.toFoodTruckDisplayModel() }
                val data = (success as FoodTruckScreenState.Success).data
                assertEquals(expectedData, data)
            }
        }

    @Test
    fun `should await error when fetch match result fail`() = runTest {
        val connectError = ConnectException()
        coEvery { fetchOpenFoodTrucksUseCase.execute(true) } returns Response.Error(connectError)
        viewModel.uiState.test {
            viewModel.fetchOpenFoodTrucks()
            val loading = awaitItem()
            MatcherAssert.assertThat(loading, instanceOf(FoodTruckScreenState.Loading::class.java))
            val error = awaitItem()
            MatcherAssert.assertThat(error, instanceOf(FoodTruckScreenState.Error::class.java))
            val appError = (error as FoodTruckScreenState.Error).error
            MatcherAssert.assertThat(appError, instanceOf(AppError.Connection::class.java))
        }
    }

}
