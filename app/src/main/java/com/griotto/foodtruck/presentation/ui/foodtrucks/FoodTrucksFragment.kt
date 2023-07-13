package com.griotto.foodtruck.presentation.ui.foodtrucks

import android.os.Bundle
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import androidx.core.view.MenuHost
import androidx.core.view.MenuProvider
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.DividerItemDecoration
import com.griotto.foodtruck.R
import com.griotto.foodtruck.databinding.FragmentFoodTrucksBinding
import com.griotto.foodtruck.presentation.ui.base.BaseFragment
import com.griotto.foodtruck.presentation.ui.foodtrucks.adapter.FoodTruckAdapter
import com.griotto.foodtruck.presentation.ui.foodtrucks.adapter.FoodTruckDisplayModel
import com.griotto.foodtruck.presentation.utils.errorfactory.AppError
import com.griotto.foodtruck.presentation.utils.viewBinding
import kotlinx.coroutines.launch
import javax.inject.Inject

class FoodTrucksFragment : BaseFragment(R.layout.fragment_food_trucks) {

    private val binding by viewBinding(FragmentFoodTrucksBinding::bind)

    private val viewModel: FoodTrucksViewModel by viewModels { viewModelFactory }

    @Inject
    lateinit var adapter: FoodTruckAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (savedInstanceState == null) viewModel.fetchOpenFoodTrucks()
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupAppBarMenu()
        binding.apply {
            list.adapter = adapter
            list.addItemDecoration(
                DividerItemDecoration(requireContext(), DividerItemDecoration.VERTICAL)
            )
            errorRetry.retryBtn.setOnClickListener {
                viewModel.fetchOpenFoodTrucks()
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.uiState.collect { state ->
                        when (state) {
                            FoodTruckScreenState.NoOpenFoodTrucks -> displayNoOpenFoodTrucksState()
                            is FoodTruckScreenState.Error -> displayErrorState(state.error)
                            FoodTruckScreenState.Loading -> displayLoadingState()
                            is FoodTruckScreenState.Success -> displaySuccessState(state.data)
                        }
                    }
                }

                launch {
                    viewModel.event.collect { event ->
                        when (event) {
                            FoodTruckScreenEvent.NavigateToMaps -> {
                                findNavController().navigate(
                                    R.id.action_foodTrucksFragment_to_foodTrucksMapsFragment
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    private fun displayLoadingState() {
        binding.apply {
            listLoading.root.isVisible = true
            list.isVisible = false
            noOpenFoodTrucks.isVisible = false
            errorRetry.root.isVisible = false
        }
    }

    private fun displaySuccessState(foodTrucks: List<FoodTruckDisplayModel>) {
        binding.apply {
            listLoading.root.isVisible = false
            adapter.setFoodTrucks(foodTrucks)
            list.isVisible = true
            noOpenFoodTrucks.isVisible = false
            errorRetry.root.isVisible = false
        }
    }

    private fun displayNoOpenFoodTrucksState() {
        binding.apply {
            listLoading.root.isVisible = false
            list.isVisible = false
            noOpenFoodTrucks.isVisible = true
            errorRetry.root.isVisible = false
        }
    }

    private fun displayErrorState(error: AppError) {
        binding.apply {
            listLoading.root.isVisible = false
            list.isVisible = false
            noOpenFoodTrucks.isVisible = false
            errorRetry.errorMessage.text = error.getErrorMessage(requireContext())
            errorRetry.root.isVisible = true
        }
    }

    private fun setupAppBarMenu() {
        val menuHost: MenuHost = requireActivity()
        menuHost.addMenuProvider(object : MenuProvider {
            override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
                menuInflater.inflate(R.menu.menu_main, menu)
            }

            override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
                return when (menuItem.itemId) {
                    R.id.action_map -> {
                        viewModel.onMapMenuItemSelected()
                        true
                    }

                    else -> false
                }
            }
        }, viewLifecycleOwner, Lifecycle.State.RESUMED)
    }

}