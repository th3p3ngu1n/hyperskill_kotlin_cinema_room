package com.local.cinema.model

import java.util.UUID

data class PurchaseTicketResponse(
    val token: UUID,
    val ticket: Seat
)