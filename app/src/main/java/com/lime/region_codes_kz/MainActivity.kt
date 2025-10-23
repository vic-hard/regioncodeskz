package com.lime.region_codes_kz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.compose.rememberNavController
import com.lime.region_codes_kz.ui.navigation.RegionCodesNavHost
import com.lime.region_codes_kz.ui.theme.RegioncodeskzTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RegioncodeskzTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        CenterAlignedTopAppBar(
                            title = {
                                Text(
                                    style = MaterialTheme.typography.titleSmall,
                                    text = stringResource(R.string.app_name)
                                )
                            },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                ) {
                    val navController = rememberNavController()
                    RegionCodesNavHost(
                        modifier = Modifier.padding(it),
                        navController = navController
                    )
                }
            }
        }
    }
}
