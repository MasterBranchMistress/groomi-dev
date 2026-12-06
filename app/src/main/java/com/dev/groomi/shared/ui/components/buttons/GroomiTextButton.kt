package com.dev.groomi.shared.ui.components.buttons

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.dev.groomi.ui.theme.Amethyst
import com.dev.groomi.ui.theme.Dimensions
import com.dev.groomi.ui.theme.LavenderGrey
import com.dev.groomi.ui.theme.RoyalOrchid

@Composable
fun GroomiTextButton(buttonText: String, temporaryText: String = "", onClick: () -> Unit, isLoading: Boolean =  false){
    TextButton(
        onClick = onClick,
        shape = RoundedCornerShape(Dimensions.ButtonCornerRadius),
        colors = ButtonDefaults.buttonColors(
            contentColor = RoyalOrchid,
            containerColor = Color.Transparent,
        ),
        modifier = Modifier
            .height(Dimensions.ButtonHeight)
            .fillMaxWidth(),
        enabled = !isLoading
    ) {
        Text(buttonText)
    }
}