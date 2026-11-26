package com.semestalabs.semestauikit.utils

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.core.EaseIn
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideIn
import androidx.compose.ui.unit.IntOffset

fun fadeInTransition(): EnterTransition {
    return fadeIn(
        animationSpec = tween(
            300, easing = LinearEasing
        )
    )
}

fun slideInTransition(): EnterTransition {
    return slideIn(
        animationSpec = tween(
            300, easing = EaseIn
        ),
        initialOffset = { fullSize ->
            IntOffset(fullSize.width, 0)
        }
    )
}
