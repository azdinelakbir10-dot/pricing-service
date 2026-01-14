package es.inditex.pricing.infrastructure.exception;


import java.time.LocalDateTime;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

@Builder
@Schema(description = "Detalles del error en la respuesta")
public record ErrorResponseDTO(

        @Schema(description = "Marca de tiempo del error", example = "2026-01-12T15:30:00")
        LocalDateTime timestamp,

        @Schema(description = "Tipo de error o nombre corto", example = "Not Found")
        String error,

        @Schema(description = "Descripción detallada del error", example = "No se encontró un precio aplicable para los parámetros proporcionados")
        String message,

        @Schema(description = "Código de estado HTTP", example = "404")
        int status,

        @Schema(description = "Ruta del endpoint donde ocurrió el error", example = "/api/v1/prices")
        String path
) {}
