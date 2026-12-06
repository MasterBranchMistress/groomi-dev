package com.dev.groomi.pets.dto.delete

import java.util.UUID

data class DeletePetRequest(val petId: UUID, val groomerToken: String)

//public class DeletePetRequest {
//    private UUID petId;
//    private String groomerToken;
//}


