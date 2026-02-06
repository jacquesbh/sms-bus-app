package com.smsbusapp.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.smsbusapp.R
import com.smsbusapp.domain.BusDestination
import com.smsbusapp.domain.BusLine
import com.smsbusapp.domain.SmsConfig
import com.smsbusapp.ui.components.LanguageMenu
import com.smsbusapp.ui.components.PermissionCard
import com.smsbusapp.ui.components.TicketInbox
import com.smsbusapp.ui.components.TicketSheet
import com.smsbusapp.ui.components.TicketViewerDialog
import com.smsbusapp.ui.components.parseColor
import com.smsbusapp.ui.theme.Chalk
import com.smsbusapp.ui.theme.Fog
import com.smsbusapp.ui.theme.Mist
import com.smsbusapp.ui.theme.MorningSky
import com.smsbusapp.ui.theme.SoftInk
import com.smsbusapp.ui.theme.SunGold
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    uiState: MainUiState,
    hasSmsPermission: Boolean,
    onRequestPermissions: () -> Unit,
    onToggleFavorite: (String) -> Unit,
    onSendTickets: (String, Int) -> Unit,
    onRemoveTicket: (String) -> Unit,
    launchBusNumber: String?,
    onLaunchHandled: () -> Unit
) {
    var selectedLine by remember { mutableStateOf<BusLine?>(null) }
    var selectedDestination by remember { mutableStateOf<BusDestination?>(null) }
    var quantity by remember { mutableIntStateOf(1) }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val favorites = uiState.busLines.filter { it.isFavorite }
    val others = uiState.busLines.filter { !it.isFavorite }
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var ticketPreviewIndex by remember { mutableStateOf<Int?>(null) }
    var screen by remember { mutableStateOf<AppScreen>(AppScreen.Home) }
    val isHome = screen is AppScreen.Home

    LaunchedEffect(launchBusNumber, uiState.busLines) {
        val target = launchBusNumber
        if (target.isNullOrBlank()) return@LaunchedEffect
        val line = uiState.busLines.firstOrNull { it.line.number == target }?.line
        if (line != null) {
            screen = AppScreen.Home
            selectedLine = line
            selectedDestination = line.destinations.firstOrNull()
            quantity = 1
        }
        onLaunchHandled()
    }
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text(
                    text = stringResource(R.string.menu_title),
                    modifier = Modifier.padding(20.dp),
                    style = MaterialTheme.typography.titleLarge,
                    color = SoftInk
                )
                NavigationDrawerItem(
                    label = { Text(stringResource(R.string.menu_legal)) },
                    selected = false,
                    onClick = {
                        screen = AppScreen.Info(InfoPageType.LEGAL)
                        scope.launch { drawerState.close() }
                    },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
                NavigationDrawerItem(
                    label = { Text(stringResource(R.string.menu_privacy)) },
                    selected = false,
                    onClick = {
                        screen = AppScreen.Info(InfoPageType.PRIVACY)
                        scope.launch { drawerState.close() }
                    },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
                NavigationDrawerItem(
                    label = { Text(stringResource(R.string.menu_about)) },
                    selected = false,
                    onClick = {
                        screen = AppScreen.Info(InfoPageType.ABOUT)
                        scope.launch { drawerState.close() }
                    },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
                NavigationDrawerItem(
                    label = { Text(stringResource(R.string.menu_faq)) },
                    selected = false,
                    onClick = {
                        screen = AppScreen.Info(InfoPageType.FAQ)
                        scope.launch { drawerState.close() }
                    },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
            }
        }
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
            Scaffold(
                containerColor = Color.Transparent,
                topBar = {
                    TopAppBar(
                        title = {
                            val title = when (val current = screen) {
                                is AppScreen.Home -> stringResource(R.string.app_name)
                                is AppScreen.Info -> when (current.page) {
                                    InfoPageType.LEGAL -> stringResource(R.string.menu_legal)
                                    InfoPageType.PRIVACY -> stringResource(R.string.menu_privacy)
                                    InfoPageType.ABOUT -> stringResource(R.string.menu_about)
                                    InfoPageType.FAQ -> stringResource(R.string.menu_faq)
                                }
                            }
                            Text(title)
                        },
                        navigationIcon = {
                            if (isHome) {
                                IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                    Icon(
                                        imageVector = Icons.Filled.Menu,
                                        contentDescription = stringResource(R.string.menu_title)
                                    )
                                }
                            } else {
                                IconButton(onClick = { screen = AppScreen.Home }) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                        contentDescription = stringResource(R.string.nav_back)
                                    )
                                }
                            }
                        },
                        actions = {
                            LanguageMenu()
                        }
                    )
                }
            ) { padding ->
                if (isHome) {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(padding),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        item {
                            HeaderSection()
                        }

                        item {
                            AnimatedVisibility(
                                visible = !hasSmsPermission,
                                enter = androidx.compose.animation.fadeIn(tween(300))
                            ) {
                                PermissionCard(onRequestPermissions = onRequestPermissions)
                            }
                        }

                        if (uiState.error != null) {
                            item {
                                ErrorBanner(error = uiState.error)
                            }
                        }

                        item {
                            TicketInbox(
                                tickets = uiState.tickets,
                                onTicketSelected = { index -> ticketPreviewIndex = index },
                                onTicketRemoved = { ticket -> onRemoveTicket(ticket.id) }
                            )
                        }

                        if (favorites.isNotEmpty()) {
                            item {
                                SectionTitle(title = stringResource(R.string.section_favorites))
                            }
                            items(favorites) { line ->
                                BusLineCard(
                                    line = line.line,
                                    onSelect = {
                                        selectedLine = line.line
                                        selectedDestination = line.line.destinations.firstOrNull()
                                        quantity = 1
                                    }
                                )
                            }
                        }

                        item {
                            SectionTitle(title = stringResource(R.string.section_all_buses))
                        }
                        items(others) { line ->
                            BusLineCard(
                                line = line.line,
                                onSelect = {
                                    selectedLine = line.line
                                    selectedDestination = line.line.destinations.firstOrNull()
                                    quantity = 1
                                }
                            )
                        }

                        item { Spacer(modifier = Modifier.height(32.dp)) }
                    }
                } else {
                    InfoScreen(
                        page = (screen as AppScreen.Info).page,
                        contentPadding = padding
                    )
                }
            }

            if (selectedLine != null) {
                ModalBottomSheet(
                    onDismissRequest = {
                        selectedLine = null
                        selectedDestination = null
                    },
                    sheetState = sheetState
                ) {
                    TicketSheet(
                        line = selectedLine,
                        isFavorite = selectedLine?.number?.let { uiState.favorites.contains(it) } ?: false,
                        onToggleFavorite = {
                            selectedLine?.number?.let { onToggleFavorite(it) }
                        },
                        selectedDestination = selectedDestination,
                        quantity = quantity,
                        onDestinationSelected = { selectedDestination = it },
                        onQuantityChange = { quantity = it },
                        onSend = {
                            val lineNumber = selectedLine?.number ?: return@TicketSheet
                            if (hasSmsPermission) {
                                onSendTickets(lineNumber, quantity)
                                selectedLine = null
                                selectedDestination = null
                            }
                        },
                        hasPermission = hasSmsPermission
                    )
                }
            }
        }
    }

    if (ticketPreviewIndex != null) {
        TicketViewerDialog(
            tickets = uiState.tickets,
            startIndex = ticketPreviewIndex ?: 0,
            onClose = { ticketPreviewIndex = null }
        )
    }
}

