package Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Model.Products;
import RepositoryJPA.InnerRepoProducts;
import Service.ProductService;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping("/api/Products")
public class RestControllerProducts {
    @Autowired
    private  InnerRepoProducts repository;
    @Autowired
    private  ProductService service;    


    @GetMapping
    public List<Products> getAllProducts() {
        return service.getAllProducts();
    }
    
    @GetMapping("/${id}")
    public Products getProductById(@PathVariable Long idProduct) {
        return service.getProductById(idProduct);
    }
    
    @PostMapping
    public Products createProduct(@Valid @RequestBody Products product) {
        return repository.save(product);
    }

    @PutMapping("/{id}/update")
    public Products updateProducts(@PathVariable Long idProduct, @RequestBody Products ProductsDetails) {
        Products product = service.getProductById(idProduct);
        if (product != null) {
            product.setNameProduct(ProductsDetails.getNameProduct());
            product.setDescProduct(ProductsDetails.getDescProduct());
            product.setPriceProduct(ProductsDetails.getPriceProduct());
            product.setCreatedDateProduct(ProductsDetails.getCreatedDateProduct());
            return service.createProduct(product);
        }
        return null;
    }

    @DeleteMapping("/${id}/delete") 
    public void deleteProduct(@PathVariable Long idProduct) {
        service.deleteProduct(idProduct);
    }
}
