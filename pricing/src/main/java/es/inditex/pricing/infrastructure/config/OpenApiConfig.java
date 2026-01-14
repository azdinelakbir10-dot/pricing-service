package es.inditex.pricing.infrastructure.config;

import es.inditex.pricing.infrastructure.exception.ErrorResponseDTO;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MediaType;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.responses.ApiResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Product Pricing API")
                        .version("v1")
                        .description("API for managing product prices")
                        .contact(new Contact()
                                .name("Azzeddine Lakbir Regragui")
                                .email("azdine.lakbir10@gmail.com"))).components(new Components()
                        .addResponses("PriceNotFound",
                                new ApiResponse().description("No price found")
                                        .content(new Content().addMediaType("application/json",
                                                new MediaType().schema(new Schema<ErrorResponseDTO>()).
                                                        example(new ErrorResponseDTO(LocalDateTime.now(), "Price not found for productId=3543855, brandId=1, applicationDate=".concat(LocalDateTime.now().toString()), "Price not found", HttpStatus.NOT_FOUND.value(), "/api/v1/prices")))))
                        .addResponses("BadRequest",
                                new ApiResponse().description("Invalid parameters")
                                        .content(new Content().addMediaType("application/json",
                                                new MediaType().schema(new Schema<ErrorResponseDTO>()).
                                                        example(new ErrorResponseDTO(LocalDateTime.now(),"Bad request", "Missing required parameter: productId", HttpStatus.BAD_REQUEST.value(), "/api/v1/prices"))))));
    }

}
