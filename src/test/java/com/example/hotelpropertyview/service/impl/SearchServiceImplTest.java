package com.example.hotelpropertyview.service.impl;

import com.example.hotelpropertyview.dto.request.HotelSearchRequest;
import com.example.hotelpropertyview.dto.response.HotelShortResponse;
import com.example.hotelpropertyview.mapper.HotelMapper;
import com.example.hotelpropertyview.model.Hotel;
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

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SearchServiceImplTest {

    @Mock
    private HotelRepository hotelRepository;

    @Mock
    private HotelMapper hotelMapper;

    @InjectMocks
    private SearchServiceImpl searchService;

    @Test
    @DisplayName("Should return page of short responses when searching hotels")
    void whenSearchHotels_thenReturnPageOfHotelShortResponses() {
        HotelSearchRequest request = new HotelSearchRequest("Hilton", null, "Minsk", null, null);
        Pageable pageable = PageRequest.of(0, 10);

        UUID givenHotelId = UUID.randomUUID();
        Hotel givenHotelEntity = new Hotel();

        HotelShortResponse expectedDto = new HotelShortResponse(
                givenHotelId,
                "HolidayInn",
                "Description",
                "9 Pobediteley Ave, Minsk",
                "+37517"
        );

        Page<Hotel> entityPage = new PageImpl<>(List.of(givenHotelEntity));
        when(hotelRepository.findByParams(request, pageable)).thenReturn(entityPage);

        when(hotelMapper.toHotelShortResponse(givenHotelEntity)).thenReturn(expectedDto);

        Page<HotelShortResponse> actualPage = searchService.searchHotels(request, pageable);

        assertEquals(1, actualPage.getTotalElements());
        assertEquals(expectedDto, actualPage.getContent().get(0));
    }
}