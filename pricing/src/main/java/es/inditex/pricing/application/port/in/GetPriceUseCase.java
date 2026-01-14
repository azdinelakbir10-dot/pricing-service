package es.inditex.pricing.application.port.in;

import es.inditex.pricing.application.dto.PriceResponseDTO;

import java.time.LocalDateTime;

public interface GetPriceUseCase {
    PriceResponseDTO execute(Long productId, Long brandId, LocalDateTime applicationDate);
}
