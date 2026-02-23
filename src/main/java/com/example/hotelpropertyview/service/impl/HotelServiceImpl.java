package com.example.hotelpropertyview.service.impl;

import com.example.hotelpropertyview.dto.request.CreateHotelRequest;
import com.example.hotelpropertyview.dto.response.HotelDetailsResponse;
import com.example.hotelpropertyview.dto.response.HotelShortResponse;
import com.example.hotelpropertyview.exception.HotelNotFoundException;
import com.example.hotelpropertyview.mapper.HotelMapper;
import com.example.hotelpropertyview.model.Amenity;
import com.example.hotelpropertyview.model.Hotel;
import com.example.hotelpropertyview.repository.AmenityRepository;
import com.example.hotelpropertyview.repository.HotelRepository;
import com.example.hotelpropertyview.service.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HotelServiceImpl implements HotelService {
    private final HotelRepository hotelRepository;
    private final AmenityRepository amenityRepository;
    private final HotelMapper hotelMapper;

    @Override
    public List<HotelShortResponse> getAllHotels() {
        return hotelRepository.findAllWithDetails()
                .stream()
                .map(hotelMapper::toHotelShortResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    @Override
    public HotelDetailsResponse getHotelById(Long hotelId) {
        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new HotelNotFoundException("Hotel with this id not found " + hotelId));

        return hotelMapper.toHotelDetailsResponse(hotel);
    }

    @Transactional
    @Override
    public HotelShortResponse createHotel(CreateHotelRequest createHotelRequest) {
        Hotel hotel = hotelMapper.toEntity(createHotelRequest);
        return hotelMapper.toHotelShortResponse(hotelRepository.save(hotel));
    }

    @Transactional
    @Override
    public void addAmenities(Long hotelId, Set<String> amenitiesNames) {
        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new HotelNotFoundException("Hotel with this id not found " + hotelId));

        Set<Amenity> amenities = amenitiesNames.stream()
                .map(name -> amenityRepository.findByName(name)
                        .orElseGet(() -> amenityRepository.save(
                                Amenity.builder().name(name).build()
                        ))
                )
                .collect(Collectors.toSet());

        hotel.getAmenities().addAll(amenities);
        hotelRepository.save(hotel);
    }
}
