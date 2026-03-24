package com.example.stock.service.impl;

import com.example.stock.entity.Product;
import com.example.stock.repository.ProductRepository;
import com.example.stock.service.ProductService;
import com.example.stock.exception.CustomException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;

    public ProductServiceImpl(ProductRepository repo) {
        this.repo = repo;
    }

    @Override
    public Product addProduct(Product product) {
        return repo.save(product);
    }

    @Override
    public Product updateProduct(int id, Product product) {
        Product p = repo.findById(id)
                .orElseThrow(() -> new CustomException("Product not found"));

        p.setName(product.getName());
        p.setCategory(product.getCategory());
        p.setCompany(product.getCompany());
        p.setQuantity(product.getQuantity());
        p.setPrice(product.getPrice());

        return repo.save(p);
    }

    @Override
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    @Override
    public List<Product> searchByName(String name) {
        return repo.findByName(name);
    }

    @Override
    public List<Product> searchByCategory(String category) {
        return repo.findByCategory(category);
    }

    @Override
    public List<Product> searchByCompany(String company) {
        return repo.findByCompany(company);
    }
}