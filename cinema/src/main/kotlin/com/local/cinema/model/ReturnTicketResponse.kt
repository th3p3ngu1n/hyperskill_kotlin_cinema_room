package com.local.cinema.model

import com.fasterxml.jackson.annotation.JsonProperty

data class ReturnTicketResponse(
    @JsonProperty("returned_ticket")
    val returnedTicket : Seat
)