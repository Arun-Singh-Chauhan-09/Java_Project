package com.ecommerce.service;

import com.ecommerce.dao.ProductDao;
import com.ecommerce.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductDao productDao;

    @Autowired
    public ProductService(ProductDao productDao) {
        this.productDao = productDao;
    }

    public Product saveProduct(Product product) {
        return productDao.saveProduct(product);
    }

    public Product updateProduct(Long id, Product product) {
        Product existingProduct = productDao.findProductById(id);
        if(existingProduct == null) {
            throw new RuntimeException("Product not found with id: " + id);
        }
        existingProduct.setName(product.getName());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setStock(product.getStock());
        return productDao.saveProduct(existingProduct);
    }

    public Product getProductById(Long id) {
        Product existingProduct = productDao.findProductById(id);
        if(existingProduct == null) {
            throw new RuntimeException("Product not found with id: " + id);
        }
        return existingProduct;
    }

    public List<Product> getAllProducts() {
        return productDao.findAllProducts();
    }

    public Page<Product> getProductsByCriteria(String name, Pageable pageable) {
        return productDao.findProductsByCriteria(name, pageable);
    }
}
