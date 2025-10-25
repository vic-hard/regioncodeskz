package com.lime.region_codes_kz.ui.plates

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.lime.region_codes_kz.ui.dpToSp

@Composable
@Preview
fun OldLicensePlatesLayoutPreview() {
    OldLicensePlatesLayout(Modifier, "A")
}

@Composable
fun OldLicensePlatesLayout(
    modifier: Modifier = Modifier,
    text: String
) {
    Row(
        modifier = Modifier
            .height(85.dp)
            .fillMaxWidth()
            .background(color = Color.White)
            .border(shape = RectangleShape, width = 5.dp, color = Color.Black)
            .then(modifier),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            modifier = Modifier
                .wrapContentSize()
                .padding(start = 20.dp),
            text = text,
            textAlign = TextAlign.Center,
            style = TextStyle(color = Color.Black, fontSize = dpToSp(dp = 70.dp))
        )
        Spacer(modifier = Modifier.weight(1f))
        Text(
            modifier = Modifier
                .wrapContentSize()
                .padding(end = 20.dp),
            text = "152 PBA",
            textAlign = TextAlign.Center,
            style = TextStyle(color = Color.Black, fontSize = dpToSp(dp = 70.dp))
        )
    }
}
