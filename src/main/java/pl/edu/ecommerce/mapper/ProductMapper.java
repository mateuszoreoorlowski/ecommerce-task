package pl.edu.ecommerce.mapper;

import pl.edu.ecommerce.dto.ProducerResponse;
import pl.edu.ecommerce.dto.ProductAttributeResponse;
import pl.edu.ecommerce.dto.ProductResponse;
import pl.edu.ecommerce.model.Product;

import java.util.Comparator;

public final class ProductMapper {

    private ProductMapper() {
    }

    public static ProductResponse toResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                new ProducerResponse(
                        product.getProducer().getId(),
                        product.getProducer().getName(),
                        product.getProducer().getCountry()
                ),
                product.getProductAttributes().stream()
                        .sorted(Comparator.comparing(attribute -> attribute.getName().toLowerCase()))
                        .map(attribute -> new ProductAttributeResponse(
                                attribute.getName(),
                                attribute.getValue()
                        ))
                        .toList()
        );
    }
}
