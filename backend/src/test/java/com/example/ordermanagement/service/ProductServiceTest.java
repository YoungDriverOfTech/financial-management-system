package com.example.ordermanagement.service;

import com.example.ordermanagement.entity.FinancialProducts;
import com.example.ordermanagement.mapper.ProductMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    /**
     * テストされるクラス
     */
    @InjectMocks
    private ProductService productService;

    /**
     * テストされるクラスの依頼クラス
     */
    @Mock
    private ProductMapper productMapper;

    @Test
    void testNoNameAdd() {
        // テストデータを作る
        FinancialProducts product = new FinancialProducts();
        product.setName(null);

        // テストメソッドを実行する
        RuntimeException ex = assertThrows(RuntimeException.class, () -> productService.add(product));

        // 結果確認
        Assertions.assertEquals("nameは必須です", ex.getMessage());
    }

    @Test
    void testInvalidProduceTypeForAdd_1() {
        // テストデータを作る
        FinancialProducts product = new FinancialProducts();
        product.setName("ビットコイン");
        product.setProductType("ビットコイン");

        // テストメソッドを実行する
        RuntimeException ex = assertThrows(RuntimeException.class, () -> productService.add(product));

        // 結果確認
        Assertions.assertEquals("商品種別が正しくありません", ex.getMessage());
    }

    @Test
    void testInvalidRiskLevelForAdd_2() {
        // テストデータを作る
        FinancialProducts product = new FinancialProducts();
        product.setName("ビットコイン");
        product.setProductType("投資信託");
        product.setRiskLevel("1");

        // テストメソッドを実行する
        RuntimeException ex = assertThrows(RuntimeException.class, () -> productService.add(product));

        // 結果確認
        Assertions.assertEquals("リスクレベルが正しくありません", ex.getMessage());
    }

    @Test
    void testGetProductById_1() {
        // 期待データを作る
        LocalDateTime now = LocalDateTime.now();
        FinancialProducts expectedResult = new FinancialProducts();
        expectedResult.setId(1L);
        expectedResult.setName("ビットコイン");
        expectedResult.setProductType("投資信託");
        expectedResult.setRiskLevel("1");
        expectedResult.setCreatedAt(now);

        // 依頼クラスの行いをモックする
        when(productMapper.getProductById(any())).thenReturn(expectedResult);

        // テストメソッドを実行する
        FinancialProducts result = productService.getProductById(1L);

        // 結果確認
        // Assertions.assertEquals(expectedResult, result);
        Assertions.assertEquals(expectedResult.getId(), result.getId());
        Assertions.assertEquals(expectedResult.getName(), result.getName());
        Assertions.assertEquals(expectedResult.getProductType(), result.getProductType());
        Assertions.assertEquals(expectedResult.getRiskLevel(), result.getRiskLevel());
        Assertions.assertEquals(expectedResult.getCreatedAt(), result.getCreatedAt());
    }
}