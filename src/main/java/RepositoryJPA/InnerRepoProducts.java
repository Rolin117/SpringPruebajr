package RepositoryJPA;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Model.Products;

@Repository
public interface InnerRepoProducts extends JpaRepository<Products, Long> {
    
        
}

    
