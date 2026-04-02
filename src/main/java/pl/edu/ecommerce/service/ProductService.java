package pl.edu.ecommerce.service;

import pl.edu.ecommerce.dto.ProductResponse;
import pl.edu.ecommerce.dto.ProductUpsertRequest;

import java.util.List;

public interface ProductService {

    List<ProductResponse> getAll(Long producerId, String name);

    ProductResponse getById(Long id);

    ProductResponse create(ProductUpsertRequest request);

    ProductResponse update(Long id, ProductUpsertRequest request);

    void delete(Long id);
}
