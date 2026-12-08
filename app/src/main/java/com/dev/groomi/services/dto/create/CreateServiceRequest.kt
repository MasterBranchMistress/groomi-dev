package com.dev.groomi.services.dto.create

import java.math.BigDecimal
import java.util.UUID

data class CreateServiceRequest(
    val businessId: UUID,
    val name: String,
    val description: String,
    val price: String,
    val duration: String,
    val isActive: Boolean,
    val groomerToken: String
) {
}
//"businessId": "211a2e38-f350-49af-ba42-5430110afad5",
//
//    "name": "Flea & Tick Treatment",
//
//    "description": "Specialized cleansing treatment to help remove fleas and ticks",
//
//    "price": 30.00,
//
//    "duration": 30,
//
//    "isActive": true,
//
//    "groomerToken": "{{mbmToken}}"

