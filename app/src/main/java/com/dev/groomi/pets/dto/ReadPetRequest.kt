package com.dev.groomi.pets.dto

import java.util.UUID

data class ReadPetRequest(val id: UUID?, val groomerToken: String)
