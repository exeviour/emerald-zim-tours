package com.example.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.automirrored.outlined.Chat
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.GraphicEq
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.R
import com.example.ui.components.NowPlayingMiniBar
import com.example.ui.components.VideoTourBottomSheet
import com.example.ui.screens.AboutGuideScreen
import com.example.ui.screens.DestinationDetailScreen
import com.example.ui.screens.ExploreScreen
import com.example.ui.screens.InquiryScreen
import com.example.ui.screens.MediaScreen
import com.example.ui.theme.WhatsAppEmerald
import com.example.util.InquiryHelper
import kotlinx.coroutines.launch

private data class NavItemSpec(
    val tab: AppTab,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String,
)

private val navItems = listOf(
    NavItemSpec(
        tab = AppTab.EXPLORE,
        labelRes = R.string.nav_explore,
        selectedIcon = Icons.Filled.Explore,
        unselectedIcon = Icons.Outlined.Explore,
        testTag = "nav_tab_explore",
    ),
    NavItemSpec(
        tab = AppTab.MEDIA,
        labelRes = R.string.nav_media,
        selectedIcon = Icons.Filled.GraphicEq,
        unselectedIcon = Icons.Outlined.GraphicEq,
        testTag = "nav_tab_media",
    ),
    NavItemSpec(
        tab = AppTab.GUIDE,
        labelRes = R.string.nav_guide,
        selectedIcon = Icons.Filled.Person,
        unselectedIcon = Icons.Outlined.Person,
        testTag = "nav_tab_guide",
    ),
    NavItemSpec(
        tab = AppTab.INQUIRE,
        labelRes = R.string.nav_inquire,
        selectedIcon = Icons.AutoMirrored.Filled.Chat,
        unselectedIcon = Icons.AutoMirrored.Outlined.Chat,
        testTag = "nav_tab_inquire",
    ),
)

