package com.example.ordermanagement.entity;

import java.time.LocalDateTime;

public class FinancialProducts {
    private Long id;
    private String name;
    private String productType;
    private String riskLevel;
    private LocalDateTime createdAt;

    public FinancialProducts() {
    }

    public FinancialProducts(Long id, String name, String productType,
                             String riskLevel, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.productType = productType;
        this.riskLevel = riskLevel;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getProductType() {
        return productType;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
