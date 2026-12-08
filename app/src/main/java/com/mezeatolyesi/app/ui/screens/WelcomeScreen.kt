package com.mezeatolyesi.app.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.mezeatolyesi.app.ui.theme.CardSurface
import com.mezeatolyesi.app.ui.theme.LinenBackground
import com.mezeatolyesi.app.ui.theme.MutedOlive
import com.mezeatolyesi.app.ui.theme.OliveInk
import com.mezeatolyesi.app.ui.theme.SoftBorder
import com.mezeatolyesi.app.ui.theme.Terracotta
import com.mezeatolyesi.app.ui.theme.TerracottaSoft
import com.mezeatolyesi.app.ui.theme.WarmStone

@Composable
fun WelcomeScreen(
    totalRecipesCount: Int,
    onStartApp: () -> Unit
) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    val contentAlpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(durationMillis = 700, easing = FastOutSlowInEasing),
        label = "welcomeAlpha"
    )
    val heroScale by animateFloatAsState(
        targetValue = if (visible) 1f else 0.86f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow),
        label = "heroScale"
    )

    val infiniteTransition = rememberInfiniteTransition(label = "plateFloat")
    val floatOffset by infiniteTransition.animateFloat(
        initialValue = -6f,
        targetValue = 6f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "floatOffset"
    )
    val gentleTilt by infiniteTransition.animateFloat(
        initialValue = -3f,
        targetValue = 3f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "gentleTilt"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(LinenBackground)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 24.dp, vertical = 20.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .alpha(contentAlpha),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            // Animated 3-plate editorial composition
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(310.dp)
                    .scale(heroScale),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    shape = CircleShape,
                    color = WarmStone,
                    border = BorderStroke(1.dp, SoftBorder),
                    modifier = Modifier.size(256.dp)
                ) {}

                // Left plate (Acılı Ezme)
                AsyncImage(
                    model = "file:///android_asset/covers/acili_ezme.jpg",
                    contentDescription = "Acılı Ezme",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .offset(x = (-78).dp, y = (36 - floatOffset * 0.6f).dp)
                        .size(116.dp)
                        .rotate(-6f + gentleTilt * 0.5f)
                        .clip(CircleShape)
                        .background(CardSurface)
                )

                // Right plate (Humus)
                AsyncImage(
                    model = "file:///android_asset/covers/humus.jpg",
                    contentDescription = "Humus",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .offset(x = 78.dp, y = (38 + floatOffset * 0.6f).dp)
                        .size(116.dp)
                        .rotate(6f - gentleTilt * 0.5f)
                        .clip(CircleShape)
                        .background(CardSurface)
                )

                // Center hero plate (Haydari)
                AsyncImage(
                    model = "file:///android_asset/covers/haydari.jpg",
                    contentDescription = "Haydari",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .offset(y = (-24 + floatOffset).dp)
                        .size(168.dp)
                        .rotate(gentleTilt)
                        .clip(CircleShape)
                        .background(CardSurface)
                )
            }

            // Editorial Introduction
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = TerracottaSoft
                ) {
                    Text(
                        text = "Anadolu & Ege Sofra Kültürü",
                        style = MaterialTheme.typography.labelMedium,
                        color = Terracotta,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "Meze Atölyesi",
                    style = MaterialTheme.typography.displaySmall,
                    color = OliveInk,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Yılbaşı sofralarından günlük akşam yemeklerine; 8 kategoride ${totalRecipesCount.coerceAtLeast(90)} özgün meze, ara sıcak ve salata tarifi, kişi sayısına göre gramaj ölçekleyici ve adım adım atölye rehberi.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MutedOlive,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 6.dp)
                )

                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    HighlightPill("${totalRecipesCount.coerceAtLeast(90)} Tarif")
                    HighlightPill("İnternetsiz")
                    HighlightPill("Adım Sayaçlı")
                }
            }

            val uriHandler = LocalUriHandler.current

            // Credit + Start App CTA
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Tasarım ve Geliştirme: Murat Göksun KIRLI",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = OliveInk,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "www.muratgoksun.com.tr",
                    style = MaterialTheme.typography.labelMedium,
                    color = Terracotta,
                    textDecoration = TextDecoration.Underline,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.clickable {
                        uriHandler.openUri("https://www.muratgoksun.com.tr")
                    }
                )

                Spacer(modifier = Modifier.height(14.dp))

                Button(
                    onClick = onStartApp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Terracotta)
                ) {
                    Text(
                        text = "Uygulamayı Başlat",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun HighlightPill(text: String) {
    Surface(
        shape = CircleShape,
        color = WarmStone,
        border = BorderStroke(1.dp, SoftBorder)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            color = OliveInk,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
        )
    }
}
