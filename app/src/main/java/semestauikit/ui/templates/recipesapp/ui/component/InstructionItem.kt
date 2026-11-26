package com.semestalabs.semestauikit.ui.templates.recipesapp.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.templates.recipesapp.data.Instruction
import com.semestalabs.semestauikit.ui.templates.recipesapp.data.recipes
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.theme.SemestaRecipeAppTheme


@Composable
fun InstructionItem(
    modifier: Modifier = Modifier,
    instruction: Instruction) {

    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .background(MaterialTheme.colorScheme.surface)
            .heightIn(min = 64.dp)
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Text(
            text = instruction.step.toString(),
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f),
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier
                .size(32.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.surfaceContainerHigh)
                .wrapContentHeight(Alignment.CenterVertically)
        )

        Text(
            text = instruction.description,
            style = MaterialTheme.typography.bodyMedium,
            color = contentColorFor(MaterialTheme.colorScheme.surface)
        )
    }
}

@PreviewLightDark
@Composable
private fun InstructionItemPreview() {
    SemestaRecipeAppTheme{
        InstructionItem(instruction = recipes[0].instructions[0])
    }

}