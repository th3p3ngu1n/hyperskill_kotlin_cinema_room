package com.local.cinema.model

import java.util.UUID

data class ReturnTicketRequest(
    val token: UUID
)