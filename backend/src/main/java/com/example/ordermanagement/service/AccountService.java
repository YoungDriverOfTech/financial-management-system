package com.example.ordermanagement.service;

import com.example.ordermanagement.dto.AccountDTO;
import com.example.ordermanagement.mapper.AccountMapper;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccountService {
    @Autowired
    private AccountMapper accountMapper;

    public void add(@Valid AccountDTO accountDTO) {
        if(accountDTO.getCustomerId() == null){
            throw new RuntimeException("顧客IDは必須です");
        }

        if(!"普通預金".equals(accountDTO.getAccountType())  &&
                !"当座預金".equals(accountDTO.getAccountType()) &&
                !"定期預金".equals(accountDTO.getAccountType())){
            throw new RuntimeException("口座種別が正しくありません");
        }

        String accountNumber = accountDTO.getAccountNumber();
        Long result = accountMapper.getAccountNumber(accountNumber);
        if (result > 0){
            throw new RuntimeException("口座番号は既に存在します");
        }

        accountMapper.add(accountDTO);
    }


    public List<AccountDTO> getAllAccounts(String name, String email, String phone, String address,
                                           String myNumber, String birthday, String accountNumber,Long customerId) {
        List<AccountDTO> accountList = accountMapper.getAllAccounts(name, email, phone, address, myNumber, birthday, accountNumber,customerId);
        return accountList;
    }

    public void deleteAccount(Long accountId) {
        accountMapper.deleteAccount(accountId);
    }

    public AccountDTO getAccountById(Long id) {
        AccountDTO account = accountMapper.getAccountById(id);
        return account;
    }

    public void updateAccount(AccountDTO accountDTO) {
        accountMapper.updateAccount(accountDTO);
    }
}
