package com.example.hotelpropertyview.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalTime;

@Schema(description = "Arrival and departure time information")
public record ArrivalTimeRequest(
        @Schema(
                description = "Check-in time",
                example = "14:00",
                format = "HH:mm"
        )
        @JsonFormat(pattern = "HH:mm")
        LocalTime checkIn,

        @Schema(
                description = "Check-out time",
                example = "11:00",
                format = "HH:mm",
                nullable = true
        )
        @JsonFormat(pattern = "HH:mm")
        LocalTime checkOut
) {
}
