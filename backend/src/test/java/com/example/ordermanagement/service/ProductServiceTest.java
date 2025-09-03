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
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    public static final String INVESTMENT = "投資信託";
    public static final String RISK_LEVEL_MID = "中";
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
    void testNoNameAdd_1(){
        FinancialProducts products = new FinancialProducts();
        products.setName("");

        RuntimeException ex = assertThrows(RuntimeException.class, () ->productService.add(products));
        Assertions.assertEquals("nameは必須です",ex.getMessage());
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
    void testInvalidRiskLevelForAdd_3(){
        FinancialProducts financialProducts = new FinancialProducts();
        financialProducts.setName("ビットコイン");
        financialProducts.setProductType("ローン");
        financialProducts.setRiskLevel("1");

        RuntimeException ex = assertThrows(RuntimeException.class, () ->productService.add(financialProducts));
        Assertions.assertEquals("リスクレベルが正しくありません",ex.getMessage());
    }

    @Test
    void testInvalidRiskLevelForAdd_4(){
        FinancialProducts financialProducts = new FinancialProducts();
        financialProducts.setName("ビットコイン");
        financialProducts.setProductType("保険");
        financialProducts.setRiskLevel("1");

        RuntimeException ex = assertThrows(RuntimeException.class, () -> productService.add(financialProducts));
        Assertions.assertEquals("リスクレベルが正しくありません",ex.getMessage());
    }

    @Test
    void testAdd1(){
        FinancialProducts products = new FinancialProducts();
        LocalDateTime now = LocalDateTime.now();
        products.setName("lili");
        products.setProductType("投資信託");
        products.setRiskLevel(RISK_LEVEL_MID);
        products.setCreatedAt(now);

        doNothing().when(productMapper).add(products);

        productService.add(products);
    }

    @Test
    void testAdd2(){
        FinancialProducts financialProducts = new FinancialProducts();
        LocalDateTime now = LocalDateTime.now();
        financialProducts.setName("lili");
        financialProducts.setProductType("投資信託");
        financialProducts.setRiskLevel("低");
        financialProducts.setCreatedAt(now);

        doNothing().when(productMapper).add(financialProducts);
        productService.add(financialProducts);
    }

    @Test
    void testAdd3(){
        FinancialProducts financialProducts = new FinancialProducts();
        LocalDateTime now = LocalDateTime.now();
        financialProducts.setName("lili");
        financialProducts.setProductType("投資信託");
        financialProducts.setRiskLevel("高");
        financialProducts.setCreatedAt(now);

        doNothing().when(productMapper).add(financialProducts);
        productService.add(financialProducts);
    }

    @Test
    void testUpdateProduct(){
        FinancialProducts financialProducts = new FinancialProducts();
        LocalDateTime now = LocalDateTime.now();
        financialProducts.setId(1L);
        financialProducts.setName("lili");
        financialProducts.setProductType("投資信託");
        financialProducts.setRiskLevel("高");
        financialProducts.setCreatedAt(now);

        doNothing().when(productMapper).updateProduct(financialProducts);
        productService.updateProduct(financialProducts);
    }

    @Test
    void testDeleteProduct(){
        FinancialProducts financialProducts = new FinancialProducts();
        financialProducts.setId(1L);
        doNothing().when(productMapper).deleteProduct(1L);
        productService.deleteProduct(1L);
    }

    @Test
    void testGetProductById_1() {
        // 期待データを作る
        LocalDateTime now = LocalDateTime.now();
        FinancialProducts expectedResult = new FinancialProducts();
        expectedResult.setId(1L);
        expectedResult.setName("ビットコイン");
        expectedResult.setProductType("投資信託");
        expectedResult.setRiskLevel("低");
        expectedResult.setCreatedAt(now);

        // 依頼クラスの行いをモックする
        when(productMapper.getProductById(any())).thenReturn(expectedResult);

        // テストメソッドを実行する
        FinancialProducts result = productService.getProductById(1L);

        // 結果確認
        Assertions.assertEquals(expectedResult, result);
        Assertions.assertEquals(expectedResult.getId(), result.getId());
        Assertions.assertEquals(expectedResult.getName(), result.getName());
        Assertions.assertEquals(expectedResult.getProductType(), result.getProductType());
        Assertions.assertEquals(expectedResult.getRiskLevel(), result.getRiskLevel());
        Assertions.assertEquals(expectedResult.getCreatedAt(), result.getCreatedAt());
    }

    @Test
    void testGetAllProducts(){
        List<FinancialProducts> list = new ArrayList<>();
        FinancialProducts financialProducts1 = new FinancialProducts();
        LocalDateTime now = LocalDateTime.now();
        financialProducts1.setId(1L);
        financialProducts1.setName("ビットコイン");
        financialProducts1.setProductType("投資信託");
        financialProducts1.setRiskLevel("低");
        financialProducts1.setCreatedAt(now);
        list.add(financialProducts1);

        FinancialProducts financialProducts2 = new FinancialProducts();
        financialProducts2.setId(2L);
        financialProducts2.setName("lili");
        financialProducts2.setProductType("ローン");
        financialProducts2.setRiskLevel("低");
        financialProducts2.setCreatedAt(now);
        list.add(financialProducts2);

        when(productMapper.getAllProducts(INVESTMENT,"中")).thenReturn(list);
        List<FinancialProducts> allProducts = productService.getAllProducts("投資信託", "中");
        Assertions.assertEquals(list,allProducts);

    }
}