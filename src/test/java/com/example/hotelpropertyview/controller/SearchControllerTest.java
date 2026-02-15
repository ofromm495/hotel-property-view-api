package com.example.hotelpropertyview.controller;

import com.example.hotelpropertyview.dto.request.HotelSearchRequest;
import com.example.hotelpropertyview.dto.response.HotelShortResponse;
import com.example.hotelpropertyview.service.SearchService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(SearchController.class)
class SearchControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private SearchService searchService;

    @Test
    @DisplayName("Should return page of hotels when searching with parameters")
    void whenSearchHotelsWithParams_thenReturnHotelsPage() throws Exception {
        HotelShortResponse hotel = new HotelShortResponse(
                UUID.randomUUID(),
                "Test Hotel",
                "TestBrand",
                "City",
                "Country"
        );

        Page<HotelShortResponse> page = new PageImpl<>(List.of(hotel), PageRequest.of(0, 10), 1);

        when(searchService.searchHotels(any(HotelSearchRequest.class), any(Pageable.class)))
                .thenReturn(page);

        mockMvc.perform(get("/property-view/search")
                        .param("name", "Test")
                        .param("brand", "TestBrand")
                        .param("city", "City")
                        .param("country", "Country")
                        .param("amenity", "POOL")
                        .param("page", "0")
                        .param("size", "10")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].name").value("Test Hotel"))
                .andExpect(jsonPath("$.content[0].description").value("TestBrand"))
                .andExpect(jsonPath("$.content[0].address").value("City"))
                .andExpect(jsonPath("$.content[0].phone").value("Country"));

    }

    @Test
    @DisplayName("Should return empty page when searching without parameters")
    void whenSearchHotelsWithoutParams_thenReturnEmptyPage() throws Exception {
        Page<HotelShortResponse> emptyPage = Page.empty(PageRequest.of(0, 10));

        when(searchService.searchHotels(
                any(HotelSearchRequest.class),
                any(Pageable.class)
        )).thenReturn(emptyPage);

        mockMvc.perform(get("/property-view/search")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isEmpty());
    }
}
