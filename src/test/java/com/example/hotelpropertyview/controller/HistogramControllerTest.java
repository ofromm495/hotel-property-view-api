package com.example.hotelpropertyview.controller;

import com.example.hotelpropertyview.exception.UnsupportedHistogramParameterException;
import com.example.hotelpropertyview.service.HistogramService;
import com.example.hotelpropertyview.config.JacksonConfig;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(HistogramController.class)
@Import(JacksonConfig.class)
class HistogramControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private HistogramService histogramService;

    @Test
    @DisplayName("Should return histogram map for valid parameter")
    void whenValidParam_thenReturnHistogramMap() throws Exception {
        String param = "city";
        Map<String, Long> expectedMap = Map.of(
                "Minsk", 1L,
                "Moscow", 2L,
                "Mogilev", 1L
        );

        when(histogramService.getHistogram(param)).thenReturn(expectedMap);

        String responseBody = mockMvc.perform(get("/property-view/histogram/{param}", param)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Map<String, Long> actualMap = objectMapper.readValue(responseBody, new TypeReference<>() {});

        assertEquals(expectedMap, actualMap);
    }

    @Test
    @DisplayName("Should return 400 Bad Request for unsupported parameter")
    void whenUnsupportedParam_thenReturnBadRequest() throws Exception {
        String invalidParam = "invalid";
        when(histogramService.getHistogram(invalidParam))
                .thenThrow(new UnsupportedHistogramParameterException("Unsupported parameter: " + invalidParam));

        mockMvc.perform(get("/property-view/histogram/{param}", invalidParam)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }
}