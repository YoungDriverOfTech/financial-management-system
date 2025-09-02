package com.example.ordermanagement.mapper;

import com.example.ordermanagement.dto.AccountDTO;
import jakarta.validation.Valid;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Optional;

@Mapper
public interface AccountMapper {
    void add(@Valid AccountDTO accountDTO);

    Long getAccountNumber(String accountNumber);


    List<AccountDTO> getAllAccounts(@Param("name") String name,
                                    @Param("email") String email,
                                    @Param("phone") String phone,
                                    @Param("address") String address,
                                    @Param("myNumber") String myNumber,
                                    @Param("birthday") String birthday,
                                    @Param("accountNumber") String accountNumber,
                                    @Param("customerId") Long customerId);

    void deleteAccount(Long accountId);

    AccountDTO getAccountById(Long id);

    void updateAccount(AccountDTO accountDTO);
}
