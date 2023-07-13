package com.griotto.foodtruck.presentation.ui.navigation

import android.os.Bundle
import android.view.View
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupActionBarWithNavController
import com.griotto.foodtruck.R
import com.griotto.foodtruck.databinding.ActivityNavigationBinding
import com.griotto.foodtruck.presentation.ui.base.BaseActivity
import com.griotto.foodtruck.presentation.utils.viewBinding

class NavigationActivity : BaseActivity() {

    private val binding by viewBinding(ActivityNavigationBinding::inflate)

    private lateinit var navController: NavController

    override val contentLayout: View
        get() = binding.root

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.fragment_container) as NavHostFragment
        navController = navHostFragment.navController

        binding.apply {
            setSupportActionBar(toolbar)
            setupActionBarWithNavController(navController, AppBarConfiguration(navController.graph))
        }
    }

    override fun onSupportNavigateUp() = navController.navigateUp()

}