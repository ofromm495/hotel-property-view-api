package com.example.hotelpropertyview.service;

import com.example.hotelpropertyview.dto.request.CreateHotelRequest;
import com.example.hotelpropertyview.dto.response.HotelDetailsResponse;
import com.example.hotelpropertyview.dto.response.HotelShortResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Set;
import java.util.UUID;

public interface HotelService {
    Page<HotelShortResponse> getAllHotels(Pageable pageable);
    HotelDetailsResponse getHotelById(UUID hotelId);
    HotelShortResponse createHotel(CreateHotelRequest createHotelRequest);
    void addAmenities(UUID hotelId, Set<String> addAmenitiesRequest);
}
