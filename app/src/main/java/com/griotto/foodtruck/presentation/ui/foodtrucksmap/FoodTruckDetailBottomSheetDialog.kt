package com.griotto.foodtruck.presentation.ui.foodtrucksmap

import android.os.Bundle
import android.view.View
import androidx.core.os.bundleOf
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.griotto.foodtruck.R
import com.griotto.foodtruck.databinding.ItemFoodTruckBinding
import com.griotto.foodtruck.presentation.ui.foodtrucks.adapter.FoodTruckDisplayModel
import com.griotto.foodtruck.presentation.utils.viewBinding

class FoodTruckDetailBottomSheetDialog : BottomSheetDialogFragment(R.layout.item_food_truck) {

    private val binding by viewBinding(ItemFoodTruckBinding::bind)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.apply {
            applicant.text = arguments?.getString(ARG_APPLICANT)
            location.text = arguments?.getString(ARG_LOCATION)
            description.text = arguments?.getString(ARG_DESCRIPTION)
            time.text = arguments?.getString(ARG_TIME)
        }
    }

    companion object {

        private const val ARG_APPLICANT = "arg_applicant"
        private const val ARG_LOCATION = "arg_location"
        private const val ARG_DESCRIPTION = "arg_description"
        private const val ARG_TIME = "arg_time"

        fun newInstance(
            foodTruckDisplayModel: FoodTruckDisplayModel
        ) = FoodTruckDetailBottomSheetDialog().apply {
            arguments = bundleOf(
                ARG_APPLICANT to foodTruckDisplayModel.applicant,
                ARG_LOCATION to foodTruckDisplayModel.location,
                ARG_DESCRIPTION to foodTruckDisplayModel.description,
                ARG_TIME to foodTruckDisplayModel.time
            )
        }

    }

}