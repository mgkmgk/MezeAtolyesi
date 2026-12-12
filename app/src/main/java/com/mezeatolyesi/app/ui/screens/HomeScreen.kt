package com.mezeatolyesi.app.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Kitchen
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.mezeatolyesi.app.ads.BannerAdBar
import com.mezeatolyesi.app.data.model.Meze
import com.mezeatolyesi.app.data.model.MezeCategory
import com.mezeatolyesi.app.ui.theme.CardSurface
import com.mezeatolyesi.app.ui.theme.LinenBackground
import com.mezeatolyesi.app.ui.theme.MutedOlive
import com.mezeatolyesi.app.ui.theme.OliveInk
import com.mezeatolyesi.app.ui.theme.SoftBorder
import com.mezeatolyesi.app.ui.theme.Terracotta
import com.mezeatolyesi.app.ui.theme.TerracottaSoft
import com.mezeatolyesi.app.ui.theme.WarmStone
import com.mezeatolyesi.app.ui.viewmodel.MezeUiState

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun HomeScreen(
    uiState: MezeUiState,
    onSelectCategory: (MezeCategory) -> Unit,
    onToggleQuickTag: (String) -> Unit,
    onSearchChange: (String) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onTogglePantryIngredient: (String) -> Unit,
    onClearPantry: () -> Unit,
    onOpenMeze: (String) -> Unit
) {
    var showPantrySheet by remember { mutableStateOf(false) }

    Scaffold(
        containerColor = LinenBackground,
        bottomBar = { BannerAdBar() }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .statusBarsPadding(),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            item {
                EditorialHeader(
                    pantryCount = uiState.selectedPantryIngredients.size,
                    favoritesActive = uiState.selectedQuickTag == "favorites",
                    onOpenPantry = { showPantrySheet = true },
                    onToggleFavorites = { onToggleQuickTag("favorites") }
                )
            }

            item {
                SearchField(
                    query = uiState.searchQuery,
                    onQueryChange = onSearchChange,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)
                )
            }

            val showHero = uiState.featuredMeze != null &&
                uiState.searchQuery.isBlank() &&
                uiState.selectedCategory == MezeCategory.ALL &&
                uiState.selectedQuickTag == null &&
                uiState.selectedPantryIngredients.isEmpty()

            item {
                AnimatedVisibility(visible = showHero) {
                    uiState.featuredMeze?.let { featured ->
                        FeaturedMezeBanner(
                            meze = featured,
                            onClick = { onOpenMeze(featured.id) },
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
                        )
                    }
                }
            }

            item {
                CategoryStrip(
                    selectedCategory = uiState.selectedCategory,
                    onSelectCategory = onSelectCategory
                )
            }

            item {
                QuickTagStrip(
                    selectedTag = uiState.selectedQuickTag,
                    pantryCount = uiState.selectedPantryIngredients.size,
                    onToggleTag = onToggleQuickTag,
                    onOpenPantry = { showPantrySheet = true }
                )
            }

            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Text(
                        text = if (uiState.selectedCategory == MezeCategory.ALL) "Tüm Tarifler"
                        else uiState.selectedCategory.displayName,
                        style = MaterialTheme.typography.headlineSmall,
                        color = OliveInk
                    )
                    Text(
                        text = "${uiState.filteredMezes.size} meze",
                        style = MaterialTheme.typography.labelMedium,
                        color = MutedOlive
                    )
                }
            }

            if (uiState.filteredMezes.isEmpty() && !uiState.isLoading) {
                item {
                    EmptyMezeState(
                        onReset = {
                            onSelectCategory(MezeCategory.ALL)
                            onSearchChange("")
                            onClearPantry()
                        }
                    )
                }
            } else {
                items(uiState.filteredMezes, key = { it.id }) { meze ->
                    val matchCount = if (uiState.selectedPantryIngredients.isEmpty()) 0
                    else {
                        val keys = meze.ingredients.map { it.keyIngredient }.toSet()
                        uiState.selectedPantryIngredients.count { it in keys }
                    }

                    MezeEditorialRow(
                        meze = meze,
                        isFavorite = meze.id in uiState.favoriteIds,
                        pantryMatchCount = matchCount,
                        onToggleFavorite = { onToggleFavorite(meze.id) },
                        onClick = { onOpenMeze(meze.id) }
                    )
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 20.dp),
                        thickness = 1.dp,
                        color = SoftBorder.copy(alpha = 0.7f)
                    )
                }
            }
        }
    }

    if (showPantrySheet) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { showPantrySheet = false },
            sheetState = sheetState,
            containerColor = LinenBackground
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Elimdekilerle Seç",
                        style = MaterialTheme.typography.headlineMedium,
                        color = OliveInk
                    )
                    if (uiState.selectedPantryIngredients.isNotEmpty()) {
                        TextButton(onClick = onClearPantry) {
                            Text("Temizle", color = Terracotta)
                        }
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Mutfağınızda bulunan temel malzemeleri işaretleyin, yapabileceğiniz mezeleri hemen sıralayalım.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MutedOlive
                )
                Spacer(modifier = Modifier.height(16.dp))

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    uiState.availablePantryIngredients.forEach { item ->
                        val selected = item in uiState.selectedPantryIngredients
                        FilterChip(
                            selected = selected,
                            onClick = { onTogglePantryIngredient(item) },
                            label = {
                                Text(
                                    text = item,
                                    style = MaterialTheme.typography.labelLarge
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = OliveInk,
                                selectedLabelColor = Color.White,
                                containerColor = WarmStone,
                                labelColor = OliveInk
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = selected,
                                borderColor = SoftBorder
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))
                Button(
                    onClick = { showPantrySheet = false },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Terracotta)
                ) {
                    Text(
                        text = "${uiState.filteredMezes.size} Mezeyi Göster",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}

@Composable
private fun EditorialHeader(
    pantryCount: Int,
    favoritesActive: Boolean,
    onOpenPantry: () -> Unit,
    onToggleFavorites: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, end = 16.dp, top = 16.dp, bottom = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = "Meze Atölyesi",
                style = MaterialTheme.typography.displaySmall,
                color = OliveInk
            )
            Text(
                text = "Meze, ara sıcak, salata, kek, hamur işi ve soslar",
                style = MaterialTheme.typography.bodyMedium,
                color = MutedOlive
            )
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(
                onClick = onOpenPantry,
                shape = CircleShape,
                color = if (pantryCount > 0) OliveInk else WarmStone,
                border = BorderStroke(1.dp, if (pantryCount > 0) OliveInk else SoftBorder)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Kitchen,
                        contentDescription = "Dolabım",
                        tint = if (pantryCount > 0) Color.White else OliveInk,
                        modifier = Modifier.size(17.dp)
                    )
                    if (pantryCount > 0) {
                        Spacer(modifier = Modifier.width(5.dp))
                        Text(
                            text = pantryCount.toString(),
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.width(4.dp))
            IconButton(onClick = onToggleFavorites) {
                Icon(
                    imageVector = if (favoritesActive) Icons.Rounded.Favorite else Icons.Outlined.FavoriteBorder,
                    contentDescription = "Favoriler",
                    tint = if (favoritesActive) Terracotta else OliveInk
                )
            }
        }
    }
}

