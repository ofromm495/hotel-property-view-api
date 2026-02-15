package com.example.hotelpropertyview.mapper;

import com.example.hotelpropertyview.dto.request.ArrivalTimeRequest;
import com.example.hotelpropertyview.dto.response.ArrivalTimeResponse;
import com.example.hotelpropertyview.model.ArrivalTime;
import org.springframework.stereotype.Component;

@Component
public class ArrivalMapper {
    public ArrivalTime toEntity(ArrivalTimeRequest request) {
        return ArrivalTime.builder()
                .checkIn(request.checkIn())
                .checkOut(request.checkOut())
                .build();
    }

    public ArrivalTimeResponse toResponse(ArrivalTime arrivalTime) {
        return new ArrivalTimeResponse(
                arrivalTime.getCheckIn(),
                arrivalTime.getCheckOut()
        );
    }
}
