package com.dev.groomi.services.dto.update

import java.util.UUID

data class UpdateServiceRequest(
    val serviceId: UUID,
    val name: String,
    val description: String,
    val price: String,
    val duration: String,
    val isActive: Boolean,
    val groomerToken: String
    )

//private UUID serviceId;
//private String name;
//private String description;
//private BigDecimal price;
//private Integer duration;
//private Boolean isActive;
//private String groomerToken;


