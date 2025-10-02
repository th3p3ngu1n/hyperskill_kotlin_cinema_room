package com.local.cinema.service

import com.local.cinema.exceptions.ExpiredTokenException
import com.local.cinema.exceptions.SeatNotAvailableException
import com.local.cinema.exceptions.SeatNotFoundException
import com.local.cinema.model.CinemaRoom
import com.local.cinema.model.PurchaseTicketRequest
import com.local.cinema.model.PurchaseTicketResponse
import com.local.cinema.model.ReturnTicketRequest
import com.local.cinema.model.ReturnTicketResponse
import com.local.cinema.model.Seat
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class CinemaService {
    companion object {
        const val TOTAL_ROWS = 9
        const val TOTAL_COLUMNS = 9
        private val cinema = CinemaRoom(TOTAL_ROWS, TOTAL_COLUMNS)
        private val purchasedTickets = mutableListOf<PurchaseTicketResponse>()
    }

    fun getAvailableSeats(): CinemaRoom = cinema

    fun purchaseSeat(request: PurchaseTicketRequest): PurchaseTicketResponse {
        if (request.row !in 1..TOTAL_ROWS || request.column !in 1..TOTAL_COLUMNS) {
            throw SeatNotFoundException()
        }

        val purchasedSeat: Seat = cinema.availableSeats.firstOrNull {
            it.row == request.row
            && it.column == request.column
            && it.isAvailable
        }?: throw SeatNotAvailableException()

        purchasedSeat.isAvailable = false

        val purchasedTicket = PurchaseTicketResponse(
            token = UUID.randomUUID(), ticket = purchasedSeat
        )

        purchasedTickets.add(purchasedTicket)

        return purchasedTicket
    }

    fun returnTicket(request: ReturnTicketRequest): ReturnTicketResponse {
        val returnedTicket = purchasedTickets.firstOrNull {
            it.token == request.token
        } ?: throw ExpiredTokenException()

        purchasedTickets.remove(returnedTicket)

        returnedTicket.ticket.isAvailable = true

        return ReturnTicketResponse(returnedTicket.ticket)
    }
}