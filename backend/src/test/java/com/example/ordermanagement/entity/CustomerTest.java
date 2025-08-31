//package com.example.ordermanagement.entity;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.time.LocalDateTime;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class CustomerTest {
//
//    private Customer customer;
//
//    @BeforeEach
//    void setUp() {
//        customer = new Customer();
//    }
//
//    @Test
//    void defaultConstructor_ShouldCreateEmptyCustomer() {
//        Customer newCustomer = new Customer();
//
//        assertNull(newCustomer.getId());
//        assertNull(newCustomer.getName());
//        assertNull(newCustomer.getEmail());
//        assertNull(newCustomer.getPhone());
//        assertNull(newCustomer.getCreatedAt());
//    }
//
//    @Test
//    void parameterizedConstructor_ShouldSetFieldsAndCreatedAt() {
//        String name = "田中太郎";
//        String email = "tanaka@example.com";
//        String phone = "090-1234-5678";
//
//        Customer customer = new Customer(name, email, phone);
//
//        assertEquals(name, customer.getName());
//        assertEquals(email, customer.getEmail());
//        assertEquals(phone, customer.getPhone());
//        assertNotNull(customer.getCreatedAt());
//        assertNull(customer.getId());
//    }
//
//    @Test
//    void setId_ShouldSetIdCorrectly() {
//        Long expectedId = 123L;
//
//        customer.setId(expectedId);
//
//        assertEquals(expectedId, customer.getId());
//    }
//
//    @Test
//    void setName_ShouldSetNameCorrectly() {
//        String expectedName = "佐藤花子";
//
//        customer.setName(expectedName);
//
//        assertEquals(expectedName, customer.getName());
//    }
//
//    @Test
//    void setEmail_ShouldSetEmailCorrectly() {
//        String expectedEmail = "sato@example.com";
//
//        customer.setEmail(expectedEmail);
//
//        assertEquals(expectedEmail, customer.getEmail());
//    }
//
//    @Test
//    void setPhone_ShouldSetPhoneCorrectly() {
//        String expectedPhone = "080-9876-5432";
//
//        customer.setPhone(expectedPhone);
//
//        assertEquals(expectedPhone, customer.getPhone());
//    }
//
//    @Test
//    void setCreatedAt_ShouldSetCreatedAtCorrectly() {
//        LocalDateTime expectedDateTime = LocalDateTime.now();
//
//        customer.setCreatedAt(expectedDateTime);
//
//        assertEquals(expectedDateTime, customer.getCreatedAt());
//    }
//
//    @Test
//    void toString_ShouldReturnCorrectFormat() {
//        customer.setId(1L);
//        customer.setName("テスト太郎");
//        customer.setEmail("test@example.com");
//        customer.setPhone("090-0000-0000");
//        LocalDateTime testTime = LocalDateTime.of(2023, 1, 1, 10, 0, 0);
//        customer.setCreatedAt(testTime);
//
//        String result = customer.toString();
//
//        assertTrue(result.contains("Customer{"));
//        assertTrue(result.contains("id=1"));
//        assertTrue(result.contains("name='テスト太郎'"));
//        assertTrue(result.contains("email='test@example.com'"));
//        assertTrue(result.contains("phone='090-0000-0000'"));
//        assertTrue(result.contains("createdAt=" + testTime));
//    }
//
//    @Test
//    void setAllFields_ShouldSetAllFieldsCorrectly() {
//        Long id = 100L;
//        String name = "山田次郎";
//        String email = "yamada@example.com";
//        String phone = "070-1111-2222";
//        LocalDateTime createdAt = LocalDateTime.now();
//
//        customer.setId(id);
//        customer.setName(name);
//        customer.setEmail(email);
//        customer.setPhone(phone);
//        customer.setCreatedAt(createdAt);
//
//        assertEquals(id, customer.getId());
//        assertEquals(name, customer.getName());
//        assertEquals(email, customer.getEmail());
//        assertEquals(phone, customer.getPhone());
//        assertEquals(createdAt, customer.getCreatedAt());
//    }
//}