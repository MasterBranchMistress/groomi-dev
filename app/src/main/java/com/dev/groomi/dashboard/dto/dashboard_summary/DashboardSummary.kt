
package com.dev.groomi.dashboard.dto.dashboard_summary

data class DashboardSummary(
    val metrics: List<DashboardMetric> = listOf(
        DashboardMetric(
            "Revenue",
            "$485",
            "Today's earnings"
        ),
        DashboardMetric(
            "Appointments",
            "8",
            "Scheduled today"
        ),
        DashboardMetric(
            "Completed",
            "5",
            "3 remaining"
        ),
        DashboardMetric(
            "Pending",
            "2",
            "Awaiting confirmation"
        )
    ),

    val appointments: List<DashboardAppointment> = listOf(
        DashboardAppointment(
            "1",
            "Sarah Johnson",
            "Max",
            "Full Grooming",
            "9:00 AM",
            AppointmentStatus.COMPLETED
        ),
        DashboardAppointment(
            "2",
            "Michael Davis",
            "Charlie",
            "Bath & Brush",
            "10:30 AM",
            AppointmentStatus.IN_PROGRESS
        ),
        DashboardAppointment(
            "3",
            "Emily Wilson",
            "Bella",
            "Full Grooming",
            "12:00 PM",
            AppointmentStatus.UPCOMING
        ),
        DashboardAppointment(
            "4",
            "James Miller",
            "Rocky",
            "Nail Trimming",
            "2:30 PM",
            AppointmentStatus.UPCOMING
        )
    ),

    val activities: List<DashboardActivity> = listOf(
        DashboardActivity(
            "1",
            "Appointment completed",
            "Max's grooming appointment was completed.",
            "9:45 AM"
        ),
        DashboardActivity(
            "2",
            "New customer added",
            "Sarah Johnson was added to your customers.",
            "Yesterday"
        ),
        DashboardActivity(
            "3",
            "Appointment scheduled",
            "Bella's grooming appointment was booked.",
            "Yesterday"
        )
    )
)
