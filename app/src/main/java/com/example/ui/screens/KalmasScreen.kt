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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.components.FloatingAmbientGlow
import com.example.components.LocalArtBanner
import com.example.components.RotatingIslamicMandala
import com.example.components.ScriptDisplayBlock
import com.example.components.kenBurnsZoom
import com.example.components.rememberGoldShimmerBrush
import com.example.domain.model.KalmaItem
import com.example.domain.model.UserSettings
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.GoldLight

@Composable
fun KalmasScreen(
    kalmas: List<KalmaItem>,
    settings: UserSettings,
    onToggleFavorite: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val shimmerBrush = rememberGoldShimmerBrush()
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 14.dp, bottom = 112.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp)
                    .height(164.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(EmeraldDeep)
                    .border(1.1.dp, shimmerBrush, RoundedCornerShape(24.dp))
            ) {
                LocalArtBanner(
                    resId = R.drawable.img_kalma_medallion,
                    contentDescription = stringResource(R.string.cd_kalma_medallion),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize().kenBurnsZoom(maxScale = 1.09f, durationMillis = 16_000)
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.horizontalGradient(
                                0.0f to EmeraldDeep.copy(alpha = 0.92f),
                                0.68f to EmeraldDeep.copy(alpha = 0.48f),
                                1.0f to EmeraldDeep.copy(alpha = 0.22f)
                            )
                        )
                )
                FloatingAmbientGlow(modifier = Modifier.fillMaxSize(), glowColor = GoldLight)
                RotatingIslamicMandala(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .offset(x = 26.dp)
                        .size(164.dp),
                    color = GoldLight.copy(alpha = 0.28f),
                    durationMillis = 40_000
                )
                Column(
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "SIX KALMAS OF ISLAM",
                        style = MaterialTheme.typography.labelMedium,
                        color = GoldLight
                    )
                    Text(
                        text = "Complete Six Kalmas",
                        style = MaterialTheme.typography.displaySmall,
                        color = Color.White
                    )
                    Text(
                        text = "Full Arabic RTL • Urdu • Roman Urdu • English",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.88f)
                    )
                }
            }
        }

        items(kalmas, key = { it.id }) { kalma ->
            val isFav = kalma.id in settings.favoriteIds
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.55f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 720.dp)
                    .testTag("kalma_card_${kalma.number}")
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.primary,
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text(
                                    text = "${kalma.number}",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = GoldLight,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp)
                                )
                            }
                            Column {
                                Text(
                                    text = kalma.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = kalma.urduTitle,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }
                        }
                        IconButton(onClick = { onToggleFavorite(kalma.id) }) {
                            Icon(
                                imageVector = if (isFav) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                contentDescription = stringResource(
                                    if (isFav) R.string.cd_bookmark_remove else R.string.cd_bookmark_add
                                ),
                                tint = if (isFav) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    ScriptDisplayBlock(
                        arabic = kalma.arabic,
                        romanUrdu = kalma.romanUrdu,
                        urdu = kalma.urdu,
                        english = kalma.english,
                        settings = settings,
                        arabicBaseSize = 25f
                    )

                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.38f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = kalma.explanation,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Note: ${kalma.note}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}
