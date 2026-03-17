package com.prueba_tecnica.spring_jp.ControllerN;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.prueba_tecnica.spring_jp.ModelN.Products;
import com.prueba_tecnica.spring_jp.ServiceN.ProductService;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping
    public List<Products> getAllProducts() {
        return service.getAllProducts();
    }

    @GetMapping("/{id}")
    public Products getProductById(@PathVariable Long id) {
        return service.getProductById(id);
    }

    @PostMapping
    public Products createProduct(@RequestBody Products product) {
        return service.createProduct(product);
    }

    @PutMapping("/{id}")
    public Products updateProduct(@PathVariable Long id, @RequestBody Products productDetails) {
        return service.updateProduct(id, productDetails);
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        service.deleteProduct(id);
    }
}
