package com.example.hotelpropertyview.dto.response;

import java.util.Set;
import java.util.UUID;

public record HotelDetailsResponse(
        UUID id,
        String name,
        String description,
        String brand,
        AddressResponse address,
        ContactsResponse contacts,
        ArrivalTimeResponse arrivalTime,
        Set<String> amenities
) {
}