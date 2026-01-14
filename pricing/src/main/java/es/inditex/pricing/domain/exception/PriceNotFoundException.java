package es.inditex.pricing.domain.exception;

import java.time.LocalDateTime;

public class PriceNotFoundException extends RuntimeException {
    public PriceNotFoundException(long productId, long brandId, LocalDateTime applicationDate) {
        super("No price found for productId=" + productId + ", brandId=" + brandId + " and applicationDate="+applicationDate);
    }
}