@Composable
private fun SearchField(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = CardSurface,
        border = BorderStroke(1.dp, SoftBorder)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Rounded.Search,
                contentDescription = null,
                tint = MutedOlive,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Box(modifier = Modifier.weight(1f)) {
                if (query.isEmpty()) {
                    Text(
                        text = "Meze veya malzeme ara (ör. patlıcan, tahin)",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MutedOlive.copy(alpha = 0.75f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                BasicTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    singleLine = true,
                    textStyle = MaterialTheme.typography.bodyMedium.copy(color = OliveInk),
                    cursorBrush = SolidColor(Terracotta),
                    modifier = Modifier.fillMaxWidth()
                )
            }
            if (query.isNotEmpty()) {
                Icon(
                    imageVector = Icons.Rounded.Close,
                    contentDescription = "Temizle",
                    tint = MutedOlive,
                    modifier = Modifier
                        .size(18.dp)
                        .clickable { onQueryChange("") }
                )
            }
        }
    }
}

@Composable
private fun FeaturedMezeBanner(
    meze: Meze,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        color = WarmStone,
        border = BorderStroke(1.dp, SoftBorder)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 12.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = TerracottaSoft
                ) {
                    Text(
                        text = "Günün Sofrası",
                        style = MaterialTheme.typography.labelMedium,
                        color = Terracotta,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = meze.name,
                    style = MaterialTheme.typography.headlineMedium,
                    color = OliveInk
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = meze.subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MutedOlive,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(14.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Atölyeye Gir",
                        style = MaterialTheme.typography.labelLarge,
                        color = OliveInk
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        tint = Terracotta,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            AsyncImage(
                model = meze.coverImage,
                contentDescription = meze.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(124.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(LinenBackground)
            )
        }
    }
}

@Composable
private fun CategoryStrip(
    selectedCategory: MezeCategory,
    onSelectCategory: (MezeCategory) -> Unit
) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(MezeCategory.entries) { category ->
            val selected = category == selectedCategory
            Surface(
                onClick = { onSelectCategory(category) },
                shape = CircleShape,
                color = if (selected) OliveInk else CardSurface,
                border = BorderStroke(1.dp, if (selected) OliveInk else SoftBorder)
            ) {
                Text(
                    text = category.shortName,
                    style = MaterialTheme.typography.labelLarge,
                    color = if (selected) Color.White else OliveInk,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 9.dp)
                )
            }
        }
    }
}

