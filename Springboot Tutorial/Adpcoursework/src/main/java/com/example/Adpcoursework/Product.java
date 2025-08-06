package com.example.Adpcoursework;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Product {

    @Id
    @GeneratedValue
    private long id;
    private String description;
    private Double weight;
    private Boolean instock;
    private Double heCode;
    private Boolean ihValue;

    public Product(){}

    public Product( long id, String description, Double weight, Boolean instock, Double heCode, Boolean ihValue) {
        this.id = id;
        this.description = description;
        this.weight = weight;
        this.instock = instock;
        this.heCode = heCode;
        this.ihValue = ihValue;

    }

    public long getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public Double getWeight() {
        return weight;
    }

    public Boolean getInstock() {
        return instock;
    }

    public Double getHeCode() {
        return heCode;
    }

    public Boolean getIhValue() {
        return ihValue;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public void setInstock(Boolean instock) {
        this.instock = instock;
    }

    public void setHeCode(Double heCode) {
        this.heCode = heCode;
    }

    public void setIhValue(Boolean ihValue) {
        this.ihValue = ihValue;
    }
}
