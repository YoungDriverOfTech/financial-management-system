//package com.example.ordermanagement.service;
//
//import com.example.ordermanagement.entity.Customer;
//import com.example.ordermanagement.mapper.CustomerMapper;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//
//import java.time.LocalDateTime;
//import java.util.Arrays;
//import java.util.List;
//import java.util.Optional;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.ArgumentMatchers.*;
//import static org.mockito.Mockito.*;
//
//@ExtendWith(MockitoExtension.class)
//class CustomerServiceCompleteTest {
//
//    @Mock
//    private CustomerMapper customerMapper;
//
//    @InjectMocks
//    private CustomerService customerService;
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
//    void updateCustomer_WhenSameEmailForSameCustomer_ShouldUpdate() {
//        Customer updateData = new Customer();
//        updateData.setName("田中次郎");
//        updateData.setEmail("tanaka@example.com"); // Same email as existing
//
//        when(customerMapper.findById(1L)).thenReturn(Optional.of(testCustomer));
//        when(customerMapper.findByEmail("tanaka@example.com")).thenReturn(Optional.of(testCustomer));
//        when(customerMapper.update(any(Customer.class))).thenReturn(1);
//
//        Customer result = customerService.updateCustomer(1L, updateData);
//
//        assertEquals(1L, result.getId());
//        assertEquals("田中次郎", result.getName());
//        assertEquals("tanaka@example.com", result.getEmail());
//        verify(customerMapper, times(1)).update(any(Customer.class));
//    }
//
//    @Test
//    void updateCustomer_WhenUpdateFails_ShouldThrowException() {
//        Customer updateData = new Customer();
//        updateData.setName("田中次郎");
//        updateData.setEmail("new@example.com");
//
//        when(customerMapper.findById(1L)).thenReturn(Optional.of(testCustomer));
//        when(customerMapper.findByEmail("new@example.com")).thenReturn(Optional.empty());
//        when(customerMapper.update(any(Customer.class))).thenReturn(0); // Update failed
//
//        RuntimeException exception = assertThrows(RuntimeException.class,
//            () -> customerService.updateCustomer(1L, updateData));
//
//        assertEquals("顧客の更新に失敗しました", exception.getMessage());
//    }
//
//    @Test
//    void deleteCustomer_WhenDeleteFails_ShouldReturnFalse() {
//        when(customerMapper.findById(1L)).thenReturn(Optional.of(testCustomer));
//        when(customerMapper.deleteById(1L)).thenReturn(0); // Delete failed
//
//        boolean result = customerService.deleteCustomer(1L);
//
//        assertFalse(result);
//        verify(customerMapper, times(1)).deleteById(1L);
//    }
//
//    @Test
//    void searchCustomersByName_WhenNameIsWhitespace_ShouldReturnAllCustomers() {
//        List<Customer> expectedCustomers = Arrays.asList(testCustomer);
//        when(customerMapper.findAll()).thenReturn(expectedCustomers);
//
//        List<Customer> result = customerService.searchCustomersByName("   ");
//
//        assertEquals(expectedCustomers, result);
//        verify(customerMapper, times(1)).findAll();
//        verify(customerMapper, never()).findByNameContaining(anyString());
//    }
//
//    @Test
//    void searchCustomersByName_WhenNameHasLeadingAndTrailingSpaces_ShouldTrimAndSearch() {
//        List<Customer> expectedCustomers = Arrays.asList(testCustomer);
//        when(customerMapper.findByNameContaining("田中")).thenReturn(expectedCustomers);
//
//        List<Customer> result = customerService.searchCustomersByName("  田中  ");
//
//        assertEquals(expectedCustomers, result);
//        verify(customerMapper, times(1)).findByNameContaining("田中");
//    }
//
//    @Test
//    void getAllCustomers_WhenMapperReturnsEmptyList_ShouldReturnEmptyList() {
//        when(customerMapper.findAll()).thenReturn(Arrays.asList());
//
//        List<Customer> result = customerService.getAllCustomers();
//
//        assertTrue(result.isEmpty());
//        verify(customerMapper, times(1)).findAll();
//    }
//
//    @Test
//    void getCustomerCount_WhenMapperReturnsZero_ShouldReturnZero() {
//        when(customerMapper.count()).thenReturn(0);
//
//        int result = customerService.getCustomerCount();
//
//        assertEquals(0, result);
//        verify(customerMapper, times(1)).count();
//    }
//
//    @Test
//    void createCustomer_ShouldSetCreatedAtBeforeInsert() {
//        Customer newCustomer = new Customer();
//        newCustomer.setName("新規顧客");
//        newCustomer.setEmail("new@example.com");
//
//        when(customerMapper.findByEmail("new@example.com")).thenReturn(Optional.empty());
//        when(customerMapper.insert(any(Customer.class))).thenReturn(1);
//
//        Customer result = customerService.createCustomer(newCustomer);
//
//        assertNotNull(result.getCreatedAt());
//        assertTrue(result.getCreatedAt().isBefore(LocalDateTime.now().plusSeconds(1)));
//        assertTrue(result.getCreatedAt().isAfter(LocalDateTime.now().minusSeconds(5)));
//        verify(customerMapper, times(1)).insert(any(Customer.class));
//    }
//}