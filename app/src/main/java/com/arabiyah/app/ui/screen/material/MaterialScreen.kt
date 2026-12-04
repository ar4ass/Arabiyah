package com.arabiyah.app.ui.screen.material

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.arabiyah.app.data.model.MaterialCategory
import com.arabiyah.app.ui.components.ArabiyahBadge
import com.arabiyah.app.ui.components.ArabiyahCard
import com.arabiyah.app.ui.components.ArabiyahSecondaryButton
import com.arabiyah.app.ui.theme.ArabiyahTextStyles
import com.arabiyah.app.ui.theme.ArabiyahTheme

/**
 * Halaman daftar Materi Pembelajaran (menu ke-2 pada Bottom Navigation Bar).
 * Daftar lengkap topik materi, halaman detail, Firestore, dan audio akan dilengkapi pada Tahap 5.
 */
@Composable
fun MaterialScreen(
    selectedCategory: MaterialCategory?,
    onSelectCategory: (MaterialCategory?) -> Unit,
    onOpenDictionary: () -> Unit,
    modifier: Modifier = Modifier
) {
    val displayedCategories = if (selectedCategory == null) {
        MaterialCategory.entries
    } else {
        listOf(selectedCategory)
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Materi Pembelajaran",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Pilih kategori Pengantar, Nahwu, atau Sharaf untuk mulai belajar.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CategoryFilterChip(
                    label = "Semua",
                    selected = selectedCategory == null,
                    onClick = { onSelectCategory(null) }
                )
                MaterialCategory.entries.forEach { category ->
                    CategoryFilterChip(
                        label = category.title,
                        selected = selectedCategory == category,
                        onClick = { onSelectCategory(category) }
                    )
                }
            }
        }

        item {
            ArabiyahSecondaryButton(
                text = "Buka Kamus Istilah Nahwu & Sharaf",
                onClick = onOpenDictionary
            )
        }

        items(
            items = displayedCategories,
            key = { it.id }
        ) { category ->
            ArabiyahCard {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ArabiyahBadge(text = "${category.topicCount} Topik")
                    Text(
                        text = category.arabicLabel,
                        style = ArabiyahTextStyles.arabicBody,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = category.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = category.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Konten lengkap, halaman detail materi, dan audio pelafalan akan ditambahkan pada Tahap 5.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
private fun CategoryFilterChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge
            )
        },
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
        )
    )
}

@Preview(showBackground = true)
@Composable
private fun MaterialScreenPreview() {
    ArabiyahTheme {
        MaterialScreen(
            selectedCategory = null,
            onSelectCategory = {},
            onOpenDictionary = {}
        )
    }
}
