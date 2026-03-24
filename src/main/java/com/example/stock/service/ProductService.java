package com.example.stock.service;

import com.example.stock.entity.Product;
import java.util.List;

public interface ProductService {

    Product addProduct(Product product);

    Product updateProduct(int id, Product product);

    List<Product> getAllProducts();

    List<Product> searchByName(String name);

    List<Product> searchByCategory(String category);

    List<Product> searchByCompany(String company);
}