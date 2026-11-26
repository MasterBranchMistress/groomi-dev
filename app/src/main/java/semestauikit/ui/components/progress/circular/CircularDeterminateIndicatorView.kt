package com.semestalabs.semestauikit.ui.components.progress.circular


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun CircularDeterminateIndicatorView() {

    var currentProgress by remember { mutableFloatStateOf(0f) }
    var loading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope() // Create a coroutine scope

    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Button(
            onClick = {
                loading = true
                scope.launch {
                    loadProgress { progress ->
                        currentProgress = progress
                    }
                    loading = false
                }
            },
            enabled = !loading
        ) {
            Text(text = if (loading) "Loading..." else "Run Progress")
        }

        CircularProgressIndicator(
            progress = { currentProgress },
            strokeCap = ProgressIndicatorDefaults.CircularDeterminateStrokeCap
        )

    }

}

private suspend fun loadProgress(updateProgress: (Float) -> Unit) {
    for (i in 1..100) {
        updateProgress(i.toFloat() / 100)
        delay(100)
    }
}



@Preview
@Composable
private fun CircularDeterminateIndicatorPreview() {
    SemestaUIKitTheme {
        Surface {
            CircularDeterminateIndicatorView()
        }
    }
}