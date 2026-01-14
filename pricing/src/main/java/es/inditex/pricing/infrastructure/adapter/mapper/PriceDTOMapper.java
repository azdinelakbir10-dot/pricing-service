package es.inditex.pricing.infrastructure.adapter.mapper;


import es.inditex.pricing.application.dto.PriceResponseDTO;
import es.inditex.pricing.infrastructure.adapter.response.PriceResponseWebDTO;

public class PriceDTOMapper {

    public static PriceResponseWebDTO toWebResponse(PriceResponseDTO priceResponseDTO) {
        return PriceResponseWebDTO.builder()
                .productId(priceResponseDTO.productId())
                .brandId(priceResponseDTO.brandId())
                .priceList(priceResponseDTO.priceList())
                .startDate(priceResponseDTO.startDate())
                .endDate(priceResponseDTO.endDate())
                .price(priceResponseDTO.price())
                .currency(priceResponseDTO.currency())
                .build();
    }
}