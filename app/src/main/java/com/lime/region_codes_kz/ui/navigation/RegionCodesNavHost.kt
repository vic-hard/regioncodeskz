package com.lime.region_codes_kz.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.lime.region_codes_kz.ui.model.ModernLicensePlatesState
import com.lime.region_codes_kz.ui.model.OldLicensePlatesState
import com.lime.region_codes_kz.ui.navigation.destinations.Destination
import com.lime.region_codes_kz.ui.navigation.destinations.DiplomaticLicensePlates
import com.lime.region_codes_kz.ui.navigation.destinations.ModernLicensePlates
import com.lime.region_codes_kz.ui.navigation.destinations.OldLicensePlates
import com.lime.region_codes_kz.ui.screens.DiplomaticLicensePlatesScreen
import com.lime.region_codes_kz.ui.screens.ModernLicensePlatesScreen
import com.lime.region_codes_kz.ui.screens.OldLicensePlatesScreen
import com.lime.region_codes_kz.viewmodel.DiplomaticLicensePlatesViewModel
import com.lime.region_codes_kz.viewmodel.ModernLicensePlatesViewModel
import com.lime.region_codes_kz.viewmodel.OldLicensePlatesViewModel

@Composable
internal fun RegionCodesNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = ModernLicensePlates,
        modifier = modifier
    ) {
        composable<ModernLicensePlates> {
            val viewModel: ModernLicensePlatesViewModel = hiltViewModel()
            val state: ModernLicensePlatesState by viewModel.state.collectAsState()
            ModernLicensePlatesScreen(state, viewModel::onKeyboardButtonClick)
        }

        composable<OldLicensePlates> {
            val viewModel: OldLicensePlatesViewModel = hiltViewModel()
            val state: OldLicensePlatesState by viewModel.state.collectAsState()
            OldLicensePlatesScreen(state, viewModel::onKeyboardButtonClick)
        }

        composable<DiplomaticLicensePlates> {
            val viewModel: DiplomaticLicensePlatesViewModel = hiltViewModel()
            val state: ModernLicensePlatesState by viewModel.state.collectAsState()
            DiplomaticLicensePlatesScreen(state, viewModel::onKeyboardButtonClick)
        }
    }
}

inline fun <reified T : Destination> NavController.navigateSingleTop(destination: T) {
    val currentRoute = this.currentBackStackEntry?.destination?.route
    val destinationRoute = T::class.qualifiedName

    if (currentRoute == destinationRoute) return
    this.popBackStack(
        this.currentDestination?.id ?: this.graph.startDestinationId,
        inclusive = true
    )
    this.navigate(destination) {
        launchSingleTop = true
    }
}
