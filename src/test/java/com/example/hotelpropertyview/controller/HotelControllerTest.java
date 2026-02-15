package com.example.hotelpropertyview.controller;

import com.example.hotelpropertyview.config.JacksonConfig;
import com.example.hotelpropertyview.dto.request.AddressRequest;
import com.example.hotelpropertyview.dto.request.ArrivalTimeRequest;
import com.example.hotelpropertyview.dto.request.ContactsRequest;
import com.example.hotelpropertyview.dto.request.CreateHotelRequest;
import com.example.hotelpropertyview.dto.response.*;
import com.example.hotelpropertyview.service.HotelService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalTime;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(HotelController.class)
@Import(JacksonConfig.class)
class HotelControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;


    @MockitoBean
    private HotelService hotelService;

    @Test
    @DisplayName("Should return status OK when fetching all hotels")
    void whenGetAllHotels_thenReturnStatusOk() throws Exception {
        mockMvc.perform(get("/property-view/hotels")
                        .param("page", "0")
                        .param("size", "5"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("Should return status OK when fetching hotel by ID")
    void whenGetHotelById_thenReturnStatusOk() throws Exception {
        UUID id = UUID.randomUUID();
        when(hotelService.getHotelById(id)).thenReturn(null);

        mockMvc.perform(get("/property-view/hotels/{id}", id))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("Should return status Created when creating hotel")
    void whenCreateHotel_thenReturnStatusCreated() throws Exception {
        CreateHotelRequest request = new CreateHotelRequest(
                "Test Hotel",
                "Test description",
                "TestBrand",
                new AddressRequest(1, "Street", "City", "Country", "12345"),
                new ContactsRequest("+123456789", "email@test.com"),
                new ArrivalTimeRequest(LocalTime.of(14, 0), LocalTime.of(11, 0))
        );

        when(hotelService.createHotel(any())).thenReturn(null); // заглушка

        mockMvc.perform(post("/property-view/hotels")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated());
    }

    @Test
    @DisplayName("Should return status No Content when adding amenities")
    void whenAddAmenities_thenReturnStatusNoContent() throws Exception {
        UUID id = UUID.randomUUID();
        Set<String> amenities = Set.of("POOL", "SPA");
        doNothing().when(hotelService).addAmenities(id, amenities);

        mockMvc.perform(post("/property-view/hotels/{id}/amenities", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(amenities)))
                .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("Should return hotel details when fetching by ID")
    void whenGetHotelById_thenReturnHotelDetails() throws Exception {
        UUID id = UUID.randomUUID();
        HotelDetailsResponse expectedResponse = new HotelDetailsResponse(
                id, "Hilton", "Desc", "Brand",
                new AddressResponse(1, "St", "City", "Country", "123"),
                new ContactsResponse("555", "email@test.com"),
                new ArrivalTimeResponse(LocalTime.of(14, 0), LocalTime.of(12, 0)),
                Set.of("WiFi")
        );

        when(hotelService.getHotelById(id)).thenReturn(expectedResponse);

        String responseBody = mockMvc.perform(get("/property-view/hotels/{id}", id))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        HotelDetailsResponse actual = objectMapper.readValue(responseBody, HotelDetailsResponse.class);
        assertEquals(expectedResponse, actual);
    }

    @Test
    @DisplayName("Should return hotel short response when creating hotel")
    void whenCreateHotel_thenReturnHotelShortResponse() throws Exception {
        CreateHotelRequest createRequest = new CreateHotelRequest(
                "DoubleTree by Hilton Minsk",
                "Luxurious rooms with stunning views",
                "Hilton",
                new AddressRequest(9, "Pobediteley Avenue", "Minsk", "Belarus", "220004"),
                new ContactsRequest("+375 17 309-80-00", "doubletreeminsk.info@hilton.com"),
                new ArrivalTimeRequest(LocalTime.of(14, 0), LocalTime.of(12, 0))
        );

        UUID generatedId = UUID.randomUUID();
        var expectedResponse = new HotelShortResponse(
                generatedId,
                "DoubleTree by Hilton Minsk",
                "Luxurious rooms with stunning views",
                "9 Pobediteley Avenue, Minsk, 220004, Belarus",
                "+375 17 309-80-00"
        );

        when(hotelService.createHotel(any(CreateHotelRequest.class))).thenReturn(expectedResponse);

        String responseBody = mockMvc.perform(post("/property-view/hotels")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createRequest)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        HotelShortResponse actual = objectMapper.readValue(responseBody, HotelShortResponse.class);
        assertEquals(expectedResponse, actual);
    }
}
