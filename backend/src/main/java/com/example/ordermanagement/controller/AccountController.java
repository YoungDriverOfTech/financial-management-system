package com.example.ordermanagement.controller;

import com.example.ordermanagement.dto.AccountDTO;
import com.example.ordermanagement.dto.CustomerDTO;
import com.example.ordermanagement.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;


@RestController
@RequestMapping("/api/accounts")
@CrossOrigin(origins = "http://localhost:5173")
public class AccountController {

    @Autowired
    private AccountService accountService;
    /**
     * 新規アカウントを作成
     */
    @PostMapping
    public ResponseEntity<?> createCustomer(@Valid @RequestBody AccountDTO accountDTO) {
        try {
            accountService.add(accountDTO);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("サーバー内部エラーが発生しました");
        }
    }

    // get accounts
    @GetMapping
    public ResponseEntity<List<AccountDTO>> getAllAccounts(@RequestParam("name") String name,
                                                           @RequestParam("email") String email,
                                                           @RequestParam("phone") String phone,
                                                           @RequestParam("address") String address,
                                                           @RequestParam("myNumber") String myNumber,
                                                           @RequestParam("birthday") String birthday,
                                                           @RequestParam("accountNumber") String accountNumber,
                                                           @RequestParam(value = "customerId", required = false) Long customerId) {
        try {
            List<AccountDTO> accounts = accountService.getAllAccounts(
                    name, email, phone, address, myNumber, birthday, accountNumber,customerId);
            return ResponseEntity.ok(accounts);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


    /**
     * accountを削除
     */
    @DeleteMapping("/{accountId}")
    public ResponseEntity<?> deleteAccount(@PathVariable Long accountId) {
        try {
            accountService.deleteAccount(accountId);
            return ResponseEntity.ok(Map.of("message", "accountが正常に削除されました"));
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
     * IDでaccountを取得
     */
    @GetMapping("/{id}")
    public ResponseEntity<AccountDTO> getAccountById(@PathVariable Long id) {
        try {
            AccountDTO account = accountService.getAccountById(id);
            if (account != null) {
                return ResponseEntity.ok(account);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // update
    @PutMapping
    public ResponseEntity<?> updateAccount(@RequestBody AccountDTO accountDTO) {
        try {
            accountService.updateAccount(accountDTO);
            return ResponseEntity.ok(Map.of("message", "accountが正常に更新されました"));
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