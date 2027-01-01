package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.audio.AudioPlayerState
import com.example.data.Destination
import com.example.data.DestinationCategory
import com.example.ui.SafariUiState
import com.example.ui.components.BrandHeaderRow
import com.example.ui.components.DestinationCard
import com.example.ui.components.SavannaAsyncImage
import com.example.ui.theme.HeroOverlayBottom
import com.example.ui.theme.HeroOverlayTop
import com.example.ui.theme.HeroTagText
import com.example.ui.theme.HeroTagTint
import com.example.ui.theme.SavannaGold

@Composable
fun ExploreScreen(
    uiState: SafariUiState,
    audioState: AudioPlayerState,
    onSelectCategory: (DestinationCategory) -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onOpenDestination: (Destination) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onToggleAudio: (Destination) -> Unit,
    onOpenVideo: (Destination) -> Unit,
    onPlanTourClick: () -> Unit,
    onInquireShortlistClick: () -> Unit,
    bottomContentPadding: PaddingValues,
    modifier: Modifier = Modifier,
) {
    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isWide = maxWidth >= 700.dp

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                bottom = bottomContentPadding.calculateBottomPadding() + 92.dp,
            ),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // Top Brand Bar
            item(key = "header") {
                BrandHeaderRow(
                    savedCount = uiState.bookmarkedIds.size,
                    onSavedClick = {
                        val next = if (uiState.selectedCategory == DestinationCategory.SAVED) {
                            DestinationCategory.ALL
                        } else {
                            DestinationCategory.SAVED
                        }
                        onSelectCategory(next)
                    },
                    modifier = Modifier.widthIn(max = 960.dp),
                )
            }

            // Editorial Hero Banner
            item(key = "hero") {
                HeroBanner(
                    onExploreClick = {
                        onSelectCategory(DestinationCategory.ALL)
                    },
                    onPlanTourClick = onPlanTourClick,
                    modifier = Modifier
                        .widthIn(max = 960.dp)
                        .padding(horizontal = 16.dp),
                )
            }

            // Destinations Section Heading
            item(key = "section_heading") {
                Column(
                    modifier = Modifier
                        .widthIn(max = 960.dp)
                        .fillMaxWidth()
                        .padding(start = 20.dp, end = 20.dp, top = 26.dp, bottom = 10.dp),
                ) {
                    Text(
                        text = stringResource(R.string.section_destinations_title),
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = stringResource(R.string.section_destinations_subtitle),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            // Search Bar & Live Count
            item(key = "search_bar") {
                Column(
                    modifier = Modifier
                        .widthIn(max = 960.dp)
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp),
                ) {
                    OutlinedTextField(
                        value = uiState.searchQuery,
                        onValueChange = onSearchQueryChange,
                        placeholder = {
                            Text("Search parks, lodges, hotels, museums, cities…")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Rounded.Search,
                                contentDescription = "Search destinations",
                            )
                        },
                        trailingIcon = if (uiState.searchQuery.isNotEmpty()) {
                            {
                                IconButton(
                                    onClick = { onSearchQueryChange("") },
                                    modifier = Modifier.testTag("explore_clear_search_btn"),
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Close,
                                        contentDescription = "Clear search",
                                    )
                                }
                            }
                        } else {
                            null
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = MaterialTheme.colorScheme.surface,
                            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("explore_search_input"),
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Showing ${uiState.filteredDestinations.size} of ${uiState.destinations.size} Zimbabwe destinations",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 4.dp),
                    )
                }
            }

            // Filter Chips Row
            item(key = "filters") {
                Row(
                    modifier = Modifier
                        .widthIn(max = 960.dp)
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    DestinationCategory.entries.forEach { category ->
                        val selected = uiState.selectedCategory == category
                        val countForChip = when (category) {
                            DestinationCategory.ALL -> uiState.destinations.size
                            DestinationCategory.SAVED -> uiState.bookmarkedIds.size
                            else -> uiState.destinations.count { it.category == category }
                        }
                        val labelText = if (countForChip > 0) {
                            "${category.label} ($countForChip)"
                        } else {
                            category.label
                        }
                        FilterChip(
                            selected = selected,
                            onClick = { onSelectCategory(category) },
                            label = {
                                Text(
                                    text = labelText,
                                    style = MaterialTheme.typography.labelLarge,
                                )
                            },
                            shape = RoundedCornerShape(24.dp),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                                containerColor = MaterialTheme.colorScheme.surface,
                                labelColor = MaterialTheme.colorScheme.onSurface,
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = selected,
                                borderColor = MaterialTheme.colorScheme.outline,
                                selectedBorderColor = MaterialTheme.colorScheme.primary,
                            ),
                            modifier = Modifier.testTag("filter_chip_${category.name.lowercase()}"),
                        )
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
            }

            // Saved Shortlist Inquiry Banner
            if (uiState.selectedCategory == DestinationCategory.SAVED && uiState.filteredDestinations.isNotEmpty()) {
                item(key = "shortlist_cta") {
                    Surface(
                        shape = MaterialTheme.shapes.medium,
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f)),
                        modifier = Modifier
                            .widthIn(max = 960.dp)
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 6.dp),
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${uiState.bookmarkedIds.size} saved for your trip",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                )
                                Text(
                                    text = "Send your entire shortlist straight to WhatsApp.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.85f),
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Button(
                                onClick = onInquireShortlistClick,
                                shape = MaterialTheme.shapes.small,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary,
                                ),
                                modifier = Modifier.testTag("shortlist_inquire_btn"),
                            ) {
                                Text("Inquire")
                            }
                        }
                    }
                }
            }

            // Cards or Empty State
            if (uiState.filteredDestinations.isEmpty()) {
                item(key = "empty_saved") {
                    EmptySavedCard(
                        onBrowseAll = { onSelectCategory(DestinationCategory.ALL) },
                        modifier = Modifier
                            .widthIn(max = 600.dp)
                            .padding(horizontal = 20.dp, vertical = 20.dp),
                    )
                }
            } else if (isWide) {
                val rows = uiState.filteredDestinations.chunked(2)
                items(rows, key = { pair -> pair.joinToString("_") { it.id } }) { pair ->
                    Row(
                        modifier = Modifier
                            .widthIn(max = 960.dp)
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                    ) {
                        pair.forEach { destination ->
                            DestinationCard(
                                destination = destination,
                                isBookmarked = destination.id in uiState.bookmarkedIds,
                                audioState = audioState,
                                onOpenDetail = { onOpenDestination(destination) },
                                onToggleBookmark = { onToggleBookmark(destination.id) },
                                onToggleAudio = { onToggleAudio(destination) },
                                onOpenVideo = { onOpenVideo(destination) },
                                modifier = Modifier.weight(1f),
                            )
                        }
                        if (pair.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            } else {
                items(uiState.filteredDestinations, key = { it.id }) { destination ->
                    DestinationCard(
                        destination = destination,
                        isBookmarked = destination.id in uiState.bookmarkedIds,
                        audioState = audioState,
                        onOpenDetail = { onOpenDestination(destination) },
                        onToggleBookmark = { onToggleBookmark(destination.id) },
                        onToggleAudio = { onToggleAudio(destination) },
                        onOpenVideo = { onOpenVideo(destination) },
                        modifier = Modifier
                            .widthIn(max = 600.dp)
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun HeroBanner(
    onExploreClick: () -> Unit,
    onPlanTourClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(340.dp)
            .clip(MaterialTheme.shapes.extraLarge),
    ) {
        SavannaAsyncImage(
            imageRes = R.drawable.img_safari_hero_1798821394249,
            contentDescription = stringResource(R.string.cd_hero_image),
            modifier = Modifier.fillMaxSize(),
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        0f to HeroOverlayTop,
                        0.45f to Color(0x99122A20),
                        1f to HeroOverlayBottom,
                    )
                ),
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 22.dp, vertical = 22.dp),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.Start,
        ) {
            Surface(
                color = HeroTagTint,
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, SavannaGold),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Explore,
                        contentDescription = null,
                        tint = HeroTagText,
                        modifier = Modifier.size(14.dp),
                    )
                    Text(
                        text = stringResource(R.string.hero_badge),
                        style = MaterialTheme.typography.labelSmall,
                        color = HeroTagText,
                        fontWeight = FontWeight.SemiBold,
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = stringResource(R.string.hero_title),
                style = MaterialTheme.typography.displayMedium,
                color = Color.White,
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = stringResource(R.string.hero_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.9f),
            )

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Button(
                    onClick = onExploreClick,
                    shape = MaterialTheme.shapes.small,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SavannaGold,
                        contentColor = Color.White,
                    ),
                    modifier = Modifier.testTag("hero_explore_button"),
                ) {
                    Text(
                        text = stringResource(R.string.action_explore),
                        style = MaterialTheme.typography.labelLarge,
                    )
                }

                OutlinedButton(
                    onClick = onPlanTourClick,
                    shape = MaterialTheme.shapes.small,
                    border = BorderStroke(1.5.dp, Color.White),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                    modifier = Modifier.testTag("hero_plan_tour_button"),
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_whatsapp),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = stringResource(R.string.action_plan_tour),
                        style = MaterialTheme.typography.labelLarge,
                    )
                }
            }
        }
    }
}

@Composable
private fun EmptySavedCard(
    onBrowseAll: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 28.dp, vertical = 36.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.size(56.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Outlined.BookmarkBorder,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.size(28.dp),
                    )
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = stringResource(R.string.empty_saved_title),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center,
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = stringResource(R.string.empty_saved_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
            Spacer(modifier = Modifier.height(18.dp))
            Button(
                onClick = onBrowseAll,
                shape = MaterialTheme.shapes.small,
                modifier = Modifier.testTag("empty_saved_browse_btn"),
            ) {
                Text(stringResource(R.string.filter_all))
            }
        }
    }
}
