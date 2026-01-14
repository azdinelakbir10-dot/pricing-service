package es.inditex.pricing.domain.model;

import es.inditex.pricing.domain.exception.DomainValidationException;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Builder
public record Price(Long productId,
                    Long brandId,
                    Integer priceList,
                    LocalDateTime startDate,
                    LocalDateTime endDate,
                    Integer priority,
                    BigDecimal price,
                    String currency)
{
    public Price {
        if (startDate != null && endDate != null && startDate.isAfter(endDate)) {
            throw new DomainValidationException("La fecha de inicio no puede ser posterior a la de fin");
        }
        if (price != null && price.compareTo(BigDecimal.ZERO) < 0) {
            throw new DomainValidationException("El precio no puede ser negativo");
        }
    }
}


