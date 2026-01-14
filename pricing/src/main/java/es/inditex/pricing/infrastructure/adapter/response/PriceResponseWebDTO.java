package es.inditex.pricing.infrastructure.adapter.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Builder
@Schema(name = "PriceResponse", description = "Detalles del precio aplicable para un producto y marca en una fecha determinada")
public record PriceResponseWebDTO(
        @Schema(description = "Identificador del producto", example = "35455")
        Long productId,

        @Schema(description = "Identificador de la cadena (brand)", example = "1")
        Long brandId,

        @Schema(description = "Identificador de la tarifa de precios aplicable", example = "2")
        Integer priceList,

        @Schema(description = "Fecha de inicio de aplicación del precio", example = "2020-06-14T15:00:00")
        LocalDateTime startDate,

        @Schema(description = "Fecha de fin de aplicación del precio", example = "2020-12-31T23:59:59")
        LocalDateTime endDate,

        @Schema(description = "Importe final del precio", example = "25.45")
        BigDecimal price,

        @Schema(description = "Código de la moneda en formato ISO", example = "EUR")
        String currency
) {
}
