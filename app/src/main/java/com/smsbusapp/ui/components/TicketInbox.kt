package com.smsbusapp.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.smsbusapp.domain.TicketMessage
import com.smsbusapp.R
import com.smsbusapp.ui.theme.MorningSky
import com.smsbusapp.ui.theme.SoftInk
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.abs
import kotlin.math.roundToInt
import kotlinx.coroutines.launch

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun TicketInbox(
    tickets: List<TicketMessage>,
    onTicketSelected: (Int) -> Unit,
    onTicketRemoved: (TicketMessage) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = androidx.compose.ui.res.stringResource(R.string.tickets_title),
            style = MaterialTheme.typography.titleLarge,
            color = SoftInk
        )
        if (tickets.isEmpty()) {
            Text(
                text = androidx.compose.ui.res.stringResource(R.string.tickets_empty),
                style = MaterialTheme.typography.bodyMedium,
                color = SoftInk.copy(alpha = 0.7f)
            )
        } else {
            val pagerState = rememberPagerState(pageCount = { tickets.size })
            HorizontalPager(
                state = pagerState,
                pageSize = PageSize.Fixed(240.dp),
                contentPadding = PaddingValues(horizontal = 6.dp),
                pageSpacing = 12.dp
            ) { page ->
                TicketCard(
                    ticket = tickets[page],
                    onClick = { onTicketSelected(page) },
                    onRemove = { onTicketRemoved(tickets[page]) }
                )
            }
            Text(
                text = androidx.compose.ui.res.stringResource(R.string.tickets_swipe_hint),
                style = MaterialTheme.typography.labelLarge,
                color = SoftInk.copy(alpha = 0.6f)
            )
            Text(
                text = androidx.compose.ui.res.stringResource(R.string.tickets_remove_hint),
                style = MaterialTheme.typography.labelLarge,
                color = SoftInk.copy(alpha = 0.6f)
            )
        }
    }
}

@Composable
private fun TicketCard(
    ticket: TicketMessage,
    onClick: () -> Unit,
    onRemove: () -> Unit
) {
    val formatter = remember { SimpleDateFormat("HH:mm - dd/MM", Locale.FRANCE) }
    val time = formatter.format(Date(ticket.receivedAt))
    val busNumber = extractBusNumber(ticket.body)
    val scope = rememberCoroutineScope()
    val offsetY = remember { Animatable(0f) }
    var isDragging by remember { mutableStateOf(false) }
    val maxSwipe = -160f
    val threshold = -120f
    val deleteAlpha = (abs(offsetY.value) / abs(maxSwipe)).coerceIn(0f, 1f)

    Box(
        modifier = Modifier
            .size(width = 240.dp, height = 160.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(Color(0xFFFFDCDC))
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 12.dp),
            contentAlignment = Alignment.TopCenter
        ) {
            Icon(
                imageVector = Icons.Filled.Delete,
                contentDescription = "Supprimer",
                tint = Color(0xFFB00020).copy(alpha = deleteAlpha)
            )
        }
        Card(
            modifier = Modifier
                .fillMaxSize()
                .offset { IntOffset(0, offsetY.value.roundToInt()) }
                .pointerInput(Unit) {
                    detectVerticalDragGestures(
                        onDragStart = { isDragging = true },
                        onDragEnd = {
                            isDragging = false
                            if (offsetY.value <= threshold) {
                                onRemove()
                                scope.launch { offsetY.snapTo(0f) }
                            } else {
                                scope.launch {
                                    offsetY.animateTo(0f, tween(200))
                                }
                            }
                        },
                        onDragCancel = {
                            isDragging = false
                            scope.launch { offsetY.animateTo(0f, tween(200)) }
                        },
                        onVerticalDrag = { _, dragAmount ->
                            val newOffset = (offsetY.value + dragAmount).coerceIn(maxSwipe, 0f)
                            scope.launch { offsetY.snapTo(newOffset) }
                        }
                    )
                }
                .clickable {
                    if (!isDragging && offsetY.value == 0f) {
                        onClick()
                    }
                },
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F8FF)),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = if (busNumber != null) {
                        androidx.compose.ui.res.stringResource(R.string.ticket_bus_label, busNumber)
                    } else {
                        androidx.compose.ui.res.stringResource(R.string.ticket_sms_fallback)
                    },
                    style = MaterialTheme.typography.titleMedium,
                    color = MorningSky
                )
                Text(
                    text = time,
                    style = MaterialTheme.typography.bodyMedium,
                    color = SoftInk.copy(alpha = 0.7f)
                )
            }
        }
    }
}
