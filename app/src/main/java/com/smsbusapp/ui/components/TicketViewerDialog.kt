package com.smsbusapp.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.foundation.layout.offset
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.res.stringResource
import com.smsbusapp.R
import com.smsbusapp.domain.TicketMessage
import com.smsbusapp.ui.theme.Chalk
import com.smsbusapp.ui.theme.Fog
import com.smsbusapp.ui.theme.Mist
import com.smsbusapp.ui.theme.MorningSky
import com.smsbusapp.ui.theme.SoftInk
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.PI
import kotlin.math.sin

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun TicketViewerDialog(
    tickets: List<TicketMessage>,
    startIndex: Int,
    onClose: () -> Unit
) {
    if (tickets.isEmpty()) return

    Dialog(
        onDismissRequest = onClose,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(Mist, Fog, Chalk)
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                Text(
                    text = stringResource(R.string.ticket_viewer_title),
                    style = MaterialTheme.typography.titleLarge,
                    color = SoftInk
                )
                    IconButton(onClick = onClose) {
                        Icon(
                            imageVector = Icons.Filled.Close,
                            contentDescription = "Fermer",
                            tint = SoftInk
                        )
                    }
                }

                val pagerState = rememberPagerState(
                    initialPage = startIndex,
                    pageCount = { tickets.size }
                )

                HorizontalPager(
                    state = pagerState,
                    pageSize = PageSize.Fixed(320.dp),
                    contentPadding = PaddingValues(horizontal = 24.dp),
                    pageSpacing = 16.dp
                ) { page ->
                    TicketLargeCard(ticket = tickets[page])
                }
            }
        }
    }
}

@Composable
private fun TicketLargeCard(ticket: TicketMessage) {
    val formatter = remember { SimpleDateFormat("HH:mm - dd/MM", Locale.FRANCE) }
    val time = formatter.format(Date(ticket.receivedAt))
    val busNumber = extractBusNumber(ticket.body)
    val transition = rememberInfiniteTransition(label = "ticket-number")
    val wiggle = transition.animateFloat(
        initialValue = -3f,
        targetValue = 3f,
        animationSpec = infiniteRepeatable(
            animation = tween(1600, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "wiggle"
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(440.dp),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.5f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
            Text(
                text = if (busNumber != null) {
                    stringResource(R.string.ticket_bus_label, busNumber)
                } else {
                    stringResource(R.string.ticket_sms_fallback)
                },
                style = MaterialTheme.typography.titleLarge,
                color = MorningSky,
                modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(MorningSky.copy(alpha = 0.12f))
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                )
                Text(
                    text = time,
                    style = MaterialTheme.typography.labelLarge,
                    color = SoftInk.copy(alpha = 0.6f)
                )
            }

            Text(
                text = ticket.sender,
                style = MaterialTheme.typography.bodyMedium,
                color = SoftInk.copy(alpha = 0.7f)
            )

            Text(
                text = ticket.body,
                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                color = SoftInk,
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
            )

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
            Text(
                text = stringResource(R.string.ticket_present_hint),
                style = MaterialTheme.typography.labelLarge,
                color = SoftInk.copy(alpha = 0.6f)
            )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "●",
                    style = MaterialTheme.typography.labelLarge,
                    color = MorningSky,
                    modifier = Modifier.offset(x = wiggle.value.dp)
                )
            }

            TicketWave(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(28.dp)
                    .clip(RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)),
                color = MorningSky.copy(alpha = 0.25f)
            )
        }
    }
}

@Composable
private fun TicketWave(
    modifier: Modifier,
    color: Color
) {
    val transition = rememberInfiniteTransition(label = "ticket-wave")
    val phase = transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2200, easing = LinearEasing)
        ),
        label = "phase"
    )

    Canvas(modifier = modifier) {
        val width = size.width
        val height = size.height
        val amplitude = height * 0.35f
        val centerY = height * 0.5f
        val steps = 24
        val path = Path()

        path.moveTo(0f, centerY)
        for (i in 0..steps) {
            val x = width * i / steps
            val progress = i.toFloat() / steps
            val y = centerY + sin((progress + phase.value) * (2f * PI.toFloat())) * amplitude
            path.lineTo(x, y)
        }
        path.lineTo(width, height)
        path.lineTo(0f, height)
        path.close()

        drawPath(path = path, color = color)
    }
}
