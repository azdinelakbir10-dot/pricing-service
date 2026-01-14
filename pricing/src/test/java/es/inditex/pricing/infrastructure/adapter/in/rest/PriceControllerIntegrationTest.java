package es.inditex.pricing.infrastructure.adapter.in.rest;


import es.inditex.pricing.infrastructure.adapter.out.jpa.entity.PriceEntity;
import es.inditex.pricing.infrastructure.adapter.out.jpa.repository.SpringDataPriceRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class PriceControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private SpringDataPriceRepository priceRepository;

    private static final String URL = "/api/v1/prices";
    private static final String PRODUCT_ID = "35455";
    private static final String BRAND_ID = "1";

    @Test
    @DisplayName("Test 1: Petición a las 10:00 del día 14 del producto 35455 para la brand 1 (ZARA)")
    void test1() throws Exception {
        performRequest("2020-06-14T10:00:00", PRODUCT_ID, BRAND_ID)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.priceList", is(1)))
                .andExpect(jsonPath("$.price", is(35.50)));
    }

    @Test
    @DisplayName("Test 2: Petición a las 16:00 del día 14 del producto 35455 para la brand 1 (ZARA)")
    void test2() throws Exception {
        performRequest("2020-06-14T16:00:00", PRODUCT_ID, BRAND_ID)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.priceList", is(2)))
                .andExpect(jsonPath("$.price", is(25.45)));
    }

    @Test
    @DisplayName("Test 3: Petición a las 21:00 del día 14 del producto 35455 para la brand 1 (ZARA)")
    void test3() throws Exception {
        performRequest("2020-06-14T21:00:00", PRODUCT_ID, BRAND_ID)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.priceList", is(1)))
                .andExpect(jsonPath("$.price", is(35.50)));
    }

    @Test
    @DisplayName("Test 4: Petición a las 10:00 del día 15 del producto 35455 para la brand 1 (ZARA)")
    void test4() throws Exception {
        performRequest("2020-06-15T10:00:00", PRODUCT_ID, BRAND_ID)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.priceList", is(3)))
                .andExpect(jsonPath("$.price", is(30.50)));
    }

    @Test
    @DisplayName("Test 5: Petición a las 21:00 del día 16 del producto 35455 para la brand 1 (ZARA)")
    void test5() throws Exception {
        performRequest("2020-06-16T21:00:00", PRODUCT_ID, BRAND_ID)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.priceList", is(4)))
                .andExpect(jsonPath("$.price", is(38.95)));
    }

    @Test
    @DisplayName("Test 6: Petición que devuelve Error 404 cuando no se encuentra Precio a devolver")
    void getPrice_shouldReturn404_whenPriceNotFound() throws Exception {
        mockMvc.perform(get(URL)
                        .param("productId", "99999")
                        .param("brandId", "1")
                        .param("applicationDate", "2023-01-01T10:00:00")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Test 7: Petición que devuelve Error 400 cuando los parámetros son incorrectos")
    void getPrice_shouldReturn400_whenInvalidParameters() throws Exception {
        // When & Then
        mockMvc.perform(get(URL)
                        .param("productId", "invalid")
                        .param("brandId", "1")
                        .param("applicationDate", "2023-01-01T10:00:00")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Test 8: Petición que devuelve Precio aplicable más prioritario cuando hay multiples precios disponibles para una fecha")
    void getPrice_shouldReturnHighestPriorityPrice_whenMultiplePricesExist() throws Exception {
        // Given
        LocalDateTime testDate = LocalDateTime.of(2023, 1, 1, 10, 0, 0);

        // Precio con prioridad baja
        createTestPrice(35455L, 1L, testDate.minusDays(1), testDate.plusDays(1),
                new BigDecimal("25.50"), 0, 1);

        // Precio con prioridad alta
        createTestPrice(35455L, 1L, testDate.minusDays(1), testDate.plusDays(1),
                new BigDecimal("35.50"), 1, 2);

        // When & Then - Debería devolver el precio con mayor prioridad (35.50)
        mockMvc.perform(get(URL)
                        .param("productId", "35455")
                        .param("brandId", "1")
                        .param("applicationDate", "2023-01-01T10:00:00")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.price", is(35.50)));
    }



    private ResultActions performRequest(String date, String productId, String brandId) throws Exception{
        return mockMvc.perform(get(URL)
                    .param("applicationDate", date)
                    .param("productId", productId)
                    .param("brandId", brandId)
                    .contentType(MediaType.APPLICATION_JSON));
    }


    private void createTestPrice(Long productId, Long brandId, LocalDateTime startDate,
                                 LocalDateTime endDate, BigDecimal price, int priority, int priceList) {
        PriceEntity priceEntity = new PriceEntity();
        priceEntity.setBrandId(brandId);
        priceEntity.setStartDate(startDate);
        priceEntity.setEndDate(endDate);
        priceEntity.setPriceList(priceList);
        priceEntity.setProductId(productId);
        priceEntity.setPriority(priority);
        priceEntity.setPrice(price);
        priceEntity.setCurrency("EUR");
        priceRepository.save(priceEntity);
    }
}