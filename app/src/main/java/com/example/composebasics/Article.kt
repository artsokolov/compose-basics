package com.example.composebasics

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true)
@Composable
fun ArticleLayout(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
    ) {
        ArticleTopBar()
        ArticleTitle()
        ArticleContent()
    }
}

@Composable
fun ArticleTopBar(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxWidth()
    ) {
        Image(
            painter = painterResource(R.drawable.bg_compose_background),
            contentDescription = null,
            contentScale = ContentScale.FillWidth
        )
    }
}

@Composable
fun ArticleTitle(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.padding(16.dp)
    ) {
        Text(
            text = stringResource(R.string.article_title),
            fontSize = 24.sp
        )
    }
}

@Composable
fun ArticleContent(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.padding(
            start = 16.dp,
            end = 16.dp
        )
    ) {
        Text(
            text = stringResource(R.string.article_paragraph_one),
            textAlign = TextAlign.Justify
        )

        Text(
            text = stringResource(R.string.article_paragraph_two),
            textAlign = TextAlign.Justify,
            modifier = Modifier.padding(
                top = 16.dp,
                bottom = 16.dp
            )
        )
    }
}