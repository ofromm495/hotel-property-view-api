package com.example.hotelpropertyview.repository.custom.impl;

import com.example.hotelpropertyview.dto.request.HotelSearchRequest;
import com.example.hotelpropertyview.model.*;
import com.example.hotelpropertyview.repository.HotelRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;

import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest(includeFilters = @ComponentScan.Filter(Repository.class))
class HotelRepositoryIntegrationTest {

    @Autowired
    private HotelRepository hotelRepository;

    @Autowired
    private TestEntityManager entityManager;

    @BeforeEach
    void setUp() {
        Amenity wifi = Amenity.builder()
                .name("Free WiFi")
                .build();
        entityManager.persist(wifi);

        Address address = Address.builder()
                .houseNumber(9)
                .street("Pobediteley Avenue")
                .city("Minsk")
                .country("Belarus")
                .postCode("220004")
                .build();
        entityManager.persist(address);

        Contacts contacts = Contacts.builder()
                .phone("+375 17 309-80-00")
                .email("doubletreeminsk.info@hilton.com")
                .build();
        entityManager.persist(contacts);

        ArrivalTime arrivalTime = ArrivalTime.builder()
                .checkIn(LocalTime.of(14, 0))
                .checkOut(LocalTime.of(12, 0))
                .build();
        entityManager.persist(arrivalTime);

        Hotel hotel = Hotel.builder()
                .name("DoubleTree by Hilton")
                .brand("Hilton")
                .description("The DoubleTree by Hilton Hotel Minsk offers 193 luxurious rooms...")
                .address(address)
                .contacts(contacts)
                .arrivalTime(arrivalTime)
                .amenities(new HashSet<>(Set.of(wifi)))
                .build();

        entityManager.persist(hotel);
        entityManager.flush();
    }

    @Test
    @DisplayName("Should return matching hotels for given city and amenity")
    void whenSearchByCityAndAmenity_thenReturnMatchingHotels() {
        HotelSearchRequest request = new HotelSearchRequest(
                null,
                null,
                "Minsk",
                null,
                "Free WiFi"
        );
        PageRequest pageable = PageRequest.of(0, 10);

        Page<Hotel> result = hotelRepository.findByParams(request, pageable);

        assertEquals(1, result.getTotalElements());
        assertEquals("DoubleTree by Hilton", result.getContent().get(0).getName());
        assertEquals("Minsk", result.getContent().get(0).getAddress().getCity());
    }

    @Test
    @DisplayName("Should return empty page when city has no hotels")
    void whenSearchByCityNotExisting_thenReturnEmptyPage() {
        HotelSearchRequest request = new HotelSearchRequest(
                null,
                null,
                "London",
                null,
                null);

        Page<Hotel> result = hotelRepository.findByParams(request, PageRequest.of(0, 10));

        assertEquals(0, result.getTotalElements());
    }
}