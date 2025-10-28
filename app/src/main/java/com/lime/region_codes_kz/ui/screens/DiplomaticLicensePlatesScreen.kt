package com.lime.region_codes_kz.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.lime.region_codes_kz.R
import com.lime.region_codes_kz.ui.dpToSp
import com.lime.region_codes_kz.ui.model.KeyType
import com.lime.region_codes_kz.ui.model.ModernLicensePlatesState
import com.lime.region_codes_kz.ui.plates.DiplomaticLicensePlatesLayout
import com.lime.region_codes_kz.ui.plates.keyboard.KeyboardItem

@Composable
fun DiplomaticLicensePlatesScreen(
    state: ModernLicensePlatesState,
    onKeyboardItemClick: (text: String, keyType: KeyType) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 4.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(modifier = Modifier
            .weight(1.3f)
            .align(Alignment.CenterHorizontally)) {
            Text(
                modifier = Modifier
                    .wrapContentWidth()
                    .padding(bottom = 16.dp)
                    .align(Alignment.CenterHorizontally),
                text = stringResource(id = R.string.diplomatic_numbers_title),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.headlineMedium.copy(fontSize = dpToSp(dp = 26.dp))
            )
            DiplomaticLicensePlatesLayout(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.CenterHorizontally),
                text = state.selectedSymbols.joinToString(separator = "")
            )
            if (state.selectedSymbols.isEmpty()) {
                Text(
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .padding(top = 16.dp),
                    text = stringResource(id = R.string.diplomatic_numbers_hint),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            Text(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(top = 16.dp),
                text = state.regionString,
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleLarge
            )
        }

        Column(modifier = Modifier.weight(1f)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                KeyboardItem("1", KeyType.Number, onKeyboardItemClick)
                KeyboardItem("2", KeyType.Number, onKeyboardItemClick)
                KeyboardItem("3", KeyType.Number, onKeyboardItemClick)
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                KeyboardItem("4", KeyType.Number, onKeyboardItemClick)
                KeyboardItem("5", KeyType.Number, onKeyboardItemClick)
                KeyboardItem("6", KeyType.Number, onKeyboardItemClick)
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                KeyboardItem("7", KeyType.Number, onKeyboardItemClick)
                KeyboardItem("8", KeyType.Number, onKeyboardItemClick)
                KeyboardItem("9", KeyType.Number, onKeyboardItemClick)
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 8.dp, top = 8.dp, end = 8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                KeyboardItem("0", KeyType.Number, onKeyboardItemClick)

                KeyboardItem("C", KeyType.Delete, onKeyboardItemClick)
            }
        }
    }
}

@Composable
@Preview
fun DiplomaticLicensePlatesScreenPreview() {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.DarkGray)
    ) {
        DiplomaticLicensePlatesScreen(
            ModernLicensePlatesState(
                listOf("0", "0", "1"),
                stringResource(id = R.string.united_states)
            )
        ) { _, _ -> }
    }
}
