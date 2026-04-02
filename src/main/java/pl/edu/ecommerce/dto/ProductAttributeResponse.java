package pl.edu.ecommerce.dto;

import lombok.Builder;

@Builder
public record ProductAttributeResponse(
        String name,
        String value
) {
}
