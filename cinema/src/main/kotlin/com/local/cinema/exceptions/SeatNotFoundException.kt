package com.local.cinema.exceptions

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ResponseStatus

@ResponseStatus(code = HttpStatus.BAD_REQUEST)
class SeatNotFoundException(
    message: String = "The number of a row or a column is out of bounds!"
) : IndexOutOfBoundsException(message)