//package com.example.ordermanagement.controller;
//
//import com.example.ordermanagement.entity.Customer;
//import com.example.ordermanagement.service.CustomerService;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//
//import java.time.LocalDateTime;
//import java.util.Arrays;
//import java.util.List;
//import java.util.Map;
//import java.util.Optional;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.ArgumentMatchers.*;
//import static org.mockito.Mockito.*;
//
//@ExtendWith(MockitoExtension.class)
//class CustomerControllerUnitTest {
//
//    @Mock
//    private CustomerService customerService;
//
//    @InjectMocks
//    private CustomerController customerController;
//
//    private Customer testCustomer;
//
//    @BeforeEach
//    void setUp() {
//        testCustomer = new Customer();
//        testCustomer.setId(1L);
//        testCustomer.setName("田中太郎");
//        testCustomer.setEmail("tanaka@example.com");
//        testCustomer.setPhone("090-1234-5678");
//        testCustomer.setCreatedAt(LocalDateTime.now());
//    }
//
//    @Test
//    void getAllCustomers_WhenServiceReturnsCustomers_ShouldReturnOkWithCustomers() {
//        List<Customer> expectedCustomers = Arrays.asList(testCustomer);
//        when(customerService.getAllCustomers()).thenReturn(expectedCustomers);
//
//        ResponseEntity<List<Customer>> response = customerController.getAllCustomers();
//
//        assertEquals(HttpStatus.OK, response.getStatusCode());
//        assertEquals(expectedCustomers, response.getBody());
//        verify(customerService, times(1)).getAllCustomers();
//    }
//
//    @Test
//    void getAllCustomers_WhenServiceThrowsException_ShouldReturnInternalServerError() {
//        when(customerService.getAllCustomers()).thenThrow(new RuntimeException("Database error"));
//
//        ResponseEntity<List<Customer>> response = customerController.getAllCustomers();
//
//        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
//        verify(customerService, times(1)).getAllCustomers();
//    }
//
//    @Test
//    void getCustomerById_WhenCustomerExists_ShouldReturnOkWithCustomer() {
//        when(customerService.getCustomerById(1L)).thenReturn(Optional.of(testCustomer));
//
//        ResponseEntity<Customer> response = customerController.getCustomerById(1L);
//
//        assertEquals(HttpStatus.OK, response.getStatusCode());
//        assertEquals(testCustomer, response.getBody());
//        verify(customerService, times(1)).getCustomerById(1L);
//    }
//
//    @Test
//    void getCustomerById_WhenCustomerDoesNotExist_ShouldReturnNotFound() {
//        when(customerService.getCustomerById(999L)).thenReturn(Optional.empty());
//
//        ResponseEntity<Customer> response = customerController.getCustomerById(999L);
//
//        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
//        verify(customerService, times(1)).getCustomerById(999L);
//    }
//
//    @Test
//    void getCustomerByEmail_WhenCustomerExists_ShouldReturnOkWithCustomer() {
//        when(customerService.getCustomerByEmail("tanaka@example.com")).thenReturn(Optional.of(testCustomer));
//
//        ResponseEntity<Customer> response = customerController.getCustomerByEmail("tanaka@example.com");
//
//        assertEquals(HttpStatus.OK, response.getStatusCode());
//        assertEquals(testCustomer, response.getBody());
//        verify(customerService, times(1)).getCustomerByEmail("tanaka@example.com");
//    }
//
//    @Test
//    void createCustomer_WhenValidCustomer_ShouldReturnCreatedWithCustomer() {
//        Customer newCustomer = new Customer();
//        newCustomer.setName("新規顧客");
//        newCustomer.setEmail("new@example.com");
//
//        Customer createdCustomer = new Customer();
//        createdCustomer.setId(2L);
//        createdCustomer.setName("新規顧客");
//        createdCustomer.setEmail("new@example.com");
//
//        when(customerService.createCustomer(any(Customer.class))).thenReturn(createdCustomer);
//
//        ResponseEntity<?> response = customerController.createCustomer(newCustomer);
//
//        assertEquals(HttpStatus.CREATED, response.getStatusCode());
//        assertEquals(createdCustomer, response.getBody());
//        verify(customerService, times(1)).createCustomer(any(Customer.class));
//    }
//
//    @Test
//    void createCustomer_WhenServiceThrowsRuntimeException_ShouldReturnBadRequest() {
//        Customer newCustomer = new Customer();
//        newCustomer.setEmail("existing@example.com");
//
//        when(customerService.createCustomer(any(Customer.class)))
//                .thenThrow(new RuntimeException("このメールアドレスは既に登録されています"));
//
//        ResponseEntity<?> response = customerController.createCustomer(newCustomer);
//
//        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
//        assertTrue(response.getBody() instanceof Map);
//        @SuppressWarnings("unchecked")
//        Map<String, String> errorResponse = (Map<String, String>) response.getBody();
//        assertEquals("このメールアドレスは既に登録されています", errorResponse.get("error"));
//        verify(customerService, times(1)).createCustomer(any(Customer.class));
//    }
//
//    @Test
//    void updateCustomer_WhenValidUpdate_ShouldReturnOkWithUpdatedCustomer() {
//        Customer updateData = new Customer();
//        updateData.setName("田中次郎");
//        updateData.setEmail("tanaka.jiro@example.com");
//
//        Customer updatedCustomer = new Customer();
//        updatedCustomer.setId(1L);
//        updatedCustomer.setName("田中次郎");
//        updatedCustomer.setEmail("tanaka.jiro@example.com");
//
//        when(customerService.updateCustomer(eq(1L), any(Customer.class))).thenReturn(updatedCustomer);
//
//        ResponseEntity<?> response = customerController.updateCustomer(1L, updateData);
//
//        assertEquals(HttpStatus.OK, response.getStatusCode());
//        assertEquals(updatedCustomer, response.getBody());
//        verify(customerService, times(1)).updateCustomer(eq(1L), any(Customer.class));
//    }
//
//    @Test
//    void updateCustomer_WhenCustomerNotFound_ShouldReturnNotFound() {
//        Customer updateData = new Customer();
//        updateData.setName("テスト");
//
//        when(customerService.updateCustomer(eq(999L), any(Customer.class)))
//                .thenThrow(new RuntimeException("顧客が見つかりません"));
//
//        ResponseEntity<?> response = customerController.updateCustomer(999L, updateData);
//
//        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
//        verify(customerService, times(1)).updateCustomer(eq(999L), any(Customer.class));
//    }
//
//    @Test
//    void deleteCustomer_WhenCustomerExists_ShouldReturnOkWithMessage() {
//        when(customerService.deleteCustomer(1L)).thenReturn(true);
//
//        ResponseEntity<?> response = customerController.deleteCustomer(1L);
//
//        assertEquals(HttpStatus.OK, response.getStatusCode());
//        assertTrue(response.getBody() instanceof Map);
//        @SuppressWarnings("unchecked")
//        Map<String, String> messageResponse = (Map<String, String>) response.getBody();
//        assertEquals("顧客が正常に削除されました", messageResponse.get("message"));
//        verify(customerService, times(1)).deleteCustomer(1L);
//    }
//
//    @Test
//    void deleteCustomer_WhenCustomerNotFound_ShouldReturnNotFound() {
//        when(customerService.deleteCustomer(999L))
//                .thenThrow(new RuntimeException("顧客が見つかりません"));
//
//        ResponseEntity<?> response = customerController.deleteCustomer(999L);
//
//        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
//        verify(customerService, times(1)).deleteCustomer(999L);
//    }
//
//    @Test
//    void getCustomerCount_ShouldReturnOkWithCount() {
//        when(customerService.getCustomerCount()).thenReturn(10);
//
//        ResponseEntity<Map<String, Integer>> response = customerController.getCustomerCount();
//
//        assertEquals(HttpStatus.OK, response.getStatusCode());
//        assertNotNull(response.getBody());
//        assertEquals(10, response.getBody().get("count"));
//        verify(customerService, times(1)).getCustomerCount();
//    }
//
//    @Test
//    void searchCustomers_ShouldReturnOkWithMatchingCustomers() {
//        List<Customer> expectedCustomers = Arrays.asList(testCustomer);
//        when(customerService.searchCustomersByName("田中")).thenReturn(expectedCustomers);
//
//        ResponseEntity<List<Customer>> response = customerController.searchCustomers("田中");
//
//        assertEquals(HttpStatus.OK, response.getStatusCode());
//        assertEquals(expectedCustomers, response.getBody());
//        verify(customerService, times(1)).searchCustomersByName("田中");
//    }
//}