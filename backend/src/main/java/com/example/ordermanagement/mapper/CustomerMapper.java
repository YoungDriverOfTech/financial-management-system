package com.example.ordermanagement.mapper;

import com.example.ordermanagement.dto.CustomerDTO;
import com.example.ordermanagement.entity.Customer;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Optional;

@Mapper
public interface CustomerMapper {

    // 全顧客取得
    List<CustomerDTO> findAll();

    // IDで顧客取得
    Optional<Customer> findById(Long id);

    // IDで全部顧客取得
    Optional<CustomerDTO> findAllInfoById(Long id);

    // メールアドレスで顧客検索
    Optional<Customer> findByEmail(String email);

    // 顧客作成
    int insert(Customer customer);

    // 顧客更新
    int update(Customer customer);

    // 顧客削除
    int deleteById(Long id);

    // 顧客数カウント
    int count();

    // 名前検索
    List<Customer> findByNameContaining(String name);

    void updateById(Customer customer);
}