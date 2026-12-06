package com.dev.groomi.pets.dto.read

import java.util.UUID

data class ReadPetRequest(val id: UUID?, val groomerToken: String)
