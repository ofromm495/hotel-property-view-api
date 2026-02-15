package com.example.hotelpropertyview.controller;

import com.example.hotelpropertyview.service.HistogramService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Map;

@RestController
@RequestMapping("/property-view/histogram")
@RequiredArgsConstructor
@Tag(name = "Histogram")
public class HistogramController {

    private final HistogramService histogramService;

    @Operation(
            summary = "Get histogram by parameter",
            description = "Returns a histogram grouped by the given parameter (e.g. city, brand, country)"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Histogram successfully returned"),
            @ApiResponse(responseCode = "400", description = "Unsupported histogram parameter",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponse.class)
                    ))
    })
    @GetMapping("/{param}")
    @Transactional(readOnly = true)
    public ResponseEntity<Map<String, Long>> getHistogram(
            @Parameter(description = "Histogram parameter", example = "city")
            @PathVariable String param) {

        return ResponseEntity.ok(histogramService.getHistogram(param));
    }
}
