package pl.edu.ecommerce.dto;

import lombok.Builder;

@Builder
public record ProducerResponse(
        Long id,
        String name,
        String country
) {
}
