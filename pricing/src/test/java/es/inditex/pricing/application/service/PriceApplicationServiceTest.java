package es.inditex.pricing.application.service;

import es.inditex.pricing.application.dto.PriceResponseDTO;
import es.inditex.pricing.application.port.out.PriceRepositoryPort;
import es.inditex.pricing.domain.exception.PriceNotFoundException;
import es.inditex.pricing.domain.model.Price;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PriceApplicationServiceTest {

    @Mock
    private PriceRepositoryPort priceRepositoryPort;

    @InjectMocks
    private PriceApplicationService priceApplicationService;

    private final Long testProductId = 35455L;
    private final Long testBrandId = 1L;
    private final LocalDateTime testDate = LocalDateTime.now();

    @Test
    void execute_shouldReturnPriceResponse_whenPriceFound() {
        // Given
        Price price = createTestPrice();
        when(priceRepositoryPort.findApplicablePrice(eq(testProductId), eq(testBrandId), any()))
                .thenReturn(Optional.of(price));

        // When
        PriceResponseDTO result = priceApplicationService.execute(testProductId, testBrandId, testDate);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.productId()).isEqualTo(testProductId);
        assertThat(result.brandId()).isEqualTo(testBrandId);
        assertThat(result.price()).isEqualByComparingTo("35.50");
        verify(priceRepositoryPort).findApplicablePrice(testProductId, testBrandId, testDate);
    }

    @Test
    void execute_shouldThrowException_whenPriceNotFound() {
        // Given
        when(priceRepositoryPort.findApplicablePrice(eq(testProductId), eq(testBrandId), any()))
                .thenReturn(Optional.empty());

        // When & Then
        PriceNotFoundException exception = assertThrows(PriceNotFoundException.class, () ->
                priceApplicationService.execute(testProductId, testBrandId, testDate)
        );

        assertThat(exception.getMessage()).contains(testProductId.toString());
        assertThat(exception.getMessage()).contains(testBrandId.toString());
    }

    @Test
    void execute_shouldMapAllFieldsCorrectly() {
        // Given
        Price price = createTestPrice();
        when(priceRepositoryPort.findApplicablePrice(any(), any(), any()))
                .thenReturn(Optional.of(price));

        // When
        PriceResponseDTO result = priceApplicationService.execute(testProductId, testBrandId, testDate);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.productId()).isEqualTo(price.productId());
        assertThat(result.brandId()).isEqualTo(price.brandId());
        assertThat(result.priceList()).isEqualTo(price.priceList());
        assertThat(result.startDate()).isEqualTo(price.startDate());
        assertThat(result.endDate()).isEqualTo(price.endDate());
        assertThat(result.price()).isEqualByComparingTo(price.price());
        assertThat(result.currency()).isEqualTo(price.currency());
    }

    private Price createTestPrice() {
        return Price.builder()
                .productId(testProductId)
                .brandId(testBrandId)
                .priceList(1)
                .startDate(testDate.minusDays(1))
                .endDate(testDate.plusDays(1))
                .priority(1)
                .price(new BigDecimal("35.50"))
                .currency("EUR")
                .build();
    }
}