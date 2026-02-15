package com.example.hotelpropertyview.service;

import com.example.hotelpropertyview.dto.request.HotelSearchRequest;
import com.example.hotelpropertyview.dto.response.HotelShortResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SearchService {
    Page<HotelShortResponse> searchHotels(HotelSearchRequest hotelSearchRequest, Pageable pageable);
}
