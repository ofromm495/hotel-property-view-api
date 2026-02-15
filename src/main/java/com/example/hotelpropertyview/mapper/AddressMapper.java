package com.example.hotelpropertyview.mapper;

import com.example.hotelpropertyview.dto.request.AddressRequest;
import com.example.hotelpropertyview.dto.response.AddressResponse;
import com.example.hotelpropertyview.model.Address;
import org.springframework.stereotype.Component;

@Component
public class AddressMapper {
    public Address toEntity(AddressRequest request) {
        return Address.builder()
                .houseNumber(request.houseNumber())
                .street(request.street())
                .city(request.city())
                .country(request.country())
                .postCode(request.postCode())
                .build();
    }

    public AddressResponse toResponse(Address address) {
        return new AddressResponse(
                address.getHouseNumber(),
                address.getStreet(),
                address.getCity(),
                address.getCountry(),
                address.getPostCode()
        );
    }
}
