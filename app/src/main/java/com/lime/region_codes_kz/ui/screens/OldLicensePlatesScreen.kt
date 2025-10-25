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
import com.lime.region_codes_kz.ui.model.KeyType
import com.lime.region_codes_kz.ui.model.OldLicensePlatesState
import com.lime.region_codes_kz.ui.plates.OldLicensePlatesLayout
import com.lime.region_codes_kz.ui.plates.keyboard.KeyboardItem

@Composable
@Preview
fun OldLicensePlatesScreenPreview() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.DarkGray)
    ) {
        OldLicensePlatesScreen(
            state = OldLicensePlatesState(
                "K",
                stringResource(R.string.old_karagandy_jezkazgan_region)
            ),
            onKeyboardItemClick = { _, _ -> }
        )
    }
}

@Composable
fun OldLicensePlatesScreen(
    state: OldLicensePlatesState,
    onKeyboardItemClick: (text: String, keyType: KeyType) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(modifier = Modifier
            .weight(1f)
            .align(Alignment.CenterHorizontally)) {
            Text(
                modifier = Modifier
                    .wrapContentWidth()
                    .align(Alignment.CenterHorizontally)
                    .padding(bottom = 18.dp),
                text = stringResource(id = R.string.old_license_plates_title),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.headlineLarge
            )

            OldLicensePlatesLayout(text = state.selectedSymbol)

            if (state.selectedSymbol.isEmpty()) {
                Text(
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .padding(top = 16.dp),
                    text = stringResource(id = R.string.enter_first_letter),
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

        Column(modifier = Modifier.weight(1.2f)) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                KeyboardItem("A", KeyType.Letter, onKeyboardItemClick, 70.dp)
                KeyboardItem("B", KeyType.Letter, onKeyboardItemClick,  70.dp)
                KeyboardItem("C", KeyType.Letter, onKeyboardItemClick, 70.dp)
                KeyboardItem("D", KeyType.Letter, onKeyboardItemClick,  70.dp)
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                KeyboardItem("E", KeyType.Letter, onKeyboardItemClick, 70.dp)
                KeyboardItem("F", KeyType.Letter, onKeyboardItemClick, 70.dp)
                KeyboardItem("H", KeyType.Letter, onKeyboardItemClick, 70.dp)
                KeyboardItem("K", KeyType.Letter, onKeyboardItemClick, 70.dp)
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                KeyboardItem("L", KeyType.Letter, onKeyboardItemClick, 70.dp)
                KeyboardItem("M", KeyType.Letter, onKeyboardItemClick, 70.dp)
                KeyboardItem("N", KeyType.Letter, onKeyboardItemClick, 70.dp)
                KeyboardItem("O", KeyType.Letter, onKeyboardItemClick, 70.dp)
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                KeyboardItem("P", KeyType.Letter, onKeyboardItemClick, 70.dp)
                KeyboardItem("R", KeyType.Letter, onKeyboardItemClick, 70.dp)
                KeyboardItem("S", KeyType.Letter, onKeyboardItemClick, 70.dp)
                KeyboardItem("T", KeyType.Letter, onKeyboardItemClick, 70.dp)
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                KeyboardItem("U", KeyType.Letter, onKeyboardItemClick, 70.dp)
                KeyboardItem("V", KeyType.Letter, onKeyboardItemClick, 70.dp)
                KeyboardItem("W", KeyType.Letter, onKeyboardItemClick, 70.dp)
                KeyboardItem("X", KeyType.Letter, onKeyboardItemClick, 70.dp)
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 8.dp, top = 8.dp, end = 8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                KeyboardItem("Z", KeyType.Number, onKeyboardItemClick)

                KeyboardItem("C", KeyType.Delete, onKeyboardItemClick)
            }
        }
    }
}
