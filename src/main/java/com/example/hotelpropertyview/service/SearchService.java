package com.example.hotelpropertyview.service;

import com.example.hotelpropertyview.dto.request.HotelSearchRequest;
import com.example.hotelpropertyview.dto.response.HotelShortResponse;

import java.util.List;

public interface SearchService {
    List<HotelShortResponse> searchHotels(HotelSearchRequest hotelSearchRequest);
}
