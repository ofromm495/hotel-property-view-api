package com.example.hotelpropertyview.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Schema(description = "Request to create a new hotel")
public record CreateHotelRequest(
        @Schema(
                description = "Hotel name",
                example = "Hilton Downtown"
        )
        @NotBlank(message = "Name is mandatory")
        @Size(max = 255)
        String name,

        @Schema(
                description = "Hotel description",
                example = "Luxury business hotel in the city center",
                nullable = true
        )
        String description,

        @Schema(
                description = "Hotel brand",
                example = "Hilton"
        )
        @NotBlank(message = "Brand is mandatory")
        @Size(max = 100)
        String brand,

        @Schema(
                description = "Hotel postal address"
        )
        @NotNull(message = "Address is mandatory")
        @Valid
        AddressRequest address,

        @Schema(
                description = "Hotel contact information"
        )
        @NotNull(message = "Contacts are mandatory")
        @Valid
        ContactsRequest contacts,

        @Schema(
                description = "Arrival and departure time information"
        )
        @NotNull(message = "Arrival time is mandatory")
        @Valid
        ArrivalTimeRequest arrivalTime
) {
}