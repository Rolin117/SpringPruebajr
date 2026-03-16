package Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Model.Products;
import RepositoryJPA.InnerRepoProducts;

@Service
public class ProductService {
    @Autowired
    private InnerRepoProducts productRepo;

    public List<Products> getAllProducts() {
        return productRepo.findAll();
    }

    public Products getProductById(Long idProduct) {
        return productRepo.findById(idProduct).orElse(null);
    }

    public Products createProduct(Products product) {
        Products product1 = productRepo.save(product);
        return product1;
    }

    public Products uptadeProduct(Products product) {
      Products pr = productRepo.save(product);
      return pr;
    }

    public String deleteProduct(Long idProduct) {
        productRepo.deleteById(idProduct);
        return "Producto eliminado exitosamente";
    }
}
