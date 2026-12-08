package com.mezeatolyesi.app.ui.screens

import android.app.Activity
import android.view.WindowManager
import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.mezeatolyesi.app.R
import com.mezeatolyesi.app.data.model.Meze
import com.mezeatolyesi.app.ui.theme.CardSurface
import com.mezeatolyesi.app.ui.theme.DeepForest
import com.mezeatolyesi.app.ui.theme.LinenBackground
import com.mezeatolyesi.app.ui.theme.MutedOlive
import com.mezeatolyesi.app.ui.theme.OliveInk
import com.mezeatolyesi.app.ui.theme.SoftBorder
import com.mezeatolyesi.app.ui.theme.Terracotta
import com.mezeatolyesi.app.ui.theme.TerracottaSoft
import com.mezeatolyesi.app.ui.theme.WarmStone
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun WorkshopScreen(
    meze: Meze,
    onFinish: () -> Unit
) {
    val context = LocalContext.current
    DisposableEffect(Unit) {
        val window = (context as? Activity)?.window
        window?.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        onDispose {
            window?.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        }
    }

    val steps = meze.steps
    val pagerState = rememberPagerState(pageCount = { steps.size })
    val scope = rememberCoroutineScope()
    var showCompletionDialog by remember { mutableStateOf(false) }

    Scaffold(
        containerColor = LinenBackground,
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 20.dp, vertical = 12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = meze.name,
                            style = MaterialTheme.typography.headlineSmall,
                            color = OliveInk
                        )
                        Text(
                            text = "Adım ${pagerState.currentPage + 1} / ${steps.size}",
                            style = MaterialTheme.typography.labelMedium,
                            color = Terracotta
                        )
                    }

                    Surface(
                        onClick = onFinish,
                        shape = CircleShape,
                        color = WarmStone,
                        border = BorderStroke(1.dp, SoftBorder)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = "Atölyeden Çık",
                            tint = OliveInk,
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                LinearProgressIndicator(
                    progress = { (pagerState.currentPage + 1).toFloat() / steps.size.coerceAtLeast(1) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp)
                        .clip(CircleShape),
                    color = Terracotta,
                    trackColor = WarmStone,
                    gapSize = 0.dp,
                    drawStopIndicator = {}
                )
            }
        },
        bottomBar = {
            Surface(
                color = LinenBackground,
                border = BorderStroke(1.dp, SoftBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 20.dp, vertical = 14.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (pagerState.currentPage > 0) {
                        OutlinedButton(
                            onClick = {
                                scope.launch {
                                    pagerState.animateScrollToPage(pagerState.currentPage - 1)
                                }
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(52.dp),
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, SoftBorder)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = null,
                                tint = OliveInk,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Önceki", color = OliveInk)
                        }
                    }

                    val isLast = pagerState.currentPage == steps.lastIndex
                    Button(
                        onClick = {
                            if (isLast) {
                                showCompletionDialog = true
                            } else {
                                scope.launch {
                                    pagerState.animateScrollToPage(pagerState.currentPage + 1)
                                }
                            }
                        },
                        modifier = Modifier
                            .weight(1.4f)
                            .height(52.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isLast) DeepForest else OliveInk
                        )
                    ) {
                        Text(
                            text = if (isLast) "Atölyeyi Tamamla" else "Sonraki Adım",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = if (isLast) Icons.Rounded.Check else Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) { page ->
            val step = steps[page]
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = LinenBackground,
                    border = BorderStroke(1.dp, SoftBorder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                ) {
                    Image(
                        painter = painterResource(id = stepDrawableRes(step.illustrationKey)),
                        contentDescription = step.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Spacer(modifier = Modifier.height(28.dp))

                Text(
                    text = step.title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = OliveInk
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = step.instruction,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MutedOlive
                )

                if (step.timerSeconds > 0) {
                    Spacer(modifier = Modifier.height(24.dp))
                    StepTimerCard(initialSeconds = step.timerSeconds)
                }
            }
        }
    }

    if (showCompletionDialog) {
        AlertDialog(
            onDismissRequest = { showCompletionDialog = false },
            containerColor = LinenBackground,
            title = {
                Text(
                    text = "Elinize Sağlık!",
                    style = MaterialTheme.typography.headlineMedium,
                    color = OliveInk
                )
            },
            text = {
                Text(
                    text = "${meze.name} servise hazır. ${meze.pairingNote}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MutedOlive
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showCompletionDialog = false
                        onFinish()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = DeepForest),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Tarife Dön")
                }
            }
        )
    }
}

@Composable
private fun StepTimerCard(initialSeconds: Int) {
    var remainingSeconds by remember(initialSeconds) { mutableIntStateOf(initialSeconds) }
    var isRunning by remember(initialSeconds) { mutableStateOf(false) }

    LaunchedEffect(isRunning, remainingSeconds) {
        if (isRunning && remainingSeconds > 0) {
            delay(1_000L)
            remainingSeconds -= 1
            if (remainingSeconds == 0) {
                isRunning = false
            }
        }
    }

    val mins = remainingSeconds / 60
    val secs = remainingSeconds % 60
    val formatted = "%02d:%02d".format(mins, secs)

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = if (remainingSeconds == 0) TerracottaSoft else CardSurface,
        border = BorderStroke(1.dp, if (remainingSeconds == 0) Terracotta else SoftBorder)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Rounded.Timer,
                    contentDescription = null,
                    tint = Terracotta,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = if (remainingSeconds == 0) "Süre Doldu!" else "Adım Zamanlayıcısı",
                        style = MaterialTheme.typography.labelMedium,
                        color = MutedOlive
                    )
                    Text(
                        text = formatted,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = OliveInk
                    )
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = {
                        isRunning = false
                        remainingSeconds = initialSeconds
                    }
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Refresh,
                        contentDescription = "Sıfırla",
                        tint = MutedOlive
                    )
                }

                Surface(
                    onClick = {
                        if (remainingSeconds > 0) {
                            isRunning = !isRunning
                        }
                    },
                    shape = CircleShape,
                    color = Terracotta
                ) {
                    Icon(
                        imageVector = if (isRunning) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                        contentDescription = if (isRunning) "Duraklat" else "Başlat",
                        tint = Color.White,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }
        }
    }
}

@DrawableRes
private fun stepDrawableRes(key: String): Int = when (key) {
    "step_butter_mint" -> R.drawable.step_butter_mint
    "step_whisk_yogurt" -> R.drawable.step_whisk_yogurt
    "step_roast_eggplant" -> R.drawable.step_roast_eggplant
    "step_chop_fine" -> R.drawable.step_chop_fine
    "step_blend_puree" -> R.drawable.step_blend_puree
    "step_saute_olive_oil" -> R.drawable.step_saute_olive_oil
    "step_fry_veggies" -> R.drawable.step_fry_veggies
    "step_boil_drain" -> R.drawable.step_boil_drain
    else -> R.drawable.step_serve_olive_oil
}
