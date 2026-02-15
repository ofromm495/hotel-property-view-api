package com.example.hotelpropertyview.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Schema(description = "Address information")
public record AddressRequest(
        @Schema(description = "House number", example = "221")
        @NotNull
        @Positive
        Integer houseNumber,

        @Schema(example = "Baker Street")
        @NotBlank
        @Size(max = 255)
        String street,

        @Schema(example = "London")
        @NotBlank
        @Size(max = 100)
        String city,

        @Schema(example = "United Kingdom")
        @NotBlank
        @Size(max = 100)
        String country,

        @Schema(example = "NW1 6XE")
        @NotBlank
        @Size(max = 20)
        String postCode
) {
}