package com.vvspickles.vvspickles.services;

import com.vvspickles.vvspickles.models.Product;
import com.vvspickles.vvspickles.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;



    @Autowired
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }



    @Cacheable(value = "products")
    public Page<Product> getAllProducts(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        return productRepository.findAll(pageable);
    }



    @CacheEvict(value = "products", allEntries = true)
    public Product addProduct(Product p) {
        return productRepository.save(p);
    }



    @Cacheable(value = "product", key = "#id")
    public Product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }



    @Caching(evict = {
            @CacheEvict(value = "product", key = "#id"),
            @CacheEvict(value = "products", allEntries = true)
    })
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }



    @Caching(evict = {
            @CacheEvict(value = "product", key = "#id"),
            @CacheEvict(value = "products", allEntries = true)
    })
    public Product updateProduct(Long id, Product updatedProductData) {
        // Step 1: Fetch existing product
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Step 2: Update fields
        existingProduct.setName(updatedProductData.getName());
        existingProduct.setPrice(updatedProductData.getPrice());

        // Step 3: Save updated product
        return productRepository.save(existingProduct);
    }
}
