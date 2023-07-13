package com.griotto.foodtruck.presentation.ui.foodtrucks.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.griotto.foodtruck.databinding.ItemFoodTruckBinding
import javax.inject.Inject

class FoodTruckAdapter @Inject constructor(
) : RecyclerView.Adapter<FoodTruckAdapter.FoodTruckViewHolder>() {

    private val foodTrucks = mutableListOf<FoodTruckDisplayModel>()

    fun setFoodTrucks(newFoodTrucks: List<FoodTruckDisplayModel>) {
        foodTrucks.addAll(newFoodTrucks)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodTruckViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemFoodTruckBinding.inflate(inflater, parent, false)
        return FoodTruckViewHolder(binding)
    }

    override fun getItemCount() = foodTrucks.size

    override fun onBindViewHolder(holder: FoodTruckViewHolder, position: Int) {
        foodTrucks.getOrNull(position)?.let { item ->
            holder.bind(item)
        }
    }

    inner class FoodTruckViewHolder constructor(
        private val binding: ItemFoodTruckBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(foodTruck: FoodTruckDisplayModel) {
            binding.apply {
                applicant.text = foodTruck.applicant
                location.text = foodTruck.location
                description.text = foodTruck.description
                time.text = foodTruck.time
            }
        }
    }

}
