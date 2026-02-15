package com.example.hotelpropertyview.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Schema(description = "Contact information")
public record ContactsRequest(
        @Schema(
                description = "Contact phone number",
                example = "+44 20 7946 0958"
        )
        @NotBlank
        @Pattern(
                regexp = "^\\+?[0-9\\s\\-()]{7,20}$",
                message = "Invalid phone number"
        )
        String phone,

        @Schema(
                description = "Contact email address",
                example = "info@hotel.com"
        )
        @NotBlank
        @Email(message = "Invalid email format")
        String email
) {
}