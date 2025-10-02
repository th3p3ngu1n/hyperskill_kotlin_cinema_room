package com.local.cinema.model

import com.fasterxml.jackson.annotation.JsonProperty

data class CinemaRoom(
    @JsonProperty("total_rows")
    val totalRows: Int,
    @JsonProperty("total_columns")
    val totalColumns: Int,
    @JsonProperty("available_seats")
    val availableSeats: List<Seat> = buildList {
        for (row in 1..totalRows) {
            for (col in 1..totalColumns) {
                add(Seat(row, col))
            }
        }
    },
)