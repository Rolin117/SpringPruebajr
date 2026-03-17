package com.prueba_tecnica.spring_jp.RepositoryN;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prueba_tecnica.spring_jp.ModelN.Products;


@Repository
public interface InnerRepoProducts extends JpaRepository<Products, Long> {
    
        
}

    