@Composable
private fun HeaderSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = stringResource(R.string.home_intro, SmsConfig.shortCode),
            style = MaterialTheme.typography.bodyLarge,
            color = SoftInk
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            InfoPill(label = stringResource(R.string.pill_sms_paid))
            InfoPill(label = stringResource(R.string.pill_no_account))
            InfoPill(label = stringResource(R.string.pill_fast))
        }
    }
}

@Composable
private fun InfoPill(label: String) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(SunGold.copy(alpha = 0.25f))
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = SoftInk
        )
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(
        text = title,
        modifier = Modifier.padding(horizontal = 20.dp),
        style = MaterialTheme.typography.titleLarge,
        color = SoftInk
    )
}

@Composable
private fun BusLineCard(
    line: BusLine,
    onSelect: () -> Unit
) {
    val lineColor = parseColor(line.colorHex)
    val destinationA = line.destinations.getOrNull(0)?.name.orEmpty()
    val destinationB = line.destinations.getOrNull(1)?.name.orEmpty()
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Chalk),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onSelect() }
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(width = 76.dp, height = 48.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(lineColor),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = line.number,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White
                )
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = destinationA,
                    style = MaterialTheme.typography.bodyMedium,
                    color = SoftInk,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (destinationB.isNotBlank()) {
                    Text(
                        text = destinationB,
                        style = MaterialTheme.typography.bodyMedium,
                        color = SoftInk.copy(alpha = 0.7f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun ErrorBanner(error: UiError) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFE6E6))
    ) {
        Text(
            text = when (error) {
                UiError.SmsSendFailed -> stringResource(R.string.error_sms_send)
            },
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xFFB00020)
        )
    }
}
