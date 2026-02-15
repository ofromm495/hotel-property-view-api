package com.example.hotelpropertyview.dto.request;

public record HotelSearchRequest(
        String name,
        String brand,
        String city,
        String country,
        String amenity
) {
}