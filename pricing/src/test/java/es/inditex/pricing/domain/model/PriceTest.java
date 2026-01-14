package es.inditex.pricing.domain.model;

import es.inditex.pricing.domain.exception.DomainValidationException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PriceTest {

    private static final LocalDateTime NOW = LocalDateTime.now();
    private static final LocalDateTime TOMORROW = NOW.plusDays(1);
    private static final LocalDateTime YESTERDAY = NOW.minusDays(1);

    @Test
    void shouldCreatePrice_whenDatesAreValid() {
        // When
        Price price = Price.builder()
                .productId(1L)
                .brandId(1L)
                .priceList(1)
                .startDate(YESTERDAY)
                .endDate(TOMORROW)
                .priority(1)
                .price(BigDecimal.TEN)
                .currency("EUR")
                .build();

        // Then
        assertThat(price).isNotNull();
        assertThat(price.productId()).isEqualTo(1L);
        assertThat(price.brandId()).isEqualTo(1L);
        assertThat(price.startDate()).isEqualTo(YESTERDAY);
        assertThat(price.endDate()).isEqualTo(TOMORROW);
    }

    @Test
    void shouldThrowException_whenStartDateIsAfterEndDate() {
        // When & Then
        assertThatThrownBy(() ->
                Price.builder()
                        .productId(1L)
                        .brandId(1L)
                        .priceList(1)
                        .startDate(TOMORROW)  // Start date after end date
                        .endDate(YESTERDAY)
                        .priority(1)
                        .price(BigDecimal.TEN)
                        .currency("EUR")
                        .build()
        ).isInstanceOf(DomainValidationException.class)
                .hasMessage("La fecha de inicio no puede ser posterior a la de fin");
    }

    @ParameterizedTest
    @MethodSource("invalidPrices")
    void shouldThrowException_whenPriceIsInvalid(BigDecimal invalidPrice) {
        assertThatThrownBy(() ->
                Price.builder()
                        .productId(1L)
                        .brandId(1L)
                        .priceList(1)
                        .startDate(YESTERDAY)
                        .endDate(TOMORROW)
                        .priority(1)
                        .price(invalidPrice)
                        .currency("EUR")
                        .build()
        ).isInstanceOf(DomainValidationException.class)
                .hasMessage("El precio no puede ser negativo");
    }

    private static Stream<Arguments> invalidPrices() {
        return Stream.of(
                Arguments.of(new BigDecimal("-0.01")),
                Arguments.of(new BigDecimal("-10.50")),
                Arguments.of(new BigDecimal("-100"))
        );
    }
}