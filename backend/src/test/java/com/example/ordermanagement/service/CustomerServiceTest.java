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
//class CustomerServiceTest {
//
//    @Mock
//    private CustomerMapper customerMapper;
//
//    @InjectMocks
//    private CustomerService customerService;
//
//    private Customer testCustomer;
//    private Customer testCustomer2;
//
//    @BeforeEach
//    void setUp() {
//        testCustomer = new Customer();
//        testCustomer.setId(1L);
//        testCustomer.setName("田中太郎");
//        testCustomer.setEmail("tanaka@example.com");
//        testCustomer.setPhone("090-1234-5678");
//        testCustomer.setCreatedAt(LocalDateTime.now());
//
//        testCustomer2 = new Customer();
//        testCustomer2.setId(2L);
//        testCustomer2.setName("佐藤花子");
//        testCustomer2.setEmail("sato@example.com");
//        testCustomer2.setPhone("080-9876-5432");
//        testCustomer2.setCreatedAt(LocalDateTime.now());
//    }
//
//    @Test
//    void getAllCustomers_ShouldReturnAllCustomers() {
//        List<Customer> expectedCustomers = Arrays.asList(testCustomer, testCustomer2);
//        when(customerMapper.findAll()).thenReturn(expectedCustomers);
//
//        List<Customer> result = customerService.getAllCustomers();
//
//        assertEquals(2, result.size());
//        assertEquals(expectedCustomers, result);
//        verify(customerMapper, times(1)).findAll();
//    }
//
//    @Test
//    void getCustomerById_WhenCustomerExists_ShouldReturnCustomer() {
//        when(customerMapper.findById(1L)).thenReturn(Optional.of(testCustomer));
//
//        Optional<Customer> result = customerService.getCustomerById(1L);
//
//        assertTrue(result.isPresent());
//        assertEquals(testCustomer, result.get());
//        verify(customerMapper, times(1)).findById(1L);
//    }
//
//    @Test
//    void getCustomerById_WhenCustomerDoesNotExist_ShouldReturnEmpty() {
//        when(customerMapper.findById(999L)).thenReturn(Optional.empty());
//
//        Optional<Customer> result = customerService.getCustomerById(999L);
//
//        assertTrue(result.isEmpty());
//        verify(customerMapper, times(1)).findById(999L);
//    }
//
//    @Test
//    void getCustomerByEmail_WhenCustomerExists_ShouldReturnCustomer() {
//        when(customerMapper.findByEmail("tanaka@example.com")).thenReturn(Optional.of(testCustomer));
//
//        Optional<Customer> result = customerService.getCustomerByEmail("tanaka@example.com");
//
//        assertTrue(result.isPresent());
//        assertEquals(testCustomer, result.get());
//        verify(customerMapper, times(1)).findByEmail("tanaka@example.com");
//    }
//
//    @Test
//    void createCustomer_WhenEmailIsUnique_ShouldCreateCustomer() {
//        Customer newCustomer = new Customer();
//        newCustomer.setName("新規顧客");
//        newCustomer.setEmail("new@example.com");
//        newCustomer.setPhone("070-1111-2222");
//
//        when(customerMapper.findByEmail("new@example.com")).thenReturn(Optional.empty());
//        when(customerMapper.insert(any(Customer.class))).thenReturn(1);
//
//        Customer result = customerService.createCustomer(newCustomer);
//
//        assertNotNull(result.getCreatedAt());
//        assertEquals("新規顧客", result.getName());
//        verify(customerMapper, times(1)).findByEmail("new@example.com");
//        verify(customerMapper, times(1)).insert(any(Customer.class));
//    }
//
//    @Test
//    void createCustomer_WhenEmailAlreadyExists_ShouldThrowException() {
//        Customer newCustomer = new Customer();
//        newCustomer.setEmail("tanaka@example.com");
//
//        when(customerMapper.findByEmail("tanaka@example.com")).thenReturn(Optional.of(testCustomer));
//
//        RuntimeException exception = assertThrows(RuntimeException.class,
//            () -> customerService.createCustomer(newCustomer));
//
//        assertEquals("このメールアドレスは既に登録されています", exception.getMessage());
//        verify(customerMapper, times(1)).findByEmail("tanaka@example.com");
//        verify(customerMapper, never()).insert(any(Customer.class));
//    }
//
//    @Test
//    void createCustomer_WhenInsertFails_ShouldThrowException() {
//        Customer newCustomer = new Customer();
//        newCustomer.setEmail("new@example.com");
//
//        when(customerMapper.findByEmail("new@example.com")).thenReturn(Optional.empty());
//        when(customerMapper.insert(any(Customer.class))).thenReturn(0);
//
//        RuntimeException exception = assertThrows(RuntimeException.class,
//            () -> customerService.createCustomer(newCustomer));
//
//        assertEquals("顧客の登録に失敗しました", exception.getMessage());
//    }
//
//    @Test
//    void updateCustomer_WhenCustomerExists_ShouldUpdateCustomer() {
//        Customer updateData = new Customer();
//        updateData.setName("田中次郎");
//        updateData.setEmail("tanaka.jiro@example.com");
//        updateData.setPhone("090-9999-8888");
//
//        when(customerMapper.findById(1L)).thenReturn(Optional.of(testCustomer));
//        when(customerMapper.findByEmail("tanaka.jiro@example.com")).thenReturn(Optional.empty());
//        when(customerMapper.update(any(Customer.class))).thenReturn(1);
//
//        Customer result = customerService.updateCustomer(1L, updateData);
//
//        assertEquals(1L, result.getId());
//        assertEquals("田中次郎", result.getName());
//        assertEquals("tanaka.jiro@example.com", result.getEmail());
//        verify(customerMapper, times(1)).update(any(Customer.class));
//    }
//
//    @Test
//    void updateCustomer_WhenCustomerDoesNotExist_ShouldThrowException() {
//        Customer updateData = new Customer();
//        when(customerMapper.findById(999L)).thenReturn(Optional.empty());
//
//        RuntimeException exception = assertThrows(RuntimeException.class,
//            () -> customerService.updateCustomer(999L, updateData));
//
//        assertEquals("顧客が見つかりません", exception.getMessage());
//        verify(customerMapper, never()).update(any(Customer.class));
//    }
//
//    @Test
//    void updateCustomer_WhenEmailAlreadyExistsForOtherCustomer_ShouldThrowException() {
//        Customer updateData = new Customer();
//        updateData.setEmail("sato@example.com");
//
//        when(customerMapper.findById(1L)).thenReturn(Optional.of(testCustomer));
//        when(customerMapper.findByEmail("sato@example.com")).thenReturn(Optional.of(testCustomer2));
//
//        RuntimeException exception = assertThrows(RuntimeException.class,
//            () -> customerService.updateCustomer(1L, updateData));
//
//        assertEquals("このメールアドレスは既に他の顧客で使用されています", exception.getMessage());
//        verify(customerMapper, never()).update(any(Customer.class));
//    }
//
//    @Test
//    void deleteCustomer_WhenCustomerExists_ShouldReturnTrue() {
//        when(customerMapper.findById(1L)).thenReturn(Optional.of(testCustomer));
//        when(customerMapper.deleteById(1L)).thenReturn(1);
//
//        boolean result = customerService.deleteCustomer(1L);
//
//        assertTrue(result);
//        verify(customerMapper, times(1)).deleteById(1L);
//    }
//
//    @Test
//    void deleteCustomer_WhenCustomerDoesNotExist_ShouldThrowException() {
//        when(customerMapper.findById(999L)).thenReturn(Optional.empty());
//
//        RuntimeException exception = assertThrows(RuntimeException.class,
//            () -> customerService.deleteCustomer(999L));
//
//        assertEquals("顧客が見つかりません", exception.getMessage());
//        verify(customerMapper, never()).deleteById(anyLong());
//    }
//
//    @Test
//    void getCustomerCount_ShouldReturnCount() {
//        when(customerMapper.count()).thenReturn(5);
//
//        int result = customerService.getCustomerCount();
//
//        assertEquals(5, result);
//        verify(customerMapper, times(1)).count();
//    }
//
//    @Test
//    void searchCustomersByName_WhenNameProvided_ShouldReturnMatchingCustomers() {
//        List<Customer> expectedCustomers = Arrays.asList(testCustomer);
//        when(customerMapper.findByNameContaining("田中")).thenReturn(expectedCustomers);
//
//        List<Customer> result = customerService.searchCustomersByName("田中");
//
//        assertEquals(expectedCustomers, result);
//        verify(customerMapper, times(1)).findByNameContaining("田中");
//    }
//
//    @Test
//    void searchCustomersByName_WhenNameIsEmpty_ShouldReturnAllCustomers() {
//        List<Customer> expectedCustomers = Arrays.asList(testCustomer, testCustomer2);
//        when(customerMapper.findAll()).thenReturn(expectedCustomers);
//
//        List<Customer> result = customerService.searchCustomersByName("");
//
//        assertEquals(expectedCustomers, result);
//        verify(customerMapper, times(1)).findAll();
//        verify(customerMapper, never()).findByNameContaining(anyString());
//    }
//
//    @Test
//    void searchCustomersByName_WhenNameIsNull_ShouldReturnAllCustomers() {
//        List<Customer> expectedCustomers = Arrays.asList(testCustomer, testCustomer2);
//        when(customerMapper.findAll()).thenReturn(expectedCustomers);
//
//        List<Customer> result = customerService.searchCustomersByName(null);
//
//        assertEquals(expectedCustomers, result);
//        verify(customerMapper, times(1)).findAll();
//        verify(customerMapper, never()).findByNameContaining(anyString());
//    }
//}