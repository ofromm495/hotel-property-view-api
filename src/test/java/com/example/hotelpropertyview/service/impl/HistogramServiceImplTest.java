package com.example.hotelpropertyview.service.impl;

import com.example.hotelpropertyview.exception.UnsupportedHistogramParameterException;
import com.example.hotelpropertyview.service.strategy.HistogramStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class HistogramServiceImplTest {

    private HistogramServiceImpl histogramService;

    @Mock
    private HistogramStrategy cityStrategy;

    @Mock
    private HistogramStrategy brandStrategy;

    @BeforeEach
    void setUp() {
        Map<String, HistogramStrategy> strategies = new HashMap<>();
        strategies.put("city", cityStrategy);
        strategies.put("brand", brandStrategy);

        histogramService = new HistogramServiceImpl(strategies);
    }

    @Test
    @DisplayName("Should return correct histogram map when strategy exists")
    void whenExistingStrategy_thenReturnCorrectHistogramMap() {
        Map<String, Long> expectedResult = Map.of("Minsk", 5L, "Brest", 2L);
        when(cityStrategy.calculate()).thenReturn(expectedResult);

        Map<String, Long> actualResult = histogramService.getHistogram("city");

        assertEquals(expectedResult, actualResult);
    }

    @Test
    @DisplayName("Should handle case-insensitive strategy parameter")
    void whenStrategyParamCaseInsensitive_thenReturnCorrectHistogramMap() {
        Map<String, Long> expectedResult = Map.of("Hilton", 10L);
        when(brandStrategy.calculate()).thenReturn(expectedResult);

        Map<String, Long> actualResult = histogramService.getHistogram("BRAND");

        assertEquals(expectedResult, actualResult);
    }

    @Test
    @DisplayName("Should throw exception for unknown parameter")
    void whenUnknownParam_thenThrowUnsupportedHistogramParameterException() {
        assertThrows(UnsupportedHistogramParameterException.class, () -> {
            histogramService.getHistogram("unknown_param");
        });
    }
}