package com.example.hotelpropertyview.repository.custom;

import com.example.hotelpropertyview.dto.request.HotelSearchRequest;
import com.example.hotelpropertyview.model.Hotel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface HotelRepositoryCustom {
    Page<Hotel> findByParams(HotelSearchRequest hotelSearchRequest, Pageable pageable);
}
