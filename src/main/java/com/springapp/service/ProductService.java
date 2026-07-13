package com.springapp.service;

import com.springapp.controller.ProductController;
import com.springapp.dto.ProductDto;
import com.springapp.model.Product;
import com.springapp.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    public void save(Product product){
        productRepository.save(product);
    }

    public ProductDto getById(int id) {
        return productRepository.getById(id);
    }

    public void updateStock(int id, int quantity) {
        productRepository.updateStock(id,quantity);
    }

    public Map<String, Integer> countProductsByVendor() {
        return productRepository.countProductsByVendor();
    }
}
