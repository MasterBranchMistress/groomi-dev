package com.dev.groomi.business.ui.components.team

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.dev.groomi.business.dto.dropdown.GroomerDropdownOption
import java.util.UUID

@Composable
fun BusinessTeamSection(
    members: List<GroomerDropdownOption>,
    onEmployeeClick: (UUID) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Team",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )

        if (members.isEmpty()) {
            Text(
                text = "No team members have been added yet.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        } else {
            members.forEach { member ->
                TeamMemberCard(
                    groomer = member,
                    onCall = {},
                    onMessage = {},
                    onEmployeeClick = onEmployeeClick,
                )
            }
        }
    }
}