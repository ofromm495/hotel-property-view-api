package com.example.hotelpropertyview.dto.response;

import java.util.UUID;

public record HotelShortResponse(
        UUID id,
        String name,
        String description,
        String address,
        String phone
) {
}