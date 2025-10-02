package com.local.cinema.config

import com.local.cinema.exceptions.ExpiredTokenException
import com.local.cinema.exceptions.SeatNotAvailableException
import com.local.cinema.exceptions.SeatNotFoundException
import com.local.cinema.model.CustomErrorMessage
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler

@ControllerAdvice
class ControllerExceptionHandler {
    @ExceptionHandler
    fun handleSeatNotFoundException(e: SeatNotFoundException): ResponseEntity<CustomErrorMessage> {
        val body = CustomErrorMessage(e.message ?: "The number of a row or a column is out of bounds!")
        return ResponseEntity(body, HttpStatus.BAD_REQUEST)
    }

    @ExceptionHandler
    fun handleSeatNotAvailableException(e: SeatNotAvailableException): ResponseEntity<CustomErrorMessage> {
        val body = CustomErrorMessage(e.message ?: "The ticket has already been purchased!")
        return ResponseEntity(body, HttpStatus.BAD_REQUEST)
    }

    @ExceptionHandler
    fun handleExpiredTokenException(e: ExpiredTokenException): ResponseEntity<CustomErrorMessage> {
        val body = CustomErrorMessage(e.message ?: "Wrong token!")
        return ResponseEntity(body, HttpStatus.BAD_REQUEST)
    }
}