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
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.ArgumentMatchers.*;
//import static org.mockito.Mockito.*;
//
//@ExtendWith(MockitoExtension.class)
//class CustomerControllerCompleteTest {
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
//    void getAllCustomers_WhenServiceReturnsEmptyList_ShouldReturnOkWithEmptyList() {
//        when(customerService.getAllCustomers()).thenReturn(Arrays.asList());
//
//        ResponseEntity<List<Customer>> response = customerController.getAllCustomers();
//
//        assertEquals(HttpStatus.OK, response.getStatusCode());
//        assertTrue(response.getBody().isEmpty());
//    }
//
//    @Test
//    void getAllCustomers_WhenServiceThrowsException_ShouldReturnInternalServerError() {
//        when(customerService.getAllCustomers()).thenThrow(new RuntimeException("Database connection failed"));
//
//        ResponseEntity<List<Customer>> response = customerController.getAllCustomers();
//
//        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
//        assertNull(response.getBody());
//    }
//
//    @Test
//    void getCustomerById_WhenServiceThrowsException_ShouldReturnInternalServerError() {
//        when(customerService.getCustomerById(1L)).thenThrow(new RuntimeException("Database error"));
//
//        ResponseEntity<Customer> response = customerController.getCustomerById(1L);
//
//        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
//    }
//
//    @Test
//    void getCustomerByEmail_WhenServiceThrowsException_ShouldReturnInternalServerError() {
//        when(customerService.getCustomerByEmail("test@example.com"))
//                .thenThrow(new RuntimeException("Database error"));
//
//        ResponseEntity<Customer> response = customerController.getCustomerByEmail("test@example.com");
//
//        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
//    }
//
//    @Test
//    void searchCustomers_WhenServiceThrowsException_ShouldReturnInternalServerError() {
//        when(customerService.searchCustomersByName("test")).thenThrow(new RuntimeException("Search failed"));
//
//        ResponseEntity<List<Customer>> response = customerController.searchCustomers("test");
//
//        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
//    }
//
//    @Test
//    void createCustomer_WhenServiceThrowsNullPointerException_ShouldReturnBadRequest() {
//        Customer newCustomer = new Customer();
//        newCustomer.setName("Test");
//        newCustomer.setEmail("test@example.com");
//
//        when(customerService.createCustomer(any(Customer.class)))
//                .thenThrow(new NullPointerException("Unexpected error"));
//
//        ResponseEntity<?> response = customerController.createCustomer(newCustomer);
//
//        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
//        assertTrue(response.getBody() instanceof Map);
//        @SuppressWarnings("unchecked")
//        Map<String, String> errorResponse = (Map<String, String>) response.getBody();
//        assertEquals("Unexpected error", errorResponse.get("error"));
//    }
//
//    @Test
//    void updateCustomer_WhenServiceThrowsNullPointerException_ShouldReturnBadRequest() {
//        Customer updateData = new Customer();
//        updateData.setName("Updated");
//
//        when(customerService.updateCustomer(eq(1L), any(Customer.class)))
//                .thenThrow(new NullPointerException("Unexpected error"));
//
//        ResponseEntity<?> response = customerController.updateCustomer(1L, updateData);
//
//        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
//        assertTrue(response.getBody() instanceof Map);
//        @SuppressWarnings("unchecked")
//        Map<String, String> errorResponse = (Map<String, String>) response.getBody();
//        assertEquals("Unexpected error", errorResponse.get("error"));
//    }
//
//    @Test
//    void updateCustomer_WhenServiceThrowsRuntimeExceptionWithOtherMessage_ShouldReturnBadRequest() {
//        Customer updateData = new Customer();
//        updateData.setName("Updated");
//
//        when(customerService.updateCustomer(eq(1L), any(Customer.class)))
//                .thenThrow(new RuntimeException("Some other error"));
//
//        ResponseEntity<?> response = customerController.updateCustomer(1L, updateData);
//
//        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
//        assertTrue(response.getBody() instanceof Map);
//        @SuppressWarnings("unchecked")
//        Map<String, String> errorResponse = (Map<String, String>) response.getBody();
//        assertEquals("Some other error", errorResponse.get("error"));
//    }
//
//    @Test
//    void deleteCustomer_WhenServiceReturnsFalse_ShouldReturnNotFound() {
//        when(customerService.deleteCustomer(1L)).thenReturn(false);
//
//        ResponseEntity<?> response = customerController.deleteCustomer(1L);
//
//        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
//    }
//
//    @Test
//    void deleteCustomer_WhenServiceThrowsNullPointerException_ShouldReturnBadRequest() {
//        when(customerService.deleteCustomer(1L)).thenThrow(new NullPointerException("Unexpected error"));
//
//        ResponseEntity<?> response = customerController.deleteCustomer(1L);
//
//        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
//        assertTrue(response.getBody() instanceof Map);
//        @SuppressWarnings("unchecked")
//        Map<String, String> errorResponse = (Map<String, String>) response.getBody();
//        assertEquals("Unexpected error", errorResponse.get("error"));
//    }
//
//    @Test
//    void deleteCustomer_WhenServiceThrowsRuntimeExceptionWithOtherMessage_ShouldReturnBadRequest() {
//        when(customerService.deleteCustomer(1L))
//                .thenThrow(new RuntimeException("Cannot delete customer"));
//
//        ResponseEntity<?> response = customerController.deleteCustomer(1L);
//
//        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
//        assertTrue(response.getBody() instanceof Map);
//        @SuppressWarnings("unchecked")
//        Map<String, String> errorResponse = (Map<String, String>) response.getBody();
//        assertEquals("Cannot delete customer", errorResponse.get("error"));
//    }
//
//    @Test
//    void getCustomerCount_WhenServiceThrowsException_ShouldReturnInternalServerError() {
//        when(customerService.getCustomerCount()).thenThrow(new RuntimeException("Count failed"));
//
//        ResponseEntity<Map<String, Integer>> response = customerController.getCustomerCount();
//
//        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
//    }
//
//    @Test
//    void searchCustomers_WithNullParameter_ShouldCallService() {
//        List<Customer> expectedCustomers = Arrays.asList(testCustomer);
//        when(customerService.searchCustomersByName(null)).thenReturn(expectedCustomers);
//
//        ResponseEntity<List<Customer>> response = customerController.searchCustomers(null);
//
//        assertEquals(HttpStatus.OK, response.getStatusCode());
//        assertEquals(expectedCustomers, response.getBody());
//        verify(customerService, times(1)).searchCustomersByName(null);
//    }
//}