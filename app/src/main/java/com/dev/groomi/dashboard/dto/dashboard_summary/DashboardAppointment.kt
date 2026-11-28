package com.dev.groomi.dashboard.dto.dashboard_summary

data class DashboardAppointment(
    val id: String,
    val customerName: String,
    val petName: String,
    val service: String,
    val time: String,
    val status: AppointmentStatus
)