package com.example.composebasics

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Preview(showBackground = true)
@Composable
fun QuadrantLayout(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize()
    ) {
        Row(
            modifier = Modifier.weight(1f)
        ) {
            QuadrantItem(
                titleResId = R.string.quadrant_text_composable_title,
                descriptionResId = R.string.quadrant_text_composable_description,
                backgroundColor = Color(0xFFEADDFF),
                modifier = Modifier.weight(1f)
            )

            QuadrantItem(
                titleResId = R.string.quadrant_image_composable_title,
                descriptionResId = R.string.quadrant_image_composable_description,
                backgroundColor = Color(0xFFD0BCFF),
                modifier = Modifier.weight(1f)
            )
        }

        Row(
            modifier = Modifier.weight(1f)
        ) {
            QuadrantItem(
                titleResId = R.string.quadrant_row_composable_title,
                descriptionResId = R.string.quadrant_row_composable_description,
                backgroundColor = Color(0xFFB69DF8),
                modifier = Modifier.weight(1f)
            )

            QuadrantItem(
                titleResId = R.string.quadrant_column_composable_title,
                descriptionResId = R.string.quadrant_column_composable_description,
                backgroundColor = Color(0xFFF6EDFF),
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun QuadrantItem(
    @StringRes titleResId: Int,
    @StringRes descriptionResId: Int,
    backgroundColor: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(backgroundColor)
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(titleResId),
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(
                bottom = 16.dp
            )
        )

        Text(
            text = stringResource(descriptionResId),
            textAlign = TextAlign.Justify
        )
    }
}