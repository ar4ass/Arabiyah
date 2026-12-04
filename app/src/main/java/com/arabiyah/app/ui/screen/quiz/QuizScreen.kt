package com.arabiyah.app.ui.screen.quiz

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.arabiyah.app.ui.components.ArabiyahBadge
import com.arabiyah.app.ui.components.ArabiyahCard
import com.arabiyah.app.ui.theme.ArabiyahTheme

/**
 * Halaman Kuis (menu ke-3 pada Bottom Navigation Bar).
 * Soal pilihan ganda, penilaian otomatis, pembahasan, dan riwayat skor akan dibangun pada Tahap 6.
 */
@Composable
fun QuizScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Column {
            Text(
                text = "Kuis Evaluasi",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Uji pemahaman Nahwu dan Sharaf setelah membaca materi.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        ArabiyahCard {
            ArabiyahBadge(text = "Segera di Tahap 6", isAccent = true)
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Kuis Pilihan Ganda & Pembahasan",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Sistem kuis pilihan ganda berdasarkan materi, penilaian otomatis, halaman pembahasan jawaban, dan penyimpanan hasil kuis ke akun pengguna akan dibuat pada Tahap 6.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun QuizScreenPreview() {
    ArabiyahTheme {
        QuizScreen()
    }
}
