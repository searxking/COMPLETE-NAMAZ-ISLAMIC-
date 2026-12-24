package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.components.FloatingAmbientGlow
import com.example.components.LocalArtBanner
import com.example.components.RulingBadge
import com.example.components.kenBurnsZoom
import com.example.components.rememberGoldShimmerBrush
import com.example.domain.model.NamazRuling
import com.example.domain.model.PurificationGuide
import com.example.domain.model.UserSettings
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.GoldLight
import com.example.ui.theme.arabicTextStyle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PurificationScreen(
    guides: List<PurificationGuide>,
    settings: UserSettings,
    onToggleFavorite: (String) -> Unit,
    onBack: () -> Unit
) {
    var selectedId by remember { mutableStateOf(guides.firstOrNull()?.id ?: "wuzu") }
    val active = guides.firstOrNull { it.id == selectedId } ?: guides.first()
    val isFav = active.id in settings.favoriteIds
    val shimmerBrush = rememberGoldShimmerBrush()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Wuzu, Ghusl & Tayammum") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = stringResource(R.string.cd_back)
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { onToggleFavorite(active.id) }) {
                        Icon(
                            imageVector = if (isFav) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                            contentDescription = stringResource(
                                if (isFav) R.string.cd_bookmark_remove else R.string.cd_bookmark_add
                            ),
                            tint = if (isFav) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurface
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 720.dp)
                        .height(168.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .border(1.1.dp, shimmerBrush, RoundedCornerShape(24.dp))
                ) {
                    LocalArtBanner(
                        resId = R.drawable.img_wuzu_serenity,
                        contentDescription = stringResource(R.string.cd_wuzu_fountain),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize().kenBurnsZoom(maxScale = 1.09f, durationMillis = 15_000)
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    0.0f to EmeraldDeep.copy(alpha = 0.25f),
                                    1.0f to EmeraldDeep.copy(alpha = 0.90f)
                                )
                            )
                    )
                    FloatingAmbientGlow(modifier = Modifier.fillMaxSize(), glowColor = GoldLight)
                    Column(
                        modifier = Modifier.align(Alignment.BottomStart).padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(
                            text = active.title,
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color.White
                        )
                        Text(
                            text = active.summary,
                            style = MaterialTheme.typography.bodySmall,
                            color = GoldLight
                        )
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    guides.forEach { guide ->
                        FilterChip(
                            selected = guide.id == selectedId,
                            onClick = { selectedId = guide.id },
                            label = {
                                Text(
                                    when (guide.id) {
                                        "wuzu" -> "Wuzu"
                                        "ghusl" -> "Ghusl"
                                        else -> "Tayammum"
                                    }
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                            )
                        )
                    }
                }
            }

            // Fard Essentials
            item {
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Obligatory Acts (Fard)",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                            RulingBadge(ruling = NamazRuling.FARD, compact = true)
                        }
                        active.fardItems.forEachIndexed { i, item ->
                            Text(
                                text = "${i + 1}. $item",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }
                }
            }

            // Step-by-step sequence
            item {
                Text(
                    text = "Complete Step-by-Step Method",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                )
            }

            items(active.sunnahSteps, key = { "${active.id}_${it.number}" }) { step ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${step.number}. ${step.title}",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(1f)
                            )
                            RulingBadge(
                                ruling = if (step.isFard) NamazRuling.FARD else NamazRuling.SUNNAH,
                                compact = true
                            )
                        }
                        Text(
                            text = step.urduTitle,
                            style = arabicTextStyle(scale = 0.85f, baseSize = 15f),
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Text(
                            text = step.detail,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Nullifiers
            item {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth().widthIn(max = 720.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = if (active.id == "ghusl") "When Ghusl is Required / Recommended" else "What Breaks It (Nullifiers)",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        active.nullifiers.forEach { n ->
                            Text(
                                text = "• $n",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Text(
                            text = "Source: ${active.reference}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.padding(top = 6.dp)
                        )
                    }
                }
            }
        }
    }
}
