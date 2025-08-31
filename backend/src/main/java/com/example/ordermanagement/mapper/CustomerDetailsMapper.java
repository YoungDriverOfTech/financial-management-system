package com.example.ordermanagement.mapper;

import com.example.ordermanagement.dto.CustomerDTO;
import com.example.ordermanagement.entity.CustomerDetails;
import org.apache.ibatis.annotations.Mapper;

import java.util.Optional;


@Mapper
public interface CustomerDetailsMapper {

    // 顧客詳細情報作成
    int insert(CustomerDetails customerDetails);

    Optional<CustomerDetails> findByMyNumber(String myNumber);

    void updateById(CustomerDetails customerDetails);


    void deleteByCustomerId(Long id);
}