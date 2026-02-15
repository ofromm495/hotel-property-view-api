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
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class HotelServiceImplTest {

    @Mock
    private HotelRepository hotelRepository;

    @Mock
    private AmenityRepository amenityRepository;

    @Mock
    private HotelMapper hotelMapper;

    @InjectMocks
    private HotelServiceImpl hotelService;

    @Test
    @DisplayName("Should return page of short responses for all hotels")
    void whenGetAllHotels_thenReturnPageOfShortResponses() {
        Pageable pageable = PageRequest.of(0, 10);
        Hotel hotel = new Hotel();
        HotelShortResponse shortResponse = new HotelShortResponse(UUID.randomUUID(), "Name", "Desc", "Addr", "Phone");

        when(hotelRepository.findAllWithDetails(pageable)).thenReturn(new PageImpl<>(List.of(hotel)));
        when(hotelMapper.toHotelShortResponse(hotel)).thenReturn(shortResponse);

        Page<HotelShortResponse> actualPage = hotelService.getAllHotels(pageable);

        assertEquals(1, actualPage.getContent().size());
        assertEquals(shortResponse, actualPage.getContent().get(0));
    }

    @Test
    @DisplayName("Should return hotel details when hotel exists")
    void whenGetHotelByIdExists_thenReturnHotelDetails() {
        UUID id = UUID.randomUUID();
        Hotel hotel = new Hotel();
        HotelDetailsResponse expected = new HotelDetailsResponse(id, "Name", "Desc", "Brand", null, null, null, Set.of());

        when(hotelRepository.findById(id)).thenReturn(Optional.of(hotel));
        when(hotelMapper.toHotelDetailsResponse(hotel)).thenReturn(expected);

        HotelDetailsResponse actual = hotelService.getHotelById(id);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Should throw exception when hotel not found by ID")
    void whenGetHotelByIdNotExists_thenThrowHotelNotFoundException() {
        UUID id = UUID.randomUUID();
        when(hotelRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(HotelNotFoundException.class, () -> hotelService.getHotelById(id));
    }

    @Test
    @DisplayName("Should save hotel and return short response")
    void whenCreateHotel_thenSaveAndReturnShortResponse() {
        CreateHotelRequest request = mock(CreateHotelRequest.class);
        Hotel hotel = new Hotel();
        HotelShortResponse expected = new HotelShortResponse(UUID.randomUUID(), "Name", "Desc", "Addr", "Phone");

        when(hotelMapper.toEntity(request)).thenReturn(hotel);
        when(hotelRepository.save(hotel)).thenReturn(hotel);
        when(hotelMapper.toHotelShortResponse(hotel)).thenReturn(expected);

        HotelShortResponse actual = hotelService.createHotel(request);

        assertEquals(expected, actual);
        verify(hotelRepository).save(hotel);
    }

    @Test
    @DisplayName("Should update hotel with new and existing amenities")
    void whenAddAmenities_thenUpdateHotelWithNewAndExistingAmenities() {
        UUID id = UUID.randomUUID();
        Hotel hotel = new Hotel();
        hotel.setAmenities(new HashSet<>());

        Set<String> names = Set.of("WiFi", "Parking");
        Amenity existingAmenity = Amenity.builder().name("WiFi").build();
        Amenity newAmenity = Amenity.builder().name("Parking").build();

        when(hotelRepository.findById(id)).thenReturn(Optional.of(hotel));

        when(amenityRepository.findByName("WiFi")).thenReturn(Optional.of(existingAmenity));
        when(amenityRepository.findByName("Parking")).thenReturn(Optional.empty());
        when(amenityRepository.save(any(Amenity.class))).thenReturn(newAmenity);

        hotelService.addAmenities(id, names);

        assertEquals(2, hotel.getAmenities().size());
        verify(hotelRepository).save(hotel);
        verify(amenityRepository, times(1)).save(any(Amenity.class)); // only for parking
    }
}