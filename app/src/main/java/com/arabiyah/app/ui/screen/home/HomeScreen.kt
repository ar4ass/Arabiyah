package com.arabiyah.app.ui.screen.home

import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.arabiyah.app.R
import com.arabiyah.app.data.model.LearningSummary
import com.arabiyah.app.data.model.MaterialCategory
import com.arabiyah.app.ui.components.ArabiyahBadge
import com.arabiyah.app.ui.components.ArabiyahCard
import com.arabiyah.app.ui.components.ArabiyahPrimaryButton
import com.arabiyah.app.ui.theme.ArabiyahTextStyles
import com.arabiyah.app.ui.theme.ArabiyahTheme
import com.arabiyah.app.viewmodel.HomeUiState

/**
 * Halaman utama (Beranda) aplikasi Arabiyah.
 */
@Composable
fun HomeScreen(
    uiState: HomeUiState,
    onOpenCategory: (MaterialCategory) -> Unit,
    onContinueLearning: (MaterialCategory?) -> Unit,
    onOpenDictionary: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            HomeGreetingHeader(userName = uiState.userName)
        }

        item {
            LearningProgressCard(summary = uiState.learningSummary)
        }

        item {
            LastStudiedCard(
                summary = uiState.learningSummary,
                onContinueClick = {
                    onContinueLearning(
                        uiState.learningSummary.lastStudiedCategory ?: MaterialCategory.PENGANTAR
                    )
                }
            )
        }

        item {
            DictionaryQuickAccessCard(onClick = onOpenDictionary)
        }

        item {
            Text(
                text = "Kategori Pembelajaran",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        items(
            items = uiState.categories,
            key = { it.id }
        ) { category ->
            MaterialCategoryCard(
                category = category,
                onClick = { onOpenCategory(category) }
            )
        }
    }
}

@Composable
private fun HomeGreetingHeader(userName: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "Assalamu'alaikum,",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = userName,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = "Mari pelajari dasar Nahwu & Sharaf hari ini.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.primaryContainer
        ) {
            Text(
                text = "العَرَبِيَّة",
                style = ArabiyahTextStyles.arabicHeadline,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
            )
        }
    }
}

@Composable
private fun LearningProgressCard(summary: LearningSummary) {
    ArabiyahCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Ringkasan Progress Belajar",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${summary.completedMaterialsCount} dari ${summary.totalMaterialsCount} materi selesai",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            ArabiyahBadge(text = "${summary.progressPercentage}%")
        }

        Spacer(modifier = Modifier.height(14.dp))

        LinearProgressIndicator(
            progress = { summary.progressFraction },
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .clip(RoundedCornerShape(8.dp)),
            color = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.primaryContainer
        )
    }
}

@Composable
private fun LastStudiedCard(
    summary: LearningSummary,
    onContinueClick: () -> Unit
) {
    ArabiyahCard {
        ArabiyahBadge(
            text = if (summary.lastStudiedMaterialTitle != null) {
                "Materi Terakhir"
            } else {
                "Mulai Belajar"
            },
            isAccent = true
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = summary.lastStudiedMaterialTitle ?: "Pengenalan Ilmu Nahwu & Sharaf",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = if (summary.lastStudiedMaterialTitle != null) {
                "Lanjutkan membaca materi terakhir yang kamu pelajari."
            } else {
                "Belum ada materi selesai. Mulai dari kategori Pengantar agar pondasi bahasamu kuat."
            },
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(14.dp))
        ArabiyahPrimaryButton(
            text = if (summary.lastStudiedMaterialTitle != null) {
                "Lanjutkan Materi"
            } else {
                "Mulai Belajar Sekarang"
            },
            onClick = onContinueClick
        )
    }
}

@Composable
private fun DictionaryQuickAccessCard(onClick: () -> Unit) {
    ArabiyahCard(
        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.secondary
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_dictionary),
                    contentDescription = "Kamus Istilah",
                    tint = MaterialTheme.colorScheme.onSecondary,
                    modifier = Modifier
                        .padding(10.dp)
                        .size(24.dp)
                )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Kamus Istilah Nahwu & Sharaf",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "Cari arti istilah, tulisan Arab, dan transliterasinya.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                painter = painterResource(id = R.drawable.ic_chevron_right),
                contentDescription = "Buka Kamus",
                tint = MaterialTheme.colorScheme.onSecondaryContainer,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

@Composable
private fun MaterialCategoryCard(
    category: MaterialCategory,
    onClick: () -> Unit
) {
    ArabiyahCard(onClick = onClick) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = category.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    ArabiyahBadge(text = "${category.topicCount} materi")
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = category.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = category.arabicLabel,
                    style = ArabiyahTextStyles.arabicBody,
                    color = MaterialTheme.colorScheme.primary
                )
                Icon(
                    painter = painterResource(id = R.drawable.ic_chevron_right),
                    contentDescription = "Buka kategori ${category.title}",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    ArabiyahTheme {
        HomeScreen(
            uiState = HomeUiState(userName = "Ananda Rasya"),
            onOpenCategory = {},
            onContinueLearning = {},
            onOpenDictionary = {}
        )
    }
}
