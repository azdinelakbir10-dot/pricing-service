package es.inditex.pricing.application.service;

import es.inditex.pricing.application.dto.PriceResponseDTO;
import es.inditex.pricing.application.port.out.PriceRepositoryPort;
import es.inditex.pricing.domain.exception.PriceNotFoundException;
import es.inditex.pricing.application.port.in.GetPriceUseCase;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@RequiredArgsConstructor
public class PriceApplicationService implements GetPriceUseCase {
    private final PriceRepositoryPort priceRepositoryPort;

    @Override
    public PriceResponseDTO execute(Long productId, Long brandId, LocalDateTime applicationDate) {
        return priceRepositoryPort.findApplicablePrice(productId, brandId, applicationDate)
                .map(price -> PriceResponseDTO.builder()
                        .productId(price.productId())
                        .brandId(price.brandId())
                        .priceList(price.priceList())
                        .startDate(price.startDate())
                        .endDate(price.endDate())
                        .price(price.price())
                        .currency(price.currency())
                        .build())
                .orElseThrow(() -> new PriceNotFoundException(productId, brandId, applicationDate));
    }
}