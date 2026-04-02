package pl.edu.ecommerce.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.math.BigDecimal;
import java.util.List;

@Builder
public record ProductUpsertRequest(
        @NotBlank(message = "Product name must not be blank")
        String name,

        String description,

        @DecimalMin(value = "0.0", inclusive = true, message = "Price must be greater than zero")
        BigDecimal price,

        @NotNull(message = "Producer id is required")
        Long producerId,

        @Valid
        List<ProductAttributeRequest> attributes

) {
}
