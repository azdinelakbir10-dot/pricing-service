package es.inditex.pricing.infrastructure.mapper;

import es.inditex.pricing.domain.model.Price;
import es.inditex.pricing.infrastructure.adapter.out.jpa.entity.PriceEntity;
import org.springframework.stereotype.Component;

@Component
public class PriceInfrastructureMapper {

    public Price toDomain(PriceEntity entity) {
        return new Price(
                entity.getProductId(),
                entity.getBrandId(),
                entity.getPriceList(),
                entity.getStartDate(),
                entity.getEndDate(),
                entity.getPriority(),
                entity.getPrice(),
                entity.getCurrency()
        );
    }
}
