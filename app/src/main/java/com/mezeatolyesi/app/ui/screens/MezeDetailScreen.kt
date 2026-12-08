package com.mezeatolyesi.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.mezeatolyesi.app.data.model.Meze
import com.mezeatolyesi.app.data.model.MezeCategory
import com.mezeatolyesi.app.ui.theme.CardSurface
import com.mezeatolyesi.app.ui.theme.DeepForest
import com.mezeatolyesi.app.ui.theme.LinenBackground
import com.mezeatolyesi.app.ui.theme.MutedOlive
import com.mezeatolyesi.app.ui.theme.OliveInk
import com.mezeatolyesi.app.ui.theme.SoftBorder
import com.mezeatolyesi.app.ui.theme.Terracotta
import com.mezeatolyesi.app.ui.theme.TerracottaSoft
import com.mezeatolyesi.app.ui.theme.WarmStone
import kotlin.math.roundToInt

@Composable
fun MezeDetailScreen(
    meze: Meze,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit,
    onBack: () -> Unit,
    onStartWorkshop: () -> Unit
) {
    var servings by remember(meze.id) { mutableIntStateOf(meze.servingsBase) }
    var checkedIndices by remember(meze.id) { mutableStateOf(emptySet<Int>()) }

    Scaffold(
        containerColor = LinenBackground,
        bottomBar = {
            Surface(
                color = LinenBackground.copy(alpha = 0.96f),
                border = BorderStroke(1.dp, SoftBorder)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 20.dp, vertical = 14.dp)
                ) {
                    Button(
                        onClick = onStartWorkshop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Terracotta)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.PlayArrow,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Atölye Modunu Başlat • ${meze.steps.size} Adım",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(WarmStone)
                        .statusBarsPadding()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                onClick = onBack,
                                shape = CircleShape,
                                color = LinenBackground.copy(alpha = 0.9f),
                                border = BorderStroke(1.dp, SoftBorder)
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                    contentDescription = "Geri",
                                    tint = OliveInk,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }

                            Surface(
                                onClick = onToggleFavorite,
                                shape = CircleShape,
                                color = LinenBackground.copy(alpha = 0.9f),
                                border = BorderStroke(1.dp, SoftBorder)
                            ) {
                                Icon(
                                    imageVector = if (isFavorite) Icons.Rounded.Favorite else Icons.Outlined.FavoriteBorder,
                                    contentDescription = "Favori",
                                    tint = if (isFavorite) Terracotta else OliveInk,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                        }

                        AsyncImage(
                            model = meze.coverImage,
                            contentDescription = meze.name,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(230.dp)
                                .clip(RoundedCornerShape(28.dp))
                                .background(LinenBackground)
                        )
                    }
                }
            }

            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 20.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = TerracottaSoft
                        ) {
                            Text(
                                text = MezeCategory.fromId(meze.category).shortName,
                                style = MaterialTheme.typography.labelMedium,
                                color = Terracotta,
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                            )
                        }
                        Text(
                            text = meze.origin,
                            style = MaterialTheme.typography.labelMedium,
                            color = MutedOlive
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = meze.name,
                        style = MaterialTheme.typography.displaySmall,
                        color = OliveInk
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = meze.subtitle,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MutedOlive
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = CardSurface,
                        border = BorderStroke(1.dp, SoftBorder)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 12.dp, horizontal = 16.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            MetaMetric(
                                icon = Icons.Rounded.Schedule,
                                label = "Hazırlama",
                                value = "${meze.prepTimeMinutes} dk"
                            )
                            Box(
                                modifier = Modifier
                                    .width(1.dp)
                                    .height(28.dp)
                                    .background(SoftBorder)
                            )
                            MetaMetric(
                                icon = Icons.Rounded.Restaurant,
                                label = "Zorluk",
                                value = meze.difficulty
                            )
                            Box(
                                modifier = Modifier
                                    .width(1.dp)
                                    .height(28.dp)
                                    .background(SoftBorder)
                            )
                            MetaMetric(
                                icon = null,
                                label = "Adım",
                                value = "${meze.steps.size} aşama"
                            )
                        }
                    }
                }
            }

            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Malzemeler",
                            style = MaterialTheme.typography.headlineSmall,
                            color = OliveInk
                        )

                        ServingsSelector(
                            selectedServings = servings,
                            onSelectServings = { servings = it }
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = CardSurface,
                        border = BorderStroke(1.dp, SoftBorder)
                    ) {
                        Column(modifier = Modifier.fillMaxWidth()) {
                            meze.ingredients.forEachIndexed { index, ingredient ->
                                val isChecked = index in checkedIndices
                                val scaledAmount = ingredient.amount * (servings.toDouble() / meze.servingsBase.toDouble())
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            checkedIndices = if (isChecked) {
                                                checkedIndices - index
                                            } else {
                                                checkedIndices + index
                                            }
                                        }
                                        .padding(horizontal = 16.dp, vertical = 13.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = if (isChecked) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                                        contentDescription = null,
                                        tint = if (isChecked) DeepForest else SoftBorder,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Text(
                                        text = ingredient.name,
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = if (isChecked) MutedOlive else OliveInk,
                                        textDecoration = if (isChecked) TextDecoration.LineThrough else TextDecoration.None,
                                        modifier = Modifier.weight(1f)
                                    )
                                    Text(
                                        text = "${formatAmount(scaledAmount)} ${ingredient.unit}",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = if (isChecked) MutedOlive else Terracotta
                                    )
                                }
                                if (index < meze.ingredients.lastIndex) {
                                    HorizontalDivider(
                                        modifier = Modifier.padding(horizontal = 16.dp),
                                        color = SoftBorder.copy(alpha = 0.6f)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            if (meze.chefTip.isNotBlank() || meze.pairingNote.isNotBlank()) {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        if (meze.chefTip.isNotBlank()) {
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = WarmStone,
                                border = BorderStroke(1.dp, SoftBorder)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(
                                        text = "Şefin Püf Noktası",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = OliveInk
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = meze.chefTip,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MutedOlive
                                    )
                                }
                            }
                        }

                        if (meze.pairingNote.isNotBlank()) {
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = CardSurface,
                                border = BorderStroke(1.dp, SoftBorder)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(
                                        text = "Sofra & Sunum Önerisi",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = OliveInk
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = meze.pairingNote,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MutedOlive
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MetaMetric(
    icon: androidx.compose.ui.graphics.vector.ImageVector?,
    label: String,
    value: String
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = Terracotta,
                    modifier = Modifier.size(15.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
            }
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                color = OliveInk
            )
        }
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MutedOlive
        )
    }
}

@Composable
private fun ServingsSelector(
    selectedServings: Int,
    onSelectServings: (Int) -> Unit
) {
    val options = listOf(2, 4, 6, 8)
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = WarmStone,
        border = BorderStroke(1.dp, SoftBorder)
    ) {
        Row(
            modifier = Modifier.padding(3.dp),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            options.forEach { count ->
                val selected = count == selectedServings
                Surface(
                    onClick = { onSelectServings(count) },
                    shape = RoundedCornerShape(9.dp),
                    color = if (selected) OliveInk else Color.Transparent
                ) {
                    Text(
                        text = "${count}K",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                        color = if (selected) Color.White else MutedOlive,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }
        }
    }
}

private fun formatAmount(value: Double): String {
    val rounded = (value * 10.0).roundToInt() / 10.0
    return if (rounded % 1.0 == 0.0) {
        rounded.toInt().toString()
    } else {
        rounded.toString().replace('.', ',')
    }
}
