package com.lime.region_codes_kz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.lime.region_codes_kz.ui.drawer.MainNavigationDrawer
import com.lime.region_codes_kz.ui.theme.RegioncodeskzTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RegioncodeskzTheme {
                val navController = rememberNavController()
                MainNavigationDrawer(navController)
            }
        }
    }
}
