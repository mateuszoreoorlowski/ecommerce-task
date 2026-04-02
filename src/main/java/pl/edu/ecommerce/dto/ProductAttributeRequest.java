package pl.edu.ecommerce.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
public record ProductAttributeRequest(
        @NotBlank(message = "Attribute name must not be blank")
        String name,

        @NotBlank(message = "Attribute value must not be blank")
        String value
) {
}
