package com.example.hotelpropertyview.repository.custom;

import com.example.hotelpropertyview.dto.request.HotelSearchRequest;
import com.example.hotelpropertyview.model.Hotel;

import java.util.List;

public interface HotelRepositoryCustom {
    List<Hotel> findByParams(HotelSearchRequest hotelSearchRequest);
}
