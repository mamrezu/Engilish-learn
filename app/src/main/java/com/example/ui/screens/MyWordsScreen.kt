package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.TopicInfo
import com.example.data.model.WordEntity
import com.example.data.model.WordFilter
import com.example.ui.components.WordListRow
import com.example.ui.components.toPersianDigits

@Composable
fun MyWordsScreen(
    words: List<WordEntity>,
    topics: List<TopicInfo>,
    filter: WordFilter,
    selectedTopicId: String?,
    searchQuery: String,
    activeUtteranceTag: String?,
    onFilterChange: (WordFilter) -> Unit,
    onTopicFilterChange: (String?) -> Unit,
    onSearchChange: (String) -> Unit,
    onPlayWord: (WordEntity) -> Unit,
    onToggleFavorite: (WordEntity) -> Unit,
    onOpenWord: (WordEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp)
                .padding(horizontal = 18.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = searchQuery,
                onValueChange = onSearchChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("words_search_input"),
                placeholder = {
                    Text(
                        text = stringResource(R.string.label_search_hint),
                        style = MaterialTheme.typography.bodyLarge
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Rounded.Search,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(26.dp)
                    )
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(
                            onClick = { onSearchChange("") },
                            modifier = Modifier.testTag("clear_search_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = "پاک کردن جستجو",
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(20.dp),
                textStyle = MaterialTheme.typography.bodyLarge,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterPill(
                    text = stringResource(R.string.filter_saved),
                    selected = filter == WordFilter.SAVED,
                    onClick = { onFilterChange(WordFilter.SAVED) },
                    modifier = Modifier.weight(1f),
                    tag = "filter_saved"
                )
                FilterPill(
                    text = stringResource(R.string.filter_learned),
                    selected = filter == WordFilter.LEARNED,
                    onClick = { onFilterChange(WordFilter.LEARNED) },
                    modifier = Modifier.weight(1f),
                    tag = "filter_learned"
                )
                FilterPill(
                    text = stringResource(R.string.filter_all),
                    selected = filter == WordFilter.ALL,
                    onClick = { onFilterChange(WordFilter.ALL) },
                    modifier = Modifier.weight(1f),
                    tag = "filter_all"
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Large horizontally scrollable topic filter chips
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(vertical = 2.dp)
            ) {
                item {
                    TopicFilterChipItem(
                        label = stringResource(R.string.filter_all_topics),
                        selected = selectedTopicId == null,
                        onClick = { onTopicFilterChange(null) },
                        tag = "topic_filter_all"
                    )
                }
                items(topics, key = { it.id }) { topic ->
                    TopicFilterChipItem(
                        label = topic.titleFa,
                        selected = selectedTopicId == topic.id,
                        onClick = { onTopicFilterChange(topic.id) },
                        tag = "topic_filter_${topic.id}"
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            if (words.isEmpty()) {
                EmptyWordsState(
                    filter = filter,
                    hasSearch = searchQuery.isNotBlank() || selectedTopicId != null,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                )
            } else {
                Text(
                    text = "${words.size.toPersianDigits()} کلمه",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(start = 4.dp, bottom = 8.dp)
                )
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(bottom = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(words, key = { it.id }) { word ->
                        WordListRow(
                            word = word,
                            isPlaying = activeUtteranceTag == "list_${word.id}",
                            onPlay = { onPlayWord(word) },
                            onToggleFavorite = { onToggleFavorite(word) },
                            onOpen = { onOpenWord(word) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TopicFilterChipItem(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    tag: String
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                ),
                maxLines = 1
            )
        },
        modifier = Modifier
            .height(48.dp)
            .testTag(tag),
        shape = RoundedCornerShape(14.dp),
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
            selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer,
            containerColor = MaterialTheme.colorScheme.surface,
            labelColor = MaterialTheme.colorScheme.onSurface
        ),
        border = FilterChipDefaults.filterChipBorder(
            enabled = true,
            selected = selected,
            borderColor = MaterialTheme.colorScheme.outline,
            selectedBorderColor = MaterialTheme.colorScheme.secondary,
            selectedBorderWidth = 1.5.dp
        )
    )
}

@Composable
private fun FilterPill(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    tag: String
) {
    if (selected) {
        Button(
            onClick = onClick,
            modifier = modifier
                .height(50.dp)
                .testTag(tag),
            shape = RoundedCornerShape(16.dp),
            contentPadding = PaddingValues(horizontal = 6.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                maxLines = 1
            )
        }
    } else {
        OutlinedButton(
            onClick = onClick,
            modifier = modifier
                .height(50.dp)
                .testTag(tag),
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            contentPadding = PaddingValues(horizontal = 6.dp)
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun EmptyWordsState(
    filter: WordFilter,
    hasSearch: Boolean,
    modifier: Modifier = Modifier
) {
    val titleRes = when {
        hasSearch -> R.string.empty_search_title
        filter == WordFilter.SAVED -> R.string.empty_saved_title
        else -> R.string.empty_learned_title
    }
    val subtitleRes = when {
        hasSearch -> R.string.empty_search_subtitle
        filter == WordFilter.SAVED -> R.string.empty_saved_subtitle
        else -> R.string.empty_learned_subtitle
    }
    Column(
        modifier = modifier.padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_empty_saved),
            contentDescription = stringResource(titleRes),
            modifier = Modifier
                .size(180.dp)
                .clip(RoundedCornerShape(28.dp))
        )
        Spacer(modifier = Modifier.height(18.dp))
        Text(
            text = stringResource(titleRes),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = stringResource(subtitleRes),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}
