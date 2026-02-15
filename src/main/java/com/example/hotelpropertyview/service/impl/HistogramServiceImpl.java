package com.example.hotelpropertyview.service.impl;

import com.example.hotelpropertyview.exception.UnsupportedHistogramParameterException;
import com.example.hotelpropertyview.service.HistogramService;
import com.example.hotelpropertyview.service.strategy.HistogramStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class HistogramServiceImpl implements HistogramService {
    private final Map<String, HistogramStrategy> histogramStrategies;

    @Override
    public Map<String, Long> getHistogram(String param) {
        HistogramStrategy strategy = histogramStrategies.get(param.toLowerCase());

        if (strategy == null) {
            throw new UnsupportedHistogramParameterException("Unsupported parameter: " + param);
        }

        return strategy.calculate();
    }
}
