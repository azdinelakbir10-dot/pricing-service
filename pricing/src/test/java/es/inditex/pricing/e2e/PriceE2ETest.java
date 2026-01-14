package es.inditex.pricing.e2e;


import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class PriceE2ETest {

    @LocalServerPort
    private int port;

    @BeforeEach
    void setUp() {
        RestAssured.port = port;
        RestAssured.basePath = "/api/v1/prices";
    }

    @ParameterizedTest(name = "{0}")
    @DisplayName("Escenarios obligatorios de la prueba técnica")
    @CsvSource({
            "Test 1: día 14 a las 10:00, 2020-06-14T10:00:00, 35455, 1, 35.50, 1",
            "Test 2: día 14 a las 16:00, 2020-06-14T16:00:00, 35455, 1, 25.45, 2",
            "Test 3: día 14 a las 21:00, 2020-06-14T21:00:00, 35455, 1, 35.50, 1",
            "Test 4: día 15 a las 10:00, 2020-06-15T10:00:00, 35455, 1, 30.50, 3",
            "Test 5: día 16 a las 21:00, 2020-06-16T21:00:00, 35455, 1, 38.95, 4"
    })
    void validatePricingScenarios(String description, String date, Long productId, Long brandId, Double expectedPrice, Integer expectedList) {
        given()
                .contentType(ContentType.JSON)
                .queryParam("applicationDate", date)
                .queryParam("productId", productId)
                .queryParam("brandId", brandId)
                .when()
                .get()
                .then()
                .statusCode(200)
                .body("productId", is(productId.intValue()))
                .body("brandId", is(brandId.intValue()))
                .body("priceList", is(expectedList))
                .body("price", is(expectedPrice.floatValue()));
    }
}

