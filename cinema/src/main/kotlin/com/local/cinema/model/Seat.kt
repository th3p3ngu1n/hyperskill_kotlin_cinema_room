package com.local.cinema.model

import com.fasterxml.jackson.annotation.JsonIgnore

class Seat (
    val row: Int,
    val column: Int,
    val price: Int = if (row <= 4) 10 else 8,
    @JsonIgnore
    var isAvailable: Boolean = true
)