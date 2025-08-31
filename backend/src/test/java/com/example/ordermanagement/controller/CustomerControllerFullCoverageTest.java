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
//import java.util.Map;
//import java.util.Optional;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.ArgumentMatchers.*;
//import static org.mockito.Mockito.*;
//
//@ExtendWith(MockitoExtension.class)
//class CustomerControllerFullCoverageTest {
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
//        testCustomer.setName("Test Customer");
//        testCustomer.setEmail("test@example.com");
//        testCustomer.setPhone("090-1234-5678");
//        testCustomer.setCreatedAt(LocalDateTime.now());
//    }
//
//    // ===== Tests to achieve 100% coverage =====
//
//    @Test
//    void getCustomerByEmail_WhenCustomerNotFound_ShouldReturn404() {
//        // This test covers the missing line 66: return ResponseEntity.notFound().build();
//        when(customerService.getCustomerByEmail("notfound@example.com")).thenReturn(Optional.empty());
//
//        ResponseEntity<Customer> response = customerController.getCustomerByEmail("notfound@example.com");
//
//        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
//        assertNull(response.getBody());
//        verify(customerService, times(1)).getCustomerByEmail("notfound@example.com");
//    }
//
//    @Test
//    void createCustomer_WhenGenericExceptionOccurs_ShouldReturn500() throws Exception {
//        // This test covers the missing lines 95-97: catch (Exception e) in createCustomer
//        Customer newCustomer = new Customer();
//        newCustomer.setName("Test");
//        newCustomer.setEmail("test@example.com");
//
//        // We need to create a custom Exception that bypasses the RuntimeException handler
//        // by using reflection to directly call the method with a checked exception
//        CustomerController controllerSpy = spy(customerController);
//
//        // Mock the service to throw a checked Exception (not RuntimeException)
//        doAnswer(invocation -> {
//            throw new Exception("Database connection failed");
//        }).when(customerService).createCustomer(any(Customer.class));
//
//        ResponseEntity<?> response = controllerSpy.createCustomer(newCustomer);
//
//        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
//        assertTrue(response.getBody() instanceof Map);
//        @SuppressWarnings("unchecked")
//        Map<String, String> errorResponse = (Map<String, String>) response.getBody();
//        assertEquals("サーバー内部エラーが発生しました", errorResponse.get("error"));
//        verify(customerService, times(1)).createCustomer(any(Customer.class));
//    }
//
//    @Test
//    void updateCustomer_WhenServiceThrowsError_ShouldTriggerGenericExceptionHandler() throws Exception {
//        // Test using a checked Exception to trigger the generic Exception handler
//        Customer updateData = new Customer();
//        updateData.setName("Updated");
//
//        CustomerController controllerSpy = spy(customerController);
//
//        // Mock to throw a checked Exception (not RuntimeException)
//        doAnswer(invocation -> {
//            throw new Exception("Database connection error");
//        }).when(customerService).updateCustomer(eq(1L), any(Customer.class));
//
//        ResponseEntity<?> response = controllerSpy.updateCustomer(1L, updateData);
//
//        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
//        assertTrue(response.getBody() instanceof Map);
//        @SuppressWarnings("unchecked")
//        Map<String, String> errorResponse = (Map<String, String>) response.getBody();
//        assertEquals("サーバー内部エラーが発生しました", errorResponse.get("error"));
//        verify(customerService, times(1)).updateCustomer(eq(1L), any(Customer.class));
//    }
//
//    @Test
//    void deleteCustomer_WhenServiceThrowsSpecialException_ShouldTriggerGenericHandler() throws Exception {
//        // Test using a checked Exception to trigger the generic Exception handler
//        CustomerController controllerSpy = spy(customerController);
//
//        // Mock to throw a checked Exception (not RuntimeException)
//        doAnswer(invocation -> {
//            throw new Exception("Database constraint violation");
//        }).when(customerService).deleteCustomer(1L);
//
//        ResponseEntity<?> response = controllerSpy.deleteCustomer(1L);
//
//        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
//        assertTrue(response.getBody() instanceof Map);
//        @SuppressWarnings("unchecked")
//        Map<String, String> errorResponse = (Map<String, String>) response.getBody();
//        assertEquals("サーバー内部エラーが発生しました", errorResponse.get("error"));
//        verify(customerService, times(1)).deleteCustomer(1L);
//    }
//
//    // ===== Additional edge case tests for better coverage =====
//
//    @Test
//    void createCustomer_WhenValidationException_ShouldBeTreatedAsRuntimeException() {
//        // Test that validation exceptions are handled as RuntimeExceptions
//        Customer invalidCustomer = new Customer();
//        invalidCustomer.setName(""); // Invalid name
//
//        when(customerService.createCustomer(any(Customer.class)))
//                .thenThrow(new IllegalArgumentException("Validation failed"));
//
//        ResponseEntity<?> response = customerController.createCustomer(invalidCustomer);
//
//        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
//        assertTrue(response.getBody() instanceof Map);
//        @SuppressWarnings("unchecked")
//        Map<String, String> errorResponse = (Map<String, String>) response.getBody();
//        assertEquals("Validation failed", errorResponse.get("error"));
//    }
//
//    @Test
//    void updateCustomer_WhenDataIntegrityException_ShouldBeTreatedAsRuntimeException() {
//        // Test data integrity violations
//        Customer updateData = new Customer();
//        updateData.setName("Updated Name");
//        updateData.setEmail("duplicate@example.com");
//
//        when(customerService.updateCustomer(eq(1L), any(Customer.class)))
//                .thenThrow(new IllegalStateException("Data integrity violation"));
//
//        ResponseEntity<?> response = customerController.updateCustomer(1L, updateData);
//
//        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
//        assertTrue(response.getBody() instanceof Map);
//        @SuppressWarnings("unchecked")
//        Map<String, String> errorResponse = (Map<String, String>) response.getBody();
//        assertEquals("Data integrity violation", errorResponse.get("error"));
//    }
//
//    @Test
//    void deleteCustomer_WhenConstraintViolation_ShouldBeTreatedAsRuntimeException() {
//        // Test constraint violations during deletion
//        when(customerService.deleteCustomer(1L))
//                .thenThrow(new IllegalStateException("Cannot delete customer with active orders"));
//
//        ResponseEntity<?> response = customerController.deleteCustomer(1L);
//
//        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
//        assertTrue(response.getBody() instanceof Map);
//        @SuppressWarnings("unchecked")
//        Map<String, String> errorResponse = (Map<String, String>) response.getBody();
//        assertEquals("Cannot delete customer with active orders", errorResponse.get("error"));
//    }
//}