package com.example.ordermanagement.mapper;

import com.example.ordermanagement.dto.AccountDTO;
import jakarta.validation.Valid;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AccountMapper {
    void add(@Valid AccountDTO accountDTO);

    Long getAccountNumber(String accountNumber);
}
