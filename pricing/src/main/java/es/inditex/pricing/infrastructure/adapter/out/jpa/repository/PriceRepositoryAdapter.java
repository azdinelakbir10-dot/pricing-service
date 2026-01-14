package es.inditex.pricing.infrastructure.adapter.out.jpa.repository;

import es.inditex.pricing.domain.model.Price;
import es.inditex.pricing.application.port.out.PriceRepositoryPort;
import es.inditex.pricing.infrastructure.mapper.PriceInfrastructureMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;

import java.time.LocalDateTime;
import java.util.Optional;

@Slf4j
@RequiredArgsConstructor
public class PriceRepositoryAdapter implements PriceRepositoryPort {

    private final SpringDataPriceRepository repository; // el Spring Data
    private final PriceInfrastructureMapper mapper;

    @Override
    public Optional<Price> findApplicablePrice(Long productId, Long brandId, LocalDateTime applicationDate) {
           return repository.findApplicablePrices(productId, brandId, applicationDate, PageRequest.of(0, 1))
                   .stream()
                   .findFirst()
                   .map(mapper::toDomain);
    }
}
