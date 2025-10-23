package com.lime.region_codes_kz.ui.plates

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.lime.region_codes_kz.R
import com.lime.region_codes_kz.ui.dpToSp

@Composable
@Preview
fun ModernLicensePlatesLayoutPreview() {
    ModernLicensePlatesLayout(Modifier, "02")
}

@Composable
fun ModernLicensePlatesLayout(
    modifier: Modifier,
    text: String
) {
    Row(
        modifier = Modifier
            .height(140.dp)
            .width(270.dp)
            .background(color = Color.White)
            .border(shape = RectangleShape, width = 10.dp, color = Color.Black)
            .then(modifier),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier
            .wrapContentSize()
            .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(10.dp))
            Image(
                modifier = Modifier
                    .height(35.dp)
                    .width(75.dp),
                painter = painterResource(id = R.drawable.flag_kazakhstan),
                contentDescription = "flag of Kazakhstan"
            )
            Text(
                text = stringResource(id = R.string.kz),
                style = TextStyle(color = Color.Black, fontSize = dpToSp(dp = 50.dp))
            )
        }
        VerticalDivider(thickness = 3.dp, color = Color.Black)
        Text(
            modifier = Modifier
                .wrapContentSize()
                .padding(start = 8.dp, end = 15.dp),
            text = text,
            textAlign = TextAlign.Center,
            style = TextStyle(color = Color.Black, fontSize = dpToSp(dp = 120.dp))
        )
    }
}
