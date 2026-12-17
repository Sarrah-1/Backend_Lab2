package com.example.productapi.service;

import com.example.productapi.dto.ProductRequest;
import com.example.productapi.dto.ProductResponse;
import com.example.productapi.exception.InvalidQuantityException;
import com.example.productapi.exception.ResourceNotFoundException;
import com.example.productapi.model.Product;
import com.example.productapi.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
public class ProductService {
    private static final int MAX_QUANTITY = 1000;

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public ProductResponse createProduct(ProductRequest request) {
        checkQuantity(request.quantity());
        Product product = new Product(null, request.name(), request.description(),
                request.price(), request.quantity());
        return mapToResponse(repository.save(product));
    }

    public List<ProductResponse> getAllProducts() {
        return repository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    public ProductResponse getProductById(Long id) {
        return mapToResponse(findProduct(id));
    }

    public List<ProductResponse> searchByName(String name) {
        String term = name.toLowerCase(Locale.ROOT);
        return repository.findAll().stream()
                .filter(p -> p.getName().toLowerCase(Locale.ROOT).contains(term))
                .map(this::mapToResponse)
                .toList();
    }

    public ProductResponse updateProduct(Long id, ProductRequest request) {
        Product product = findProduct(id);
        checkQuantity(request.quantity());
        product.setName(request.name());
        product.setDescription(request.description());
        product.setPrice(request.price());
        product.setQuantity(request.quantity());
        return mapToResponse(repository.save(product));
    }

    public void deleteProduct(Long id) {
        findProduct(id);
        repository.deleteById(id);
    }

    private Product findProduct(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produit introuvable avec l'id: " + id));
    }

    private void checkQuantity(int quantity) {
        if (quantity > MAX_QUANTITY) {
            throw new InvalidQuantityException("La quantité ne peut pas dépasser " + MAX_QUANTITY);
        }
    }

    private ProductResponse mapToResponse(Product p) {
        return new ProductResponse(p.getId(), p.getName(), p.getDescription(), p.getPrice(), p.getQuantity());
    }
}
