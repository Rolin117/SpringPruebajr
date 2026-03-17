package com.prueba_tecnica.spring_jp.ModelN;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Entity
@Table(name="tb_products")
public class Products {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_product")
    private Long idProduct;

    @Column(name="name_product")
    private String nameProduct;

    @Column(name="description_product")
    private String descProduct;

    @Column(name="price_product")
    private BigDecimal priceProduct;

    @Column(name="created_date_product")
    private LocalDate createdDateProduct;

    public Long getIdProduct() {
        return idProduct;
    }

    public void setIdProduct(Long idProduct) {
        this.idProduct = idProduct;
    }

    public String getNameProduct() {
        return nameProduct;
    }

    public void setNameProduct(String nameProduct) {
        this.nameProduct = nameProduct;
    }

    public String getDescProduct() {
        return descProduct;
    }

    public void setDescProduct(String descProduct) {
        this.descProduct = descProduct;
    }

    public BigDecimal getPriceProduct() {
        return priceProduct;
    }

    public void setPriceProduct(BigDecimal priceProduct) {
        this.priceProduct = priceProduct;
    }

    public LocalDate getCreatedDateProduct() {
        return createdDateProduct;
    }

    public void setCreatedDateProduct(LocalDate createdDateProduct) {
        this.createdDateProduct = createdDateProduct;
    }

    
}