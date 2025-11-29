package com.lime.region_codes_kz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.compose.rememberNavController
import com.google.android.play.core.review.ReviewManager
import com.lime.region_codes_kz.ui.drawer.MainNavigationDrawer
import com.lime.region_codes_kz.ui.theme.RegioncodeskzTheme
import com.lime.region_codes_kz.viewmodel.MainViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val mainViewModel: MainViewModel by viewModels()

    @Inject
    lateinit var reviewManager: ReviewManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RegioncodeskzTheme {
                val navController = rememberNavController()
                MainNavigationDrawer(navController)
            }
        }
        observeReviewTrigger()
    }

    private fun observeReviewTrigger() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                mainViewModel.reviewTrigger.collect {
                    showInAppReviewDialog()
                }
            }
        }
    }

    private fun showInAppReviewDialog() {
        reviewManager.requestReviewFlow().addOnCompleteListener {
            if (it.isSuccessful) {
                reviewManager.launchReviewFlow(this, it.result)
            }
        }
    }
}