@Composable
fun SavannaApp(
    viewModel: SafariViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val audioState by viewModel.audioState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    fun showMessage(msg: String) {
        scope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(msg, duration = SnackbarDuration.Short)
        }
    }

    fun launchWhatsAppInquiry() {
        if (!viewModel.validateInquiry()) return
        val draft = uiState.inquiryDraft
        val plainText = InquiryHelper.buildPlainMessage(
            name = draft.name,
            interest = draft.interest,
            datesAndGroup = draft.datesAndGroup,
            message = draft.message,
            selectedPlaces = draft.attachedPlaces,
        )
        InquiryHelper.copyToClipboard(context, "Emerald-Zw-Tours Inquiry", plainText)
        val url = InquiryHelper.buildWhatsAppUrl(plainText)
        val opened = InquiryHelper.openExternalUrl(context, url)
        if (!opened) {
            showMessage("Inquiry copied! Paste into WhatsApp to send.")
        } else {
            showMessage(context.getString(R.string.whatsapp_fallback_message))
        }
    }

    fun launchQuickWhatsAppChat() {
        val url = InquiryHelper.buildQuickChatUrl()
        val opened = InquiryHelper.openExternalUrl(context, url)
        if (!opened) {
            InquiryHelper.copyToClipboard(context, "WhatsApp Number", "+263776576655")
            showMessage("Copied +263 776 576 655 to clipboard.")
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        Box(modifier = Modifier.fillMaxSize()) {
            Row(modifier = Modifier.fillMaxSize()) {
                if (useRail && uiState.selectedDestination == null) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface,
                        contentColor = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier
                            .fillMaxHeight()
                            .windowInsetsPadding(WindowInsets.statusBars)
                            .windowInsetsPadding(WindowInsets.navigationBars),
                    ) {
                        Spacer(modifier = Modifier.height(16.dp))
                        navItems.forEach { spec ->
                            val selected = uiState.currentTab == spec.tab
                            NavigationRailItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(spec.tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) spec.selectedIcon else spec.unselectedIcon,
                                        contentDescription = stringResource(spec.labelRes),
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(spec.labelRes),
                                        style = MaterialTheme.typography.labelSmall,
                                    )
                                },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                ),
                                modifier = Modifier.testTag(spec.testTag),
                            )
                        }
                    }
                }

                Scaffold(
                    modifier = Modifier.weight(1f),
                    containerColor = MaterialTheme.colorScheme.background,
                    contentWindowInsets = WindowInsets.statusBars,
                    snackbarHost = { SnackbarHost(snackbarHostState) },
                    floatingActionButton = {
                        if (uiState.selectedDestination == null && uiState.currentTab != AppTab.INQUIRE) {
                            if (useRail) {
                                ExtendedFloatingActionButton(
                                    onClick = { launchQuickWhatsAppChat() },
                                    icon = {
                                        Icon(
                                            painter = painterResource(R.drawable.ic_whatsapp),
                                            contentDescription = null,
                                        )
                                    },
                                    text = { Text(stringResource(R.string.action_whatsapp)) },
                                    containerColor = WhatsAppEmerald,
                                    contentColor = Color.White,
                                    modifier = Modifier
                                        .windowInsetsPadding(WindowInsets.navigationBars)
                                        .testTag("whatsapp_fab"),
                                )
                            } else {
                                FloatingActionButton(
                                    onClick = { launchQuickWhatsAppChat() },
                                    containerColor = WhatsAppEmerald,
                                    contentColor = Color.White,
                                    modifier = Modifier.testTag("whatsapp_fab"),
                                ) {
                                    Icon(
                                        painter = painterResource(R.drawable.ic_whatsapp),
                                        contentDescription = stringResource(R.string.action_chat_whatsapp),
                                    )
                                }
                            }
                        }
                    },
                    bottomBar = {
                        if (uiState.selectedDestination == null) {
                            Column {
                                NowPlayingMiniBar(
                                    audioState = audioState,
                                    onTogglePlayPause = {
                                        audioState.activeRecording?.let { viewModel.toggleAudio(it) }
                                    },
                                    onStop = { viewModel.stopAudio() },
                                )
                                if (!useRail) {
                                    NavigationBar(
                                        containerColor = MaterialTheme.colorScheme.surface,
                                        tonalElevation = 3.dp,
                                        windowInsets = WindowInsets.navigationBars,
                                    ) {
                                        navItems.forEach { spec ->
                                            val selected = uiState.currentTab == spec.tab
                                            NavigationBarItem(
                                                selected = selected,
                                                onClick = { viewModel.selectTab(spec.tab) },
                                                icon = {
                                                    Icon(
                                                        imageVector = if (selected) spec.selectedIcon else spec.unselectedIcon,
                                                        contentDescription = stringResource(spec.labelRes),
                                                    )
                                                },
                                                label = {
                                                    Text(
                                                        text = stringResource(spec.labelRes),
                                                        style = MaterialTheme.typography.labelSmall,
                                                    )
                                                },
                                                colors = NavigationBarItemDefaults.colors(
                                                    selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                                ),
                                                modifier = Modifier.testTag(spec.testTag),
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    },
                ) { innerPadding ->
                    val screenPadding = PaddingValues(
                        bottom = if (audioState.activeRecording != null && !useRail) {
                            innerPadding.calculateBottomPadding()
                        } else {
                            innerPadding.calculateBottomPadding()
                        },
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(top = innerPadding.calculateTopPadding()),
                    ) {
                        AnimatedContent(
                            targetState = uiState.currentTab,
                            transitionSpec = { fadeIn() togetherWith fadeOut() },
                            label = "tab_content",
                        ) { tab ->
                            when (tab) {
                                AppTab.EXPLORE -> ExploreScreen(
                                    uiState = uiState,
                                    audioState = audioState,
                                    onSelectCategory = viewModel::selectCategory,
                                    onSearchQueryChange = viewModel::updateSearchQuery,
                                    onOpenDestination = viewModel::openDestination,
                                    onToggleBookmark = { id ->
                                        val added = viewModel.toggleBookmark(id)
                                        showMessage(
                                            if (added) "Saved to your trip shortlist" else "Removed from shortlist"
                                        )
                                    },
                                    onToggleAudio = { dest -> viewModel.toggleAudio(dest.audioRecording) },
                                    onOpenVideo = { dest -> viewModel.openFeaturedVideo(dest) },
                                    onPlanTourClick = { viewModel.selectTab(AppTab.INQUIRE) },
                                    onInquireShortlistClick = { viewModel.inquireAboutShortlist() },
                                    bottomContentPadding = screenPadding,
                                )

                                AppTab.MEDIA -> MediaScreen(
                                    audioState = audioState,
                                    onToggleAudio = viewModel::toggleAudio,
                                    onSeekAudio = viewModel::seekAudio,
                                    onOpenFeaturedVideo = { viewModel.openFeaturedVideo(null) },
                                    bottomContentPadding = screenPadding,
                                )

                                AppTab.GUIDE -> AboutGuideScreen(
                                    onPlanTripClick = { viewModel.selectTab(AppTab.INQUIRE) },
                                    onOpenSocialLink = { url ->
                                        val opened = InquiryHelper.openExternalUrl(context, url)
                                        if (!opened) {
                                            InquiryHelper.copyToClipboard(context, "Social link", url)
                                            showMessage("Link copied to clipboard.")
                                        }
                                    },
                                    bottomContentPadding = screenPadding,
                                )

                                AppTab.INQUIRE -> InquiryScreen(
                                    draft = uiState.inquiryDraft,
                                    onNameChange = viewModel::updateInquiryName,
                                    onInterestChange = viewModel::updateInquiryInterest,
                                    onDatesChange = viewModel::updateInquiryDates,
                                    onMessageChange = viewModel::updateInquiryMessage,
                                    onRemoveAttachedPlace = viewModel::removeAttachedPlace,
                                    onSendWhatsApp = { launchWhatsAppInquiry() },
                                    onCopyMessage = {
                                        if (!viewModel.validateInquiry()) return@InquiryScreen
                                        val draft = uiState.inquiryDraft
                                        val plain = InquiryHelper.buildPlainMessage(
                                            name = draft.name,
                                            interest = draft.interest,
                                            datesAndGroup = draft.datesAndGroup,
                                            message = draft.message,
                                            selectedPlaces = draft.attachedPlaces,
                                        )
                                        InquiryHelper.copyToClipboard(context, "Emerald-Zw-Tours Inquiry", plain)
                                        showMessage(context.getString(R.string.inquiry_copied))
                                    },
                                    bottomContentPadding = screenPadding,
                                )
                            }
                        }
                    }
                }
            }

            // Full-screen Destination Detail Overlay with slide transition
            AnimatedContent(
                targetState = uiState.selectedDestination,
                transitionSpec = {
                    (slideInHorizontally { it / 4 } + fadeIn()) togetherWith
                        (slideOutHorizontally { it / 4 } + fadeOut())
                },
                label = "detail_overlay",
            ) { destination ->
                if (destination != null) {
                    DestinationDetailScreen(
                        destination = destination,
                        isBookmarked = destination.id in uiState.bookmarkedIds,
                        audioState = audioState,
                        onBack = viewModel::closeDestination,
                        onToggleBookmark = {
                            val added = viewModel.toggleBookmark(destination.id)
                            showMessage(
                                if (added) "Saved to your trip shortlist" else "Removed from shortlist"
                            )
                        },
                        onToggleAudio = { viewModel.toggleAudio(destination.audioRecording) },
                        onSeekAudio = viewModel::seekAudio,
                        onOpenVideo = { viewModel.openFeaturedVideo(destination) },
                        onInquireClick = { viewModel.inquireAboutDestination(destination) },
                        modifier = Modifier.fillMaxSize(),
                    )
                }
            }

            // Interactive Video Tour Preview Bottom Sheet
            if (uiState.showFeaturedVideoSheet) {
                VideoTourBottomSheet(
                    destination = uiState.videoTourDestination,
                    onDismiss = viewModel::closeFeaturedVideo,
                    onOpenYouTube = { url ->
                        val opened = InquiryHelper.openExternalUrl(context, url)
                        if (!opened) {
                            InquiryHelper.copyToClipboard(context, "Video URL", url)
                            showMessage("Video link copied to clipboard.")
                        }
                    },
                    onInquire = { dest ->
                        viewModel.closeFeaturedVideo()
                        if (dest != null) {
                            viewModel.inquireAboutDestination(dest)
                        } else {
                            viewModel.selectTab(AppTab.INQUIRE)
                        }
                    },
                )
            }
        }
    }
}
