package com.dev.groomi.shared.ui.components.misc
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private data class TermsSection(
    val title: String,
    val content: String
)

@Composable
fun TOSContent(
    modifier: Modifier = Modifier
) {
    val termsSections = listOf(
        TermsSection(
            title = "1. Acceptance of Terms",
            content = """
                By accessing or using Groomr, you agree to be bound by these Terms of Service.
                If you do not agree with these terms, you should discontinue use of the application.
            """.trimIndent()
        ),
        TermsSection(
            title = "2. Account Responsibilities",
            content = """
                Users are responsible for maintaining the confidentiality of their account credentials
                and for all activities conducted through their accounts.

                You agree to provide accurate and up-to-date information when creating and maintaining
                your account. You must notify us of any unauthorized access to your account.
            """.trimIndent()
        ),
        TermsSection(
            title = "3. Business Accounts and Access",
            content = """
                Groomr provides tools for managing grooming businesses, employees, customers,
                pets, services, and appointments.

                Business owners and authorized managers are responsible for managing employee
                access and ensuring that users are assigned appropriate permissions.

                Users may only access business information and functionality for which they
                have been authorized.
            """.trimIndent()
        ),
        TermsSection(
            title = "4. Customer and Pet Information",
            content = """
                Users are responsible for ensuring that customer and pet information entered
                into Groomr is accurate and handled appropriately.

                You agree to obtain any necessary permissions before collecting, storing,
                or managing customer information through the application.

                Groomr should not be used to store information that you are not authorized
                to collect or manage.
            """.trimIndent()
        ),
        TermsSection(
            title = "5. Appointments and Services",
            content = """
                Groomr provides scheduling and appointment management functionality.

                Businesses are responsible for maintaining accurate service descriptions,
                pricing, availability, appointment details, and customer communications.

                Groomr does not guarantee that customers or employees will fulfill scheduled
                appointments or service commitments.
            """.trimIndent()
        ),
        TermsSection(
            title = "6. Acceptable Use",
            content = """
                You agree not to:

                • Use Groomr for unlawful activities.
                • Attempt to gain unauthorized access to accounts or business information.
                • Interfere with the availability or security of the application.
                • Upload malicious content or misuse application functionality.
                • Misrepresent your identity or authorization.
                
                We reserve the right to investigate suspected misuse and take appropriate action.
            """.trimIndent()
        ),
        TermsSection(
            title = "7. Service Availability",
            content = """
                We strive to maintain the availability and reliability of Groomr but cannot
                guarantee uninterrupted service.

                Features may be modified, updated, temporarily unavailable, or discontinued
                as the application evolves.
            """.trimIndent()
        ),
        TermsSection(
            title = "8. Account Suspension and Termination",
            content = """
                We reserve the right to restrict, suspend, or terminate access to Groomr
                when necessary to address violations of these terms, security concerns,
                or misuse of the application.

                Users may discontinue their use of Groomr in accordance with applicable
                account management procedures.
            """.trimIndent()
        ),
        TermsSection(
            title = "9. Limitation of Liability",
            content = """
                To the extent permitted by applicable law, Groomr and its operators shall
                not be liable for indirect, incidental, special, or consequential damages
                arising from the use of or inability to use the application.

                Groomr is provided on an as-available basis without guarantees that every
                feature will operate without interruption or error.
            """.trimIndent()
        ),
        TermsSection(
            title = "10. Changes to These Terms",
            content = """
                We may update these Terms of Service as Groomr evolves.

                Updated terms will be made available through the application. Continued
                use of Groomr following applicable updates constitutes acceptance of
                the revised terms where permitted by law.
            """.trimIndent()
        ),
        TermsSection(
            title = "11. Contact Information",
            content = """
                If you have questions regarding these Terms of Service, please contact:

                NerdTree Development

                Email: support@nerdtree.dev
            """.trimIndent()
        )
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {

        // Document Header
        Column(
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "Terms of Service",
                style = MaterialTheme.typography.headlineSmall
            )

            Text(
                text = "Effective Date: December 28, 2026",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            HorizontalDivider(
                modifier = Modifier.padding(top = 12.dp)
            )
        }

        // Introduction
        Text(
            text = """
                Welcome to Groomr. These Terms of Service govern your access to and use
                of the Groomr application and its associated services.

                Please review these terms carefully before using the application.
            """.trimIndent(),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        // Terms Sections
        termsSections.forEach { section ->

            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = section.title,
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = section.content,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        HorizontalDivider()

        Text(
            text = "© 2026 NerdTree Development. All rights reserved.",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