@Composable
private fun QuickTagStrip(
    selectedTag: String?,
    pantryCount: Int,
    onToggleTag: (String) -> Unit,
    onOpenPantry: () -> Unit
) {
    val tags = listOf(
        "10dk" to "10 Dk'da Hazır",
        "pisirmesiz" to "Pişirmeden",
        "vegan" to "Vegan"
    )
    LazyRow(
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 2.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            val active = pantryCount > 0
            Surface(
                onClick = onOpenPantry,
                shape = RoundedCornerShape(10.dp),
                color = if (active) TerracottaSoft else WarmStone.copy(alpha = 0.7f),
                border = BorderStroke(1.dp, if (active) Terracotta.copy(alpha = 0.4f) else SoftBorder)
            ) {
                Text(
                    text = if (active) "Elimdekiler ($pantryCount)" else "Elimdekilerle Seç",
                    style = MaterialTheme.typography.labelMedium,
                    color = if (active) Terracotta else MutedOlive,
                    modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp)
                )
            }
        }
        items(tags) { (id, label) ->
            val selected = selectedTag == id
            Surface(
                onClick = { onToggleTag(id) },
                shape = RoundedCornerShape(10.dp),
                color = if (selected) TerracottaSoft else WarmStone.copy(alpha = 0.7f),
                border = BorderStroke(1.dp, if (selected) Terracotta.copy(alpha = 0.4f) else SoftBorder)
            ) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelMedium,
                    color = if (selected) Terracotta else MutedOlive,
                    modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp)
                )
            }
        }
    }
}

@Composable
private fun MezeEditorialRow(
    meze: Meze,
    isFavorite: Boolean,
    pantryMatchCount: Int,
    onToggleFavorite: () -> Unit,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = meze.coverImage,
            contentDescription = meze.name,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(88.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(WarmStone)
        )

        Spacer(modifier = Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = meze.name,
                    style = MaterialTheme.typography.headlineSmall,
                    color = OliveInk,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                IconButton(
                    onClick = onToggleFavorite,
                    modifier = Modifier.size(32.dp)
                ) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Rounded.Favorite else Icons.Outlined.FavoriteBorder,
                        contentDescription = "Favori",
                        tint = if (isFavorite) Terracotta else MutedOlive,
                        modifier = Modifier.size(19.dp)
                    )
                }
            }

            Text(
                text = meze.subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MutedOlive,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.Schedule,
                        contentDescription = null,
                        tint = MutedOlive,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${meze.prepTimeMinutes} dk",
                        style = MaterialTheme.typography.labelMedium,
                        color = MutedOlive
                    )
                }
                Text(
                    text = "•",
                    style = MaterialTheme.typography.labelMedium,
                    color = SoftBorder
                )
                Text(
                    text = meze.difficulty,
                    style = MaterialTheme.typography.labelMedium,
                    color = MutedOlive
                )
                if (pantryMatchCount > 0) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = TerracottaSoft
                    ) {
                        Text(
                            text = "$pantryMatchCount malzeme eşleşti",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = Terracotta,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyMezeState(onReset: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 32.dp, vertical = 48.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Bu filtreye uygun meze bulunamadı",
            style = MaterialTheme.typography.headlineSmall,
            color = OliveInk
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Arama kelimesini değiştirebilir veya seçili filtreleri sıfırlayabilirsiniz.",
            style = MaterialTheme.typography.bodyMedium,
            color = MutedOlive
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = onReset,
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = OliveInk)
        ) {
            Text("Tüm Mezeleri Göster")
        }
    }
}
