package com.dev.groomi.customers.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp

@Composable
fun CustomerStatsSection() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .padding(horizontal = 16.dp, vertical = 12.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surfaceContainer)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        CustomerStat(
            value = "--",
            label = "Pets",
            modifier = Modifier.weight(1f)
        )

        VerticalDivider(
            modifier = Modifier.height(40.dp),
            thickness = 1.dp
        )

        CustomerStat(
            value = "--",
            label = "Appointments",
            modifier = Modifier.weight(1f)
        )

        VerticalDivider(
            modifier = Modifier.height(40.dp),
            thickness = 1.dp
        )

        CustomerStat(
            value = "--",
            label = "Spent",
            modifier = Modifier.weight(1f)
        )
    }
}

