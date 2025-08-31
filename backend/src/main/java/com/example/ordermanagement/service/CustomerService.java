package com.example.ordermanagement.service;

import com.example.ordermanagement.dto.CustomerDTO;
import com.example.ordermanagement.entity.Customer;
import com.example.ordermanagement.entity.CustomerDetails;
import com.example.ordermanagement.mapper.CustomerDetailsMapper;
import com.example.ordermanagement.mapper.CustomerMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CustomerService {

    @Autowired
    private CustomerMapper customerMapper;

    @Autowired
    private CustomerDetailsMapper customerDetailsMapper;

    /**
     * 全顧客を取得
     */
    public List<Customer> getAllCustomers() {
        return customerMapper.findAll();
    }

    /**
     * IDで顧客を取得
     */
    public Optional<CustomerDTO> getCustomerById(Long id) {
        return customerMapper.findAllInfoById(id);
    }

    /**
     * メールアドレスで顧客を検索
     */
    public Optional<Customer> getCustomerByEmail(String email) {
        return customerMapper.findByEmail(email);
    }

    /**
     * 新規顧客を作成
     */
    public void createCustomer(CustomerDTO customerDTO) {
        // メールアドレスの重複チェック
        Optional<Customer> existingCustomer = customerMapper.findByEmail(customerDTO.getEmail());
        if (existingCustomer.isPresent()) {
            throw new RuntimeException("このメールアドレスは既に登録されています");
        }

        // entity作成
        Customer customer = new Customer();
        customer.setName(customerDTO.getName());
        customer.setEmail(customerDTO.getEmail());
        customer.setPhone(customerDTO.getPhone());
        // 作成日時設定
        customer.setCreatedAt(LocalDateTime.now());

        // ユーザー情報登録
        int result = customerMapper.insert(customer);
        if (result <= 0) {
            throw new RuntimeException("顧客の登録に失敗しました");
        }

        // ユーザー詳細情報登録
        CustomerDetails customerDetails = new CustomerDetails();
        customerDetails.setCustomerId(customer.getId());
        customerDetails.setAddress(customerDTO.getAddress());
        customerDetails.setMyNumber(customerDTO.getMyNumber());
        customerDetails.setBirthday(customerDTO.getBirthday());

        // mynumber check
        Optional<CustomerDetails> existingCustomerDetails = customerDetailsMapper.findByMyNumber(customerDetails.getMyNumber());
        if (existingCustomerDetails.isPresent()) {
            throw new RuntimeException("この個人番号は既に登録されています");
        }

        int results = customerDetailsMapper.insert(customerDetails);
        if (results <= 0) {
            throw new RuntimeException("顧客の詳細情報登録に失敗しました");
        }
    }

    /**
     * 顧客情報を更新
     */
    public Customer updateCustomer(Long id, Customer customer) {
        // 存在チェック
        Optional<Customer> existingCustomer = customerMapper.findById(id);
        if (existingCustomer.isEmpty()) {
            throw new RuntimeException("顧客が見つかりません");
        }

        // メールアドレス重複チェック（自分以外）
        Optional<Customer> customerWithSameEmail = customerMapper.findByEmail(customer.getEmail());
        if (customerWithSameEmail.isPresent() && !customerWithSameEmail.get().getId().equals(id)) {
            throw new RuntimeException("このメールアドレスは既に他の顧客で使用されています");
        }

        // IDを設定して更新
        customer.setId(id);
        customer.setCreatedAt(existingCustomer.get().getCreatedAt()); // 作成日は変更しない

        int result = customerMapper.update(customer);
        if (result <= 0) {
            throw new RuntimeException("顧客の更新に失敗しました");
        }

        return customer;
    }

    /**
     * 顧客を削除
     */
    public boolean deleteCustomer(Long id) {
        // 存在チェック
        Optional<Customer> customer = customerMapper.findById(id);
        if (customer.isEmpty()) {
            throw new RuntimeException("顧客が見つかりません");
        }

        int result = customerMapper.deleteById(id);
        return result > 0;
    }

    /**
     * 顧客数を取得
     */
    public int getCustomerCount() {
        return customerMapper.count();
    }

    /**
     * 名前で顧客を検索
     */
    public List<Customer> searchCustomersByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return getAllCustomers();
        }
        return customerMapper.findByNameContaining(name.trim());
    }
}