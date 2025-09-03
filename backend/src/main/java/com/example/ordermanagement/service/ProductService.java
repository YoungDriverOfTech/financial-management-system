package com.example.ordermanagement.service;

import com.example.ordermanagement.dto.AccountDTO;
import com.example.ordermanagement.entity.FinancialProducts;
import com.example.ordermanagement.mapper.AccountMapper;
import com.example.ordermanagement.mapper.ProductMapper;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
public class ProductService {
    @Autowired
    private ProductMapper productMapper;

    public void add(@Valid FinancialProducts financialProducts) {
        if(financialProducts.getName() == null || "".equals(financialProducts.getName())){
            throw new RuntimeException("nameは必須です");
        }

        if(!"投資信託".equals(financialProducts.getProductType())  &&
                !"ローン".equals(financialProducts.getProductType()) &&
                !"保険".equals(financialProducts.getProductType())){
            throw new RuntimeException("商品種別が正しくありません");
        }

        if(!"低".equals(financialProducts.getRiskLevel())  &&
                !"中".equals(financialProducts.getRiskLevel()) &&
                !"高'".equals(financialProducts.getRiskLevel())){
            throw new RuntimeException("リスクレベルが正しくありません");
        }
        financialProducts.setCreatedAt(LocalDateTime.now());
        productMapper.add(financialProducts);
    }

    public List<FinancialProducts> getAllProducts(String productType,String riskLevel) {
        List<FinancialProducts> financialProducts = productMapper.getAllProducts(productType,riskLevel);
        return financialProducts;
    }

    public void deleteProduct(Long id) {
        productMapper.deleteProduct(id);
    }

    public FinancialProducts getProductById(Long id) {
        FinancialProducts financialProducts =  productMapper.getProductById(id);
        return financialProducts;
    }

    public void updateProduct(FinancialProducts financialProducts) {
        productMapper.updateProduct(financialProducts);
    }
}
