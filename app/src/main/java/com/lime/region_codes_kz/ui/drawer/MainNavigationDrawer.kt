package com.lime.region_codes_kz.ui.drawer

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import com.lime.region_codes_kz.R
import com.lime.region_codes_kz.ui.navigation.RegionCodesNavHost
import com.lime.region_codes_kz.ui.navigation.navigateSingleTop
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainNavigationDrawer(navController: NavHostController) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        val drawerItems = listOf(
            DrawerItem.NewNumbers,
            DrawerItem.OldNumbers,
            DrawerItem.DiplomaticNumbers
        )

        val drawerState = rememberDrawerState(DrawerValue.Closed)
        val scope = rememberCoroutineScope()

        ModalNavigationDrawer(drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = if (isSystemInDarkTheme()) {
                    Color(red = 28, green = 27, blue = 31)
                } else {
                    Color.White
                }
            ) {
                DrawerContent(items = drawerItems, onItemClicked = { destination ->
                    navController.navigateSingleTop(destination)
                    scope.launch { drawerState.close() }
                })
            }
        }, drawerState = drawerState) {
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
                        modifier = Modifier.fillMaxWidth(),
                        navigationIcon = {
                            IconButton(onClick = {
                                if (drawerState.isClosed) {
                                    scope.launch { drawerState.open() }
                                } else {
                                    scope.launch { drawerState.close() }
                                }
                            }) {
                                val iconResource = if (drawerState.isClosed)
                                    R.drawable.ic_menu_24dp
                                else
                                    R.drawable.ic_close_24dp
                                Icon(
                                    painter = painterResource(iconResource),
                                    contentDescription = "Menu Button"
                                )
                            }
                        }
                    )
                }
            ) {
                RegionCodesNavHost(
                    modifier = Modifier.padding(it),
                    navController = navController
                )
            }
        }
    }
}