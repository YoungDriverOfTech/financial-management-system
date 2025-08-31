//package com.example.ordermanagement.integration;
//
//import com.example.ordermanagement.controller.CustomerController;
//import com.example.ordermanagement.entity.Customer;
//import com.example.ordermanagement.mapper.CustomerMapper;
//import com.example.ordermanagement.service.CustomerService;
//import com.fasterxml.jackson.core.type.TypeReference;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.context.annotation.Import;
//import org.springframework.http.MediaType;
//import org.springframework.test.context.ActiveProfiles;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.web.servlet.MvcResult;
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
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//@WebMvcTest(CustomerController.class)
//@Import(CustomerService.class)
//@ActiveProfiles("test")
//class CustomerApiIntegrationTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @MockBean
//    private CustomerMapper customerMapper;
//
//    @Autowired
//    private ObjectMapper objectMapper;
//
//    private Customer customer1;
//    private Customer customer2;
//
//    @BeforeEach
//    void setUp() {
//        customer1 = new Customer();
//        customer1.setId(1L);
//        customer1.setName("John Doe");
//        customer1.setEmail("john@example.com");
//        customer1.setPhone("090-1234-5678");
//        customer1.setCreatedAt(LocalDateTime.of(2023, 1, 1, 12, 0));
//
//        customer2 = new Customer();
//        customer2.setId(2L);
//        customer2.setName("Jane Smith");
//        customer2.setEmail("jane@example.com");
//        customer2.setPhone("080-9876-5432");
//        customer2.setCreatedAt(LocalDateTime.of(2023, 2, 1, 12, 0));
//    }
//
//    @Test
//    void demonstrateSeparatedApiCallsAndVerification() throws Exception {
//        // ===== STEP 1: API CALLS (No verification here) =====
//
//        // Mock data for the calls
//        when(customerMapper.findAll()).thenReturn(Arrays.asList(customer1, customer2));
//        when(customerMapper.findById(1L)).thenReturn(Optional.of(customer1));
//        when(customerMapper.count()).thenReturn(5);
//
//        // Make API calls and capture results
//        MvcResult getAllResult = callGetAllCustomersApi();
//        MvcResult getByIdResult = callGetCustomerByIdApi(1L);
//        MvcResult getCountResult = callGetCustomerCountApi();
//
//        // ===== STEP 2: RESULT VERIFICATION (Separated from API calls) =====
//
//        // Parse and verify responses separately
//        List<Customer> customers = parseCustomerListResponse(getAllResult);
//        Customer retrievedCustomer = parseCustomerResponse(getByIdResult);
//        Map<String, Object> countResponse = parseMapResponse(getCountResult);
//
//        // Verify business logic
//        assertEquals(2, customers.size(), "Should return 2 customers");
//        assertEquals("John Doe", customers.get(0).getName(), "First customer should be John Doe");
//        assertEquals("Jane Smith", customers.get(1).getName(), "Second customer should be Jane Smith");
//
//        assertEquals(1L, retrievedCustomer.getId(), "Retrieved customer ID should match");
//        assertEquals("John Doe", retrievedCustomer.getName(), "Retrieved customer name should match");
//
//        assertEquals(5, countResponse.get("count"), "Customer count should be 5");
//
//        // ===== STEP 3: MOCK VERIFICATION =====
//        verify(customerMapper, times(1)).findAll();
//        verify(customerMapper, times(1)).findById(1L);
//        verify(customerMapper, times(1)).count();
//    }
//
//    @Test
//    void demonstrateCreateCustomerWorkflow() throws Exception {
//        // ===== STEP 1: API CALLS =====
//
//        Customer newCustomer = new Customer("New Customer", "new@example.com", "070-1111-2222");
//
//        // Mock successful creation
//        when(customerMapper.findByEmail("new@example.com")).thenReturn(Optional.empty());
//        when(customerMapper.insert(any(Customer.class))).thenReturn(1);
//
//        MvcResult createResult = callCreateCustomerApi(newCustomer);
//
//        // ===== STEP 2: RESULT VERIFICATION =====
//
//        Customer createdCustomer = parseCustomerResponse(createResult);
//
//        // Verify the created customer data
//        assertNotNull(createdCustomer, "Created customer should not be null");
//        assertEquals("New Customer", createdCustomer.getName(), "Created customer name should match");
//        assertEquals("new@example.com", createdCustomer.getEmail(), "Created customer email should match");
//        assertEquals("070-1111-2222", createdCustomer.getPhone(), "Created customer phone should match");
//        assertNotNull(createdCustomer.getCreatedAt(), "Created customer should have timestamp");
//
//        // ===== STEP 3: MOCK VERIFICATION =====
//        verify(customerMapper, times(1)).findByEmail("new@example.com");
//        verify(customerMapper, times(1)).insert(any(Customer.class));
//    }
//
//    @Test
//    void demonstrateErrorHandlingWorkflow() throws Exception {
//        // ===== STEP 1: API CALLS =====
//
//        // Test creating customer with duplicate email
//        Customer duplicateCustomer = new Customer("Duplicate", "john@example.com", "000-0000-0000");
//        when(customerMapper.findByEmail("john@example.com")).thenReturn(Optional.of(customer1));
//
//        MvcResult errorResult = callCreateCustomerApiExpectingError(duplicateCustomer);
//
//        // ===== STEP 2: RESULT VERIFICATION =====
//
//        Map<String, Object> errorResponse = parseMapResponse(errorResult);
//
//        // Verify error handling
//        assertNotNull(errorResponse, "Error response should not be null");
//        assertTrue(errorResponse.containsKey("error"), "Response should contain error field");
//        assertNotNull(errorResponse.get("error"), "Error message should not be null");
//
//        // ===== STEP 3: MOCK VERIFICATION =====
//        verify(customerMapper, times(1)).findByEmail("john@example.com");
//        verify(customerMapper, never()).insert(any(Customer.class));
//    }
//
//    // ===== API CALL METHODS (Separated from verification) =====
//
//    private MvcResult callGetAllCustomersApi() throws Exception {
//        return mockMvc.perform(get("/api/customers"))
//                .andExpect(status().isOk())
//                .andReturn();
//    }
//
//    private MvcResult callGetCustomerByIdApi(Long id) throws Exception {
//        return mockMvc.perform(get("/api/customers/" + id))
//                .andExpect(status().isOk())
//                .andReturn();
//    }
//
//    private MvcResult callGetCustomerCountApi() throws Exception {
//        return mockMvc.perform(get("/api/customers/count"))
//                .andExpect(status().isOk())
//                .andReturn();
//    }
//
//    private MvcResult callCreateCustomerApi(Customer customer) throws Exception {
//        return mockMvc.perform(post("/api/customers")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(customer)))
//                .andExpect(status().isCreated())
//                .andReturn();
//    }
//
//    private MvcResult callCreateCustomerApiExpectingError(Customer customer) throws Exception {
//        return mockMvc.perform(post("/api/customers")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(customer)))
//                .andExpect(status().isBadRequest())
//                .andReturn();
//    }
//
//    // ===== RESPONSE PARSING METHODS (Separated from API calls) =====
//
//    private List<Customer> parseCustomerListResponse(MvcResult result) throws Exception {
//        return objectMapper.readValue(
//                result.getResponse().getContentAsString(),
//                new TypeReference<List<Customer>>() {}
//        );
//    }
//
//    private Customer parseCustomerResponse(MvcResult result) throws Exception {
//        return objectMapper.readValue(
//                result.getResponse().getContentAsString(),
//                Customer.class
//        );
//    }
//
//    private Map<String, Object> parseMapResponse(MvcResult result) throws Exception {
//        return objectMapper.readValue(
//                result.getResponse().getContentAsString(),
//                new TypeReference<Map<String, Object>>() {}
//        );
//    }
//}