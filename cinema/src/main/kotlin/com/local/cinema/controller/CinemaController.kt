package com.local.cinema.controller

import com.local.cinema.model.CinemaRoom
import com.local.cinema.model.PurchaseTicketRequest
import com.local.cinema.model.PurchaseTicketResponse
import com.local.cinema.model.ReturnTicketRequest
import com.local.cinema.model.ReturnTicketResponse
import com.local.cinema.service.CinemaService
import org.springframework.http.MediaType
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController

@RestController
class CinemaController(
    private val cinemaService: CinemaService
) {
    @GetMapping("/seats", produces = [MediaType.APPLICATION_JSON_VALUE])
    fun getSeats(): CinemaRoom = cinemaService.getAvailableSeats()

    @PostMapping("/purchase", produces = [MediaType.APPLICATION_JSON_VALUE])
    fun purchaseTicket(@RequestBody request: PurchaseTicketRequest): PurchaseTicketResponse = cinemaService.purchaseSeat(request)

    @PostMapping("/return", produces = [MediaType.APPLICATION_JSON_VALUE])
    fun returnTicket(@RequestBody request: ReturnTicketRequest): ReturnTicketResponse = cinemaService.returnTicket(request)
}