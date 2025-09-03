package com.example.ordermanagement.controller;

import com.example.ordermanagement.dto.AccountDTO;
import com.example.ordermanagement.entity.FinancialProducts;
import com.example.ordermanagement.service.AccountService;
import com.example.ordermanagement.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {

    @Autowired
    private ProductService productService;
    /**
     * 新規商品を作成
     */
    @PostMapping
    public ResponseEntity<?> createProduct(@Valid @RequestBody FinancialProducts financialProducts) {
        try {
            productService.add(financialProducts);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("サーバー内部エラーが発生しました");
        }
    }

    // get product
    @GetMapping
    public ResponseEntity<List<FinancialProducts>> getAllProducts(@RequestParam("productType") String productType,
                                                                  @RequestParam("riskLevel") String riskLevel,
                                                                  @RequestParam(value = "id", required = false) Long id) {
        try {
            List<FinancialProducts> financialProducts = productService.getAllProducts(productType,riskLevel);
            return ResponseEntity.ok(financialProducts);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * productを削除
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
        try {
            productService.deleteProduct(id);
            return ResponseEntity.ok(Map.of("message", "productが正常に削除されました"));
        } catch (RuntimeException e) {
            if (e.getMessage().contains("見つかりません")) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "サーバー内部エラーが発生しました"));
        }
    }

    /**
     * IDでproductを取得
     */
    @GetMapping("/{id}")
    public ResponseEntity<FinancialProducts> getAccountById(@PathVariable Long id) {
        try {
            FinancialProducts financialProducts = productService.getProductById(id);
            if (financialProducts != null) {
                return ResponseEntity.ok(financialProducts);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // update
    @PutMapping
    public ResponseEntity<?> updateProduct(@RequestBody  FinancialProducts financialProducts) {
        try {
            productService.updateProduct(financialProducts);
            return ResponseEntity.ok(Map.of("message", "productが正常に更新されました"));
        } catch (RuntimeException e) {
            if (e.getMessage().contains("見つかりません")) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "サーバー内部エラーが発生しました"));
        }
    }

}