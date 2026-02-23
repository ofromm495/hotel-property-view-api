package com.example.hotelpropertyview.mapper;

import com.example.hotelpropertyview.dto.request.CreateHotelRequest;
import com.example.hotelpropertyview.dto.response.HotelShortResponse;
import com.example.hotelpropertyview.dto.response.HotelDetailsResponse;
import com.example.hotelpropertyview.model.Amenity;
import com.example.hotelpropertyview.model.Hotel;
import com.example.hotelpropertyview.util.AddressUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class HotelMapper {
    private final AddressMapper addressMapper;
    private final ContactMapper contactMapper;
    private final ArrivalMapper arrivalMapper;

    public Hotel toEntity(CreateHotelRequest createHotelRequest) {
        return Hotel.builder()
                .name(createHotelRequest.name())
                .description(createHotelRequest.description())
                .brand(createHotelRequest.brand())
                .address(addressMapper.toEntity(createHotelRequest.address()))
                .contacts(contactMapper.toEntity(createHotelRequest.contacts()))
                .arrivalTime(
                        createHotelRequest.arrivalTime() != null
                                ? arrivalMapper.toEntity(createHotelRequest.arrivalTime())
                                : null
                )
                .build();
    }

    public HotelShortResponse toHotelShortResponse(Hotel hotel) {
        return new HotelShortResponse(
                hotel.getId(),
                hotel.getName(),
                hotel.getDescription(),
                AddressUtil.buildFullAddress(hotel.getAddress()),
                hotel.getContacts().getPhone()
        );
    }

    public HotelDetailsResponse toHotelDetailsResponse(Hotel hotel) {
        return new HotelDetailsResponse(
                hotel.getId(),
                hotel.getName(),
                hotel.getDescription(),
                hotel.getBrand(),
                addressMapper.toResponse(hotel.getAddress()),
                contactMapper.toResponse(hotel.getContacts()),
                hotel.getArrivalTime() != null
                        ? arrivalMapper.toResponse(hotel.getArrivalTime())
                        : null,
                hotel.getAmenities()
                        .stream()
                        .map(Amenity::getName)
                        .collect(Collectors.toSet())
        );
    }
}
