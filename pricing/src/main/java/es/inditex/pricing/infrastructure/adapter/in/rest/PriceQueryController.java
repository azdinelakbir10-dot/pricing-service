package es.inditex.pricing.infrastructure.adapter.in.rest;

import es.inditex.pricing.application.dto.PriceResponseDTO;
import es.inditex.pricing.infrastructure.adapter.mapper.PriceDTOMapper;
import es.inditex.pricing.application.service.PriceApplicationService;
import es.inditex.pricing.infrastructure.adapter.response.PriceResponseWebDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;


@Tag(
        name = "Price Controller",
        description = "Endpoints for obtaining prices based on productId, brandId y appDate."
)
@Slf4j
@RestController
@RequestMapping("/api/v1/prices")
@RequiredArgsConstructor
public class PriceQueryController {

    private final PriceApplicationService priceApplicationService;

    @GetMapping
    @Operation(summary = "Get applicable price",
            description = "Returns the valid price for a product, brand and application date based on priority rules." )
            @ApiResponses(value = {
                            @ApiResponse(responseCode = "200", description = "Price successfully retrieved"),
                            @ApiResponse(responseCode = "400", ref = "#/components/responses/BadRequest"),
                            @ApiResponse(responseCode = "404", ref = "#/components/responses/PriceNotFound")
            })
    public ResponseEntity<PriceResponseWebDTO> getPrice(
            @Parameter(required = true, description = "Product ID", example = "35455") @RequestParam Long productId,
            @Parameter(required = true, description = "Brand ID", example = "1") @RequestParam Long brandId,
            @Parameter(required = true, description = "Application date in ISO format", example = "2020-06-14T10:00:00")  @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime applicationDate) {

        log.info("Fetching price for product: {} and brand: {} at date: {}", productId, brandId, applicationDate);

        PriceResponseDTO applicationResponse = priceApplicationService.execute(productId, brandId, applicationDate);

        PriceResponseWebDTO webResponse = PriceDTOMapper.toWebResponse(applicationResponse);

        return ResponseEntity.ok(webResponse);
    }
}
