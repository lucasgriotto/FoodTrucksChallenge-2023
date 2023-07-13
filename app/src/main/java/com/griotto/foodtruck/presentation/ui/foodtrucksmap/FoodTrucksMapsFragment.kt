package com.griotto.foodtruck.presentation.ui.foodtrucksmap

import android.os.Bundle
import android.view.View
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.flowWithLifecycle
import androidx.lifecycle.lifecycleScope
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.GoogleMap.OnMarkerClickListener
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.LatLngBounds
import com.google.android.gms.maps.model.MarkerOptions
import com.griotto.foodtruck.R
import com.griotto.foodtruck.presentation.ui.base.BaseFragment
import com.griotto.foodtruck.presentation.ui.foodtrucks.adapter.FoodTruckDisplayModel
import kotlinx.coroutines.launch

class FoodTrucksMapsFragment : BaseFragment(R.layout.fragment_food_trucks_maps) {

    private val viewModel: FoodTrucksMapsViewModel by viewModels { viewModelFactory }

    private var googleMap: GoogleMap? = null

    private val googleMapsPadding by lazy {
        resources.getDimensionPixelSize(R.dimen.google_map_padding)
    }

    private val callback = OnMapReadyCallback { map ->
        googleMap = map
        viewModel.fetchOpenFoodTrucks()
    }

    private val onMarkerClick = OnMarkerClickListener { marker ->
        (marker.tag as? Int)?.let { index -> viewModel.onMarkerClick(index) }
        true
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.event.flowWithLifecycle(
                viewLifecycleOwner.lifecycle,
                Lifecycle.State.STARTED
            ).collect { event ->
                when (event) {
                    is FoodTrucksMapScreenEvent.DisplayFoodTruckDetail -> {
                        showFoodTruckDetail(event.data)
                    }

                    is FoodTrucksMapScreenEvent.DisplayFoodTruckMarkers -> {
                        addFoodTrucksMarkers(event.data, event.isFirstMapLoad)
                    }
                }
            }
        }

        val mapFragment =
            childFragmentManager.findFragmentById(R.id.map_view) as SupportMapFragment?
        mapFragment?.getMapAsync(callback)
    }

    private fun addFoodTrucksMarkers(
        locations: List<LatLng>,
        isFirstMapLoad: Boolean
    ) {
        googleMap?.let { map ->
            val builder = LatLngBounds.Builder()
            locations.forEachIndexed { index, location ->
                val marker = map.addMarker(MarkerOptions().position(location))
                marker?.tag = index
                builder.include(location)
            }
            map.setOnMapLoadedCallback {
                if (isFirstMapLoad) {
                    CameraUpdateFactory.newLatLngBounds(builder.build(), googleMapsPadding)
                        .also { camera -> map.moveCamera(camera) }
                    viewModel.onMapLoaded()
                }
            }
            map.setOnMarkerClickListener(onMarkerClick)
        }
    }

    private fun showFoodTruckDetail(foodTruck: FoodTruckDisplayModel) {
        val dialog = FoodTruckDetailBottomSheetDialog.newInstance(foodTruck)
        dialog.show(childFragmentManager, null)
    }
}