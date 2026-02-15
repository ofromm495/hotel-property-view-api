package com.example.hotelpropertyview.service.strategy.impl;

import com.example.hotelpropertyview.dto.HistogramEntry;
import com.example.hotelpropertyview.repository.HotelRepository;
import com.example.hotelpropertyview.service.strategy.HistogramStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.stream.Collectors;

@Component("amenities")
@RequiredArgsConstructor
public class AmenitiesStrategy implements HistogramStrategy {
    private final HotelRepository hotelRepository;

    @Override
    public Map<String, Long> calculate() {
        return hotelRepository.countByAmenities().stream()
                .collect(Collectors.toMap(HistogramEntry::key, HistogramEntry::count));
    }
}