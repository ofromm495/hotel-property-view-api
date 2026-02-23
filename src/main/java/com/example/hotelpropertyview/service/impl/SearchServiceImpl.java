package com.example.hotelpropertyview.service.impl;

import com.example.hotelpropertyview.dto.request.HotelSearchRequest;
import com.example.hotelpropertyview.dto.response.HotelShortResponse;
import com.example.hotelpropertyview.mapper.HotelMapper;
import com.example.hotelpropertyview.repository.HotelRepository;
import com.example.hotelpropertyview.service.SearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SearchServiceImpl implements SearchService {
    private final HotelRepository hotelRepository;
    private final HotelMapper hotelMapper;

    @Transactional(readOnly = true)
    @Override
    public List<HotelShortResponse> searchHotels(HotelSearchRequest hotelSearchRequest) {
        return hotelRepository.findByParams(hotelSearchRequest)
                .stream()
                .map(hotelMapper::toHotelShortResponse)
                .toList();
    }
}