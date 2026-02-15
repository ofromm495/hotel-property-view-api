package com.example.hotelpropertyview.util;

import com.example.hotelpropertyview.model.Address;

public final class AddressUtil {

    private AddressUtil() {
    }

    public static String buildFullAddress(Address address) {
        return "%d %s, %s, %s, %s".formatted(
                address.getHouseNumber(),
                address.getStreet(),
                address.getCity(),
                address.getPostCode(),
                address.getCountry()
        );
    }
}
