package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material.icons.rounded.AccessTime
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Directions
import androidx.compose.material.icons.rounded.DirectionsWalk
import androidx.compose.material.icons.rounded.Emergency
import androidx.compose.material.icons.rounded.FamilyRestroom
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LocalHospital
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Pin
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.WavingHand
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.AccentOption
import com.example.data.model.FontScaleOption
import com.example.data.model.TopicWithProgress
import com.example.data.model.TtsStatus
import com.example.data.model.WordEntity
import com.example.ui.theme.PlusJakartaSansFontFamily
import com.example.ui.theme.TopicTintPlum
import com.example.ui.theme.TopicTintSaffron
import com.example.ui.theme.TopicTintSage
import com.example.ui.theme.TopicTintSand
import com.example.ui.theme.TopicTintSky
import com.example.ui.theme.TopicTintTeal
import com.example.ui.theme.TopicTintTerracotta

fun Int.toPersianDigits(): String = this.toString().toPersianDigits()

fun String.toPersianDigits(): String {
    val persian = charArrayOf('۰', '۱', '۲', '۳', '۴', '۵', '۶', '۷', '۸', '۹')
    val sb = StringBuilder(length)
    for (ch in this) {
        if (ch in '0'..'9') {
            sb.append(persian[ch - '0'])
        } else {
            sb.append(ch)
        }
    }
    return sb.toString()
}

fun topicIcon(iconKey: String): ImageVector = when (iconKey) {
    "greetings" -> Icons.Rounded.WavingHand
    "family" -> Icons.Rounded.FamilyRestroom
    "home" -> Icons.Rounded.Home
    "food" -> Icons.Rounded.Restaurant
    "shopping" -> Icons.Rounded.ShoppingBag
    "health" -> Icons.Rounded.LocalHospital
    "directions" -> Icons.Rounded.Directions
    "time" -> Icons.Rounded.AccessTime
    "numbers" -> Icons.Rounded.Pin
    "emergencies" -> Icons.Rounded.Emergency
    "actions" -> Icons.Rounded.DirectionsWalk
    "descriptions" -> Icons.Rounded.Palette
    else -> Icons.Rounded.WavingHand
}

@Composable
fun topicBadgeBackground(accentIndex: Int): Color {
    val isLight = MaterialTheme.colorScheme.background.red > 0.5f
    if (!isLight) {
        return MaterialTheme.colorScheme.primaryContainer
    }
    return when (accentIndex % 7) {
        0 -> TopicTintTeal
        1 -> TopicTintSaffron
        2 -> TopicTintSage
        3 -> TopicTintTerracotta
        4 -> TopicTintSky
        5 -> TopicTintPlum
        else -> TopicTintSand
    }
}

@Composable
fun topicIconTint(accentIndex: Int): Color {
    val isLight = MaterialTheme.colorScheme.background.red > 0.5f
    if (!isLight) {
        return MaterialTheme.colorScheme.primary
    }
    return when (accentIndex % 7) {
        0 -> Color(0xFF0B5F63)
        1 -> Color(0xFFA05B07)
        2 -> Color(0xFF21663D)
        3 -> Color(0xFF9C4227)
        4 -> Color(0xFF1F5D88)
        5 -> Color(0xFF6B3C82)
        else -> Color(0xFF7B5D12)
    }
}

@Composable
fun LtrEnglishText(
    text: String,
    modifier: Modifier = Modifier,
    style: androidx.compose.ui.text.TextStyle = MaterialTheme.typography.bodyLarge,
    color: Color = MaterialTheme.colorScheme.onSurface,
    textAlign: androidx.compose.ui.text.style.TextAlign? = null,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Clip
) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Text(
            text = text,
            modifier = modifier,
            style = style.copy(fontFamily = PlusJakartaSansFontFamily),
            color = color,
            textAlign = textAlign,
            maxLines = maxLines,
            overflow = overflow
        )
    }
}

@Composable
fun SpeakingPulseIcon(
    isPlaying: Boolean,
    defaultIcon: ImageVector,
    tint: Color,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "speakerPulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.18f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 480),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseScale"
    )
    Icon(
        imageVector = if (isPlaying) Icons.Rounded.GraphicEq else defaultIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier.scale(if (isPlaying) pulseScale else 1f)
    )
}

