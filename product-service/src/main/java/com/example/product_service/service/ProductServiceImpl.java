package com.example.product_service.service;

import com.example.product_service.model.Product;
import com.example.product_service.repository.jpa.ProductRepository;
import com.example.product_service.repository.elasticsearch.ProductSearchRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;
    private final ProductSearchRepository searchRepository;

    public ProductServiceImpl(ProductRepository repository, ProductSearchRepository searchRepository) {
        this.repository = repository;
        this.searchRepository = searchRepository;
    }

    @Override
    public Product create(Product product) {
        Product saved = repository.save(product);
        searchRepository.save(saved);
        return saved;
    }

    @Override
    public Product update(Long id, Product product) {

        Product existingProduct = repository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));

        existingProduct.setProductName(product.getProductName());
        existingProduct.setProductSerialNumber(product.getProductSerialNumber());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setStock(product.getStock());
        Product updated = repository.save(existingProduct);
        searchRepository.save(updated);
        return updated;
    }

    @Override
    public void delete(Long id) {

        if (!repository.existsById(id)){
            throw new RuntimeException("Product not found");
        }
        repository.deleteById(id);
        searchRepository.deleteById(id);

    }

    @Override
    public Product getByID(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @Override
    public List<Product> getAll() {
        return repository.findAll();
    }

    public List<Product> searchByName(String term){
        return searchRepository.findByProductNameContainingIgnoreCase(term);
    }
}
