package com.example.ordermanagement.mapper;

import com.example.ordermanagement.dto.AccountDTO;
import jakarta.validation.Valid;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface AccountMapper {
    void add(@Valid AccountDTO accountDTO);

    Long getAccountNumber(String accountNumber);


    List<AccountDTO> getAllAccounts();
}
