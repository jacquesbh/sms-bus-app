package com.smsbusapp.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.smsbusapp.R
import com.smsbusapp.ui.theme.SoftInk

@Composable
fun InfoScreen(
    page: InfoPageType,
    contentPadding: PaddingValues
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding)
            .padding(horizontal = 20.dp, vertical = 16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        when (page) {
            InfoPageType.LEGAL -> SimpleInfoBlock(
                title = stringResource(R.string.info_legal_title),
                body = stringResource(R.string.info_legal_body)
            )
            InfoPageType.PRIVACY -> SimpleInfoBlock(
                title = stringResource(R.string.info_privacy_title),
                body = stringResource(R.string.info_privacy_body)
            )
            InfoPageType.ABOUT -> SimpleInfoBlock(
                title = stringResource(R.string.info_about_title),
                body = stringResource(R.string.info_about_body)
            )
            InfoPageType.FAQ -> FaqContent()
        }
    }
}

@Composable
private fun SimpleInfoBlock(title: String, body: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleLarge,
        color = SoftInk
    )
    Text(
        text = body,
        style = MaterialTheme.typography.bodyLarge,
        color = SoftInk
    )
}

@Composable
private fun FaqContent() {
    Text(
        text = stringResource(R.string.faq_title),
        style = MaterialTheme.typography.titleLarge,
        color = SoftInk
    )
    FaqItem(
        question = stringResource(R.string.faq_q1),
        answer = stringResource(R.string.faq_a1)
    )
    FaqItem(
        question = stringResource(R.string.faq_q2),
        answer = stringResource(R.string.faq_a2)
    )
    FaqItem(
        question = stringResource(R.string.faq_q3),
        answer = stringResource(R.string.faq_a3)
    )
    FaqItem(
        question = stringResource(R.string.faq_q4),
        answer = stringResource(R.string.faq_a4)
    )
    FaqItem(
        question = stringResource(R.string.faq_q5),
        answer = stringResource(R.string.faq_a5)
    )
    FaqItem(
        question = stringResource(R.string.faq_q6),
        answer = stringResource(R.string.faq_a6)
    )
}

@Composable
private fun FaqItem(question: String, answer: String) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text = question,
            style = MaterialTheme.typography.titleMedium,
            color = SoftInk
        )
        Text(
            text = answer,
            style = MaterialTheme.typography.bodyMedium,
            color = SoftInk.copy(alpha = 0.8f)
        )
    }
}
