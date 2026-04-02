package pl.edu.ecommerce.dto;

import lombok.Builder;

import java.math.BigDecimal;
import java.util.List;

@Builder
public record ProductResponse(
        Long id,
        String name,
        String description,
        BigDecimal price,
        ProducerResponse producer,
        List<ProductAttributeResponse> attributes
) {
}
