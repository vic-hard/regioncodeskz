package com.lime.region_codes_kz.ui.plates

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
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
fun DiplomaticLicensePlatesLayoutPreview() {
    DiplomaticLicensePlatesLayout(Modifier, "001")
}

@Composable
fun DiplomaticLicensePlatesLayout(
    modifier: Modifier,
    text: String
) {
    Row(
        modifier = Modifier
            .height(110.dp)
            .fillMaxWidth()
            .background(color = Color.Red)
            .border(shape = RectangleShape, width = 2.dp, color = Color.Black)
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
                style = TextStyle(color = Color.White, fontSize = dpToSp(dp = 50.dp))
            )
        }
        Text(
            text = "D",
            textAlign = TextAlign.Center,
            style = TextStyle(color = Color.White, fontSize = dpToSp(dp = 50.dp))
        )
        Text(
            modifier = Modifier
                .width(100.dp)
                .padding(horizontal = 4.dp),
            text = text,
            textAlign = TextAlign.Center,
            style = TextStyle(color = Color.White, fontSize = dpToSp(dp = 50.dp))
        )
        Text(
            text = "358",
            textAlign = TextAlign.Center,
            style = TextStyle(color = Color.White, fontSize = dpToSp(dp = 65.dp))
        )
    }
}
