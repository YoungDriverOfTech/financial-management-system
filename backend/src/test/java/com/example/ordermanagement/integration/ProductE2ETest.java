package com.example.ordermanagement.integration;

import com.example.ordermanagement.entity.FinancialProducts;
import com.example.ordermanagement.mapper.ProductMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ProductE2ETest {

    @Autowired
    private MockMvc mockMvc;

    // 只 mock mapper
    @MockBean
    private ProductMapper productMapper;

    private FinancialProducts product;

    @BeforeEach
    void setUp() {
        product = new FinancialProducts(1L,
                "テスト商品",
                "投資信託",
                "低",
                LocalDateTime.now());
    }

    @Test
    void testE2E_flow() throws Exception {
        // --- 初始查询（空）
        when(productMapper.getAllProducts("投資信託", "低")).thenReturn(new ArrayList<>());

        mockMvc.perform(get("/api/products")
                        .param("productType", "投資信託")
                        .param("riskLevel", "低"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));

        // --- 新增
        doNothing().when(productMapper).add(any(FinancialProducts.class));

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "テスト商品",
                                  "productType": "投資信託",
                                  "riskLevel": "低"
                                }
                                """))
                .andExpect(status().isOk());

        // --- 查询返回 1 个
        when(productMapper.getAllProducts("投資信託", "低")).thenReturn(List.of(product));

        mockMvc.perform(get("/api/products")
                        .param("productType", "投資信託")
                        .param("riskLevel", "低"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("テスト商品"));

        // --- 更新
        doNothing().when(productMapper).updateProduct(any(FinancialProducts.class));

        mockMvc.perform(put("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "id": 1,
                                  "name": "更新商品",
                                  "productType": "投資信託",
                                  "riskLevel": "中"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("productが正常に更新されました"));

        // --- 更新后的查询
        FinancialProducts updated = new FinancialProducts(1L,
                "更新商品",
                "投資信託",
                "中",
                LocalDateTime.now());
        when(productMapper.getAllProducts("投資信託", "中")).thenReturn(List.of(updated));

        mockMvc.perform(get("/api/products")
                        .param("productType", "投資信託")
                        .param("riskLevel", "中"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("更新商品"));

        // --- 删除
        doNothing().when(productMapper).deleteProduct(eq(1L));

        mockMvc.perform(delete("/api/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("productが正常に削除されました"));

        // --- 删除后的查询（空）
        when(productMapper.getAllProducts("投資信託", "中")).thenReturn(new ArrayList<>());

        mockMvc.perform(get("/api/products")
                        .param("productType", "投資信託")
                        .param("riskLevel", "中"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }
}
