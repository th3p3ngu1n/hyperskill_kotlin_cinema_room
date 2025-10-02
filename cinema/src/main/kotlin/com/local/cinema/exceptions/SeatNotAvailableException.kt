package com.local.cinema.exceptions

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ResponseStatus

@ResponseStatus(code = HttpStatus.BAD_REQUEST)
class SeatNotAvailableException(
    message: String = "The ticket has been already purchased!"
): NullPointerException(message)