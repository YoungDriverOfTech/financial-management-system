package com.example.ordermanagement.mapper;

import com.example.ordermanagement.dto.AccountDTO;
import com.example.ordermanagement.entity.FinancialProducts;
import jakarta.validation.Valid;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ProductMapper {
    void add(@Valid FinancialProducts financialProducts);

    List<FinancialProducts> getAllProducts(@Param("productType") String productType,
                                           @Param("riskLevel") String riskLevel);

    void deleteProduct(Long id);

    FinancialProducts getProductById(Long id);

    void updateProduct(FinancialProducts financialProducts);
}
