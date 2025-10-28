package com.lime.region_codes_kz.ui.drawer

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.lime.region_codes_kz.ui.navigation.destinations.Destination

@Composable
fun DrawerContent(
    items: List<DrawerItem<out Destination>>,
    onItemClicked: (Destination) -> Unit
) {
    Spacer(modifier = Modifier.height(22.dp))
    items.forEach { item ->
        DrawerItemComposable(
            item = item,
            onItemClicked = { destination ->
                onItemClicked(destination)
            }
        )
    }
}
