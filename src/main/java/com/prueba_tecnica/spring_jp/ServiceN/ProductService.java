package com.prueba_tecnica.spring_jp.ServiceN;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prueba_tecnica.spring_jp.ModelN.Products;
import com.prueba_tecnica.spring_jp.RepositoryN.InnerRepoProducts;



@Service
public class ProductService {

    @Autowired
    private InnerRepoProducts repository;

    public List<Products> getAllProducts() {
        return repository.findAll();
    }

    public Products getProductById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Products createProduct(Products product) {
        return repository.save(product);
    }

    public Products updateProduct(Long id, Products productDetails) {

        Products product = repository.findById(id).orElse(null);

        if (product != null) {
            product.setNameProduct(productDetails.getNameProduct());
            product.setDescProduct(productDetails.getDescProduct());
            product.setPriceProduct(productDetails.getPriceProduct());
            product.setCreatedDateProduct(productDetails.getCreatedDateProduct());

            return repository.save(product);
        }

        return null;
    }

    public void deleteProduct(Long id) {
        repository.deleteById(id);
    }
}