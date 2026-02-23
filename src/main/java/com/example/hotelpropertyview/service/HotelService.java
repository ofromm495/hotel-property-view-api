package com.example.hotelpropertyview.service;

import com.example.hotelpropertyview.dto.request.CreateHotelRequest;
import com.example.hotelpropertyview.dto.response.HotelDetailsResponse;
import com.example.hotelpropertyview.dto.response.HotelShortResponse;

import java.util.List;
import java.util.Set;

public interface HotelService {
    List<HotelShortResponse> getAllHotels();
    HotelDetailsResponse getHotelById(Long hotelId);
    HotelShortResponse createHotel(CreateHotelRequest createHotelRequest);
    void addAmenities(Long hotelId, Set<String> addAmenitiesRequest);
}
