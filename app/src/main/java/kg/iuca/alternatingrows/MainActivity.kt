package kg.iuca.alternatingrows

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 48.dp, start = 16.dp, end = 16.dp, bottom = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Демидов Иван, IT-124",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Greeting(
                        words = listOf("HELLO", "WORLD", "KOTLIN", "ANDROID", "DEMIDOV", "IVAN")
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(words: List<String>, modifier: Modifier = Modifier) {
    // Для каждой чётной строки (2-я, 4-я, ...) заранее случайно выбираем,
    // какие буквы будут жёлтыми. remember — чтобы выбор не менялся при перерисовке.
    val yellowIndices = remember(words) {
        words.mapIndexed { index, word ->
            val isEvenRow = (index + 1) % 2 == 0
            if (isEvenRow) {
                val count = Random.nextInt(2, maxOf(3, word.length / 2 + 1))
                word.indices.shuffled().take(count).toSet()
            } else {
                emptySet()
            }
        }
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        words.forEachIndexed { rowIndex, word ->
            val isEvenRow = (rowIndex + 1) % 2 == 0

            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                word.forEachIndexed { charIndex, ch ->
                    val boxColor = when {
                        !isEvenRow -> MaterialTheme.colorScheme.primary       // нечётная строка
                        charIndex in yellowIndices[rowIndex] -> Color.Yellow  // случайная жёлтая буква
                        else -> Color.Gray                                    // чётная строка
                    }
                    val textColor = if (!isEvenRow) {
                        MaterialTheme.colorScheme.onPrimary
                    } else {
                        Color.Black
                    }

                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .background(boxColor),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = ch.toString(),
                            textAlign = TextAlign.Center,
                            color = textColor,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                    }
                }
            }
        }
    }
}