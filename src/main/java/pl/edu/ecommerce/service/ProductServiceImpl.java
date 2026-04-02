package pl.edu.ecommerce.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.edu.ecommerce.dto.ProductAttributeRequest;
import pl.edu.ecommerce.dto.ProductResponse;
import pl.edu.ecommerce.dto.ProductUpsertRequest;
import pl.edu.ecommerce.exception.DuplicateAttributeException;
import pl.edu.ecommerce.exception.ResourceNotFoundException;
import pl.edu.ecommerce.mapper.ProductMapper;
import pl.edu.ecommerce.model.Producer;
import pl.edu.ecommerce.model.Product;
import pl.edu.ecommerce.model.ProductAttribute;
import pl.edu.ecommerce.repository.ProducerRepository;
import pl.edu.ecommerce.repository.ProductRepository;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProducerRepository producerRepository;


    @Override
    @Transactional
    public List<ProductResponse> getAll(Long producerId, String name) {
        return productRepository.findAllWithDetails(producerId, normalizeFilter(name))
                .stream()
                .map(ProductMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public ProductResponse getById(Long id) {
        Product product = productRepository.findByIdWithDetails(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product with id: " + id + " not found."));

        return ProductMapper.toResponse(product);
    }

    @Override
    @Transactional
    public ProductResponse create(ProductUpsertRequest request) {
        validateAttributes(request.attributes());

        Producer producer = producerRepository.findById(request.producerId())
                .orElseThrow(() -> new ResourceNotFoundException("Producer with id: " + request.producerId() + " not found."));

        Product product = new Product();
        applyRequestToProduct(product, request, producer);

        Product savedProduct = productRepository.save(product);
        return getById(savedProduct.getId());
    }

    @Override
    @Transactional
    public ProductResponse update(Long id, ProductUpsertRequest request) {
        validateAttributes(request.attributes());

        Product product = productRepository.findByIdWithDetails(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product with id: " + id + " not found."));

        Producer producer = null;
        if (request.producerId() != null) {
            producer = producerRepository.findById(request.producerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Producer with id: " + request.producerId() + " not found."));
        }

        applyRequestToProduct(product, request, producer);

        Product updatedProduct = productRepository.save(product);
        return ProductMapper.toResponse(updatedProduct);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product with id: " + id + " not found.");
        }

        productRepository.deleteById(id);
    }

    private String normalizeFilter(String name) {
        if (name == null || name.isBlank()) {
            return null;
        }
        return name.trim();
    }

    private void validateAttributes(List<ProductAttributeRequest> attributes) {
        if (attributes == null || attributes.isEmpty()) {
            return;
        }

        Set<String> uniqueNames = new HashSet<>();
        for (ProductAttributeRequest attribute : attributes) {

            if(attribute == null || attribute.name() == null || attribute.name().isBlank()) {
                throw new DuplicateAttributeException("Attribute name must not be blank");
            }

            String normalized = attribute.name().trim().toLowerCase();
            if (!uniqueNames.add(normalized)) {
                throw new DuplicateAttributeException("Duplicate attribute name: " + attribute.name());
            }
        }
    }

    private void applyRequestToProduct(Product product, ProductUpsertRequest request, Producer producer) {

        if (request.name() != null) {
            product.setName(request.name().trim());
        }

        if (request.description() != null) {
            product.setDescription(request.description().trim());
        }

        if (request.price() != null) {
            product.setPrice(request.price());
        }

        if (producer != null) {
            product.setProducer(producer);
        }

        mergeAttributes(product, request.attributes());
    }

    private void mergeAttributes(Product product, List<ProductAttributeRequest> attributes) {
        if(attributes == null) {
            return;
        }

        if (attributes.isEmpty()) {
            product.clearAttributes();
            return;
        }

        Map<String, ProductAttribute> existingAttributesByName = product.getProductAttributes().stream()
                .collect(Collectors.toMap(
                        attribute -> attribute.getName().trim().toLowerCase(),
                        Function.identity()
                ));

        for (ProductAttributeRequest attribute : attributes) {
            String normalizedName = attribute.name().trim().toLowerCase();

            ProductAttribute existingAttribute = existingAttributesByName.get(normalizedName);

            if (existingAttribute != null) {
                existingAttribute.setValue(attribute.value().trim());
            }
            else {
                ProductAttribute newAttribute = new ProductAttribute();
                newAttribute.setName(attribute.name().trim());
                newAttribute.setValue(attribute.value().trim());
                product.addAttribute(newAttribute);

                existingAttributesByName.put(normalizedName, newAttribute);
            }
        }
    }

}