@Composable
fun LargeListenButton(
    text: String,
    isPlaying: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.primary,
    contentColor: Color = MaterialTheme.colorScheme.onPrimary,
    icon: ImageVector = Icons.AutoMirrored.Rounded.VolumeUp,
    tag: String = "listen_button"
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .height(64.dp)
            .testTag(tag),
        shape = RoundedCornerShape(20.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor
        ),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp),
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) {
        SpeakingPulseIcon(
            isPlaying = isPlaying,
            defaultIcon = icon,
            tint = contentColor,
            modifier = Modifier.size(28.dp)
        )
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun SlowListenButton(
    text: String,
    isPlaying: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    tag: String = "slow_listen_button"
) {
    val bgColor by animateColorAsState(
        targetValue = if (isPlaying) {
            MaterialTheme.colorScheme.secondary
        } else {
            MaterialTheme.colorScheme.secondaryContainer
        },
        label = "slowBg"
    )
    val fgColor by animateColorAsState(
        targetValue = if (isPlaying) {
            MaterialTheme.colorScheme.onSecondary
        } else {
            MaterialTheme.colorScheme.onSecondaryContainer
        },
        label = "slowFg"
    )
    Button(
        onClick = onClick,
        modifier = modifier
            .height(64.dp)
            .testTag(tag),
        shape = RoundedCornerShape(20.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = bgColor,
            contentColor = fgColor
        ),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 1.dp),
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) {
        SpeakingPulseIcon(
            isPlaying = isPlaying,
            defaultIcon = Icons.Rounded.SlowMotionVideo,
            tint = fgColor,
            modifier = Modifier.size(28.dp)
        )
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun TopicProgressCard(
    item: TopicWithProgress,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val progress = if (item.totalCount == 0) 0f else item.learnedCount.toFloat() / item.totalCount
    val isComplete = item.totalCount > 0 && item.learnedCount == item.totalCount

    Card(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .testTag("topic_card_${item.topic.id}"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(58.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(topicBadgeBackground(item.topic.accentIndex)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = topicIcon(item.topic.iconKey),
                    contentDescription = item.topic.titleFa,
                    tint = topicIconTint(item.topic.accentIndex),
                    modifier = Modifier.size(30.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = item.topic.titleFa,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (isComplete) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = "تکمیل شده",
                            tint = MaterialTheme.colorScheme.tertiary,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(2.dp))
                LtrEnglishText(
                    text = item.topic.titleEn,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .weight(1f)
                            .height(8.dp)
                            .clip(CircleShape),
                        color = if (isComplete) {
                            MaterialTheme.colorScheme.tertiary
                        } else {
                            MaterialTheme.colorScheme.primary
                        },
                        trackColor = MaterialTheme.colorScheme.surfaceVariant,
                        strokeCap = StrokeCap.Round
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "${item.learnedCount.toPersianDigits()} از ${item.totalCount.toPersianDigits()}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun WordListRow(
    word: WordEntity,
    isPlaying: Boolean,
    onPlay: () -> Unit,
    onToggleFavorite: () -> Unit,
    onOpen: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onOpen,
        modifier = modifier
            .fillMaxWidth()
            .testTag("word_row_${word.id}"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Giant circular Listen button right in the row
            Surface(
                onClick = onPlay,
                modifier = Modifier
                    .size(54.dp)
                    .testTag("word_play_${word.id}"),
                shape = CircleShape,
                color = if (isPlaying) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.primaryContainer
                }
            ) {
                Box(contentAlignment = Alignment.Center) {
                    SpeakingPulseIcon(
                        isPlaying = isPlaying,
                        defaultIcon = Icons.AutoMirrored.Rounded.VolumeUp,
                        tint = if (isPlaying) {
                            MaterialTheme.colorScheme.onPrimary
                        } else {
                            MaterialTheme.colorScheme.onPrimaryContainer
                        },
                        modifier = Modifier.size(26.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                LtrEnglishText(
                    text = word.english,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = word.persianMeaning,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary,
                    maxLines = 2
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "تلفظ: ${word.persianPhonetic}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            IconButton(
                onClick = onToggleFavorite,
                modifier = Modifier.testTag("word_star_${word.id}")
            ) {
                Icon(
                    imageVector = if (word.isFavorite) Icons.Rounded.Star else Icons.Outlined.StarOutline,
                    contentDescription = if (word.isFavorite) {
                        stringResource(R.string.action_remove_saved)
                    } else {
                        stringResource(R.string.action_save_word)
                    },
                    tint = if (word.isFavorite) {
                        MaterialTheme.colorScheme.secondary
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccessibilitySettingsSheet(
    fontScale: FontScaleOption,
    accent: AccentOption,
    ttsStatus: TtsStatus,
    accentFallbackActive: Boolean,
    onSelectFontScale: (FontScaleOption) -> Unit,
    onSelectAccent: (AccentOption) -> Unit,
    onTestAudio: () -> Unit,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 32.dp)
        ) {
            Text(
                text = stringResource(R.string.settings_sheet_title),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = stringResource(R.string.action_text_size),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                FontScaleOption.entries.forEach { option ->
                    val selected = fontScale == option
                    val modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                        .testTag("font_option_${option.name.lowercase()}")
                    if (selected) {
                        Button(
                            onClick = { onSelectFontScale(option) },
                            modifier = modifier,
                            shape = RoundedCornerShape(16.dp),
                            contentPadding = PaddingValues(horizontal = 8.dp)
                        ) {
                            Text(
                                text = option.faLabel,
                                fontSize = (14 * option.multiplier).coerceAtMost(18f).sp,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1
                            )
                        }
                    } else {
                        OutlinedButton(
                            onClick = { onSelectFontScale(option) },
                            modifier = modifier,
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            contentPadding = PaddingValues(horizontal = 8.dp)
                        ) {
                            Text(
                                text = option.faLabel,
                                fontSize = 15.sp,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 1
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = stringResource(R.string.settings_accent_label),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AccentOption.entries.forEach { option ->
                    val selected = accent == option
                    val modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                        .testTag("accent_option_${option.name.lowercase()}")
                    if (selected) {
                        Button(
                            onClick = { onSelectAccent(option) },
                            modifier = modifier,
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Text(option.faLabel, fontWeight = FontWeight.Bold, maxLines = 1)
                        }
                    } else {
                        OutlinedButton(
                            onClick = { onSelectAccent(option) },
                            modifier = modifier,
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                        ) {
                            Text(option.faLabel, color = MaterialTheme.colorScheme.onSurface, maxLines = 1)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            LargeListenButton(
                text = stringResource(R.string.action_test_audio),
                isPlaying = false,
                onClick = onTestAudio,
                modifier = Modifier.fillMaxWidth(),
                tag = "test_audio_button"
            )

            if (accentFallbackActive && ttsStatus == TtsStatus.READY) {
                Spacer(modifier = Modifier.height(12.dp))
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Text(
                        text = stringResource(R.string.settings_accent_fallback),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }

            if (ttsStatus == TtsStatus.UNAVAILABLE) {
                Spacer(modifier = Modifier.height(12.dp))
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.errorContainer
                ) {
                    Text(
                        text = stringResource(R.string.tts_unavailable),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }
        }
    }
}
