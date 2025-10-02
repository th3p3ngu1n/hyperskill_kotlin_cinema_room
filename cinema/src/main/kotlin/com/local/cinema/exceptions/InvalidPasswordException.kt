package com.local.cinema.exceptions

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ResponseStatus

@ResponseStatus(HttpStatus.UNAUTHORIZED)
class InvalidPasswordException(message: String = "The password is wrong!"): SecurityException(message)