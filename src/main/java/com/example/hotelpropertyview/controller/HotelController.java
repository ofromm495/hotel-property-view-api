package com.example.hotelpropertyview.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.hotelpropertyview.dto.request.CreateHotelRequest;
import com.example.hotelpropertyview.dto.response.HotelDetailsResponse;
import com.example.hotelpropertyview.dto.response.HotelShortResponse;
import com.example.hotelpropertyview.service.HotelService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;


import java.util.Set;
import java.util.UUID;

@RestController
@RequestMapping("/property-view/hotels")
@RequiredArgsConstructor
@Tag(name = "Hotels")
public class HotelController {

    private final HotelService hotelService;

    @Operation(
            summary = "Get all hotels",
            description = "Returns a paginated list of hotels with brief information"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Hotels retrieved successfully")
    })
    @GetMapping
    public ResponseEntity<Page<HotelShortResponse>> getAllHotels(
            @Parameter(description = "Page number", example = "0")
            @RequestParam(defaultValue = "0") int page,

            @Parameter(description = "Page size", example = "10")
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(hotelService.getAllHotels(pageable));
    }

    @Operation(
            summary = "Get hotel by ID",
            description = "Returns detailed hotel information"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Hotel found"),
            @ApiResponse(responseCode = "404", description = "Hotel not found",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponse.class)))
    })
    @GetMapping("/{id}")
    public ResponseEntity<HotelDetailsResponse> getHotelById(
            @PathVariable UUID id) {

        return ResponseEntity.ok(hotelService.getHotelById(id));
    }

    @Operation(
            summary = "Create hotel")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Hotel created"),
            @ApiResponse(responseCode = "400", description = "Validation error",
                    content = @Content(
                    schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PostMapping
    public ResponseEntity<HotelShortResponse> createHotel(
            @Valid @RequestBody CreateHotelRequest createHotelRequest) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(hotelService.createHotel(createHotelRequest));
    }

    @Operation(
            summary = "Add amenities to hotel")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Amenities added"),
            @ApiResponse(responseCode = "404", description = "Hotel not found",
                    content = @Content(
                    schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PostMapping("/{id}/amenities")
    public ResponseEntity<Void> addAmenities(
            @PathVariable UUID id,
            @RequestBody Set<String> amenities) {

        hotelService.addAmenities(id, amenities);
        return ResponseEntity.noContent().build();
    }
}
