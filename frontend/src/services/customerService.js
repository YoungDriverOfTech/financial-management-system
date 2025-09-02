import axios from 'axios'

// Backend API base URL
const API_BASE_URL = 'http://localhost:8080/api'

// Configure axios
const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json'
  }
})

// Add request interceptor for error handling
api.interceptors.response.use(
  response => response,
  error => {
    console.error('API Error:', error.response?.data || error.message)
    return Promise.reject(error)
  }
)

export const customerService = {
  // Get all customers
  async getAllCustomers() {
    try {
      const response = await api.get('/customers')
      return response.data
    } catch (error) {
      if (error.response?.status === 404 || error.code === 'ERR_NETWORK') {
        // Fallback to dummy data if backend is not available
        console.warn('Backend not available, using dummy data')
        return this.getDummyCustomers()
      }
      throw new Error(error.response?.data?.message || 'Failed to fetch customers')
    }
  },

  // Get customer by ID
  async getCustomer(id) {
    try {
      const response = await api.get(`/customers/${id}`)
      return response.data
    } catch (error) {
      if (error.response?.status === 404 || error.code === 'ERR_NETWORK') {
        console.warn('Backend not available, using dummy data')
        const customers = this.getDummyCustomers()
        const customer = customers.find(c => c.id == id)
        if (!customer) {
          throw new Error('顧客が見つかりません')
        }
        return customer
      }
      throw new Error(error.response?.data?.message || 'Failed to fetch customer')
    }
  },

  // Create new customer
  async createCustomer(customerData) {
    try {
      const response = await api.post('/customers', customerData)
      return response.data
    } catch (error) {
      if (error.code === 'ERR_NETWORK') {
        console.warn('Backend not available, simulating success')
        return {
          id: Date.now(),
          ...customerData,
          createdAt: new Date().toISOString()
        }
      }
      throw new Error(error.response?.data?.error || 'Failed to create customer')
    }
  },

  // Update customer
  async updateCustomer(id, detailId, customerData) {
    try {
      const response = await api.put(`/customers/${id}/${detailId}`, customerData)
      return response.data
    } catch (error) {
      if (error.code === 'ERR_NETWORK') {
        console.warn('Backend not available, simulating success')
        return { id, ...customerData }
      }
      throw new Error(error.response?.data?.message || 'Failed to update customer')
    }
  },

  // Delete customer
  async deleteCustomer(id) {
    try {
      await api.delete(`/customers/${id}`)
      return true
    } catch (error) {
      if (error.code === 'ERR_NETWORK') {
        console.warn('Backend not available, simulating success')
        return true
      }
      throw new Error(error.response?.data?.message || 'Failed to delete customer')
    }
  },

  // Get customer orders (dummy data for now)
  async getCustomerOrders(customerId) {
    // This would normally call the backend, but for now return dummy data
    const dummyOrders = {
      1: [
        { id: 1, customerId: 1, customerName: '山田太郎', amount: 29999, status: 'completed', createdAt: '2024-08-01T10:00:00Z' },
        { id: 4, customerId: 1, customerName: '山田太郎', amount: 19999, status: 'processing', createdAt: '2024-08-15T14:30:00Z' }
      ],
      2: [
        { id: 2, customerId: 2, customerName: '佐藤花子', amount: 19950, status: 'pending', createdAt: '2024-08-05T12:15:00Z' }
      ]
    }
    return dummyOrders[customerId] || []
  },

  // Fallback dummy data
  getDummyCustomers() {
    return [
      {
        id: 1,
        name: '山田太郎',
        email: 'taro.yamada@example.com',
        phone: '090-1111-2222',
        createdAt: '2024-01-15T08:30:00Z'
      },
      {
        id: 2,
        name: '佐藤花子',
        email: 'hanako.sato@example.com',
        phone: '080-3333-4444',
        createdAt: '2024-02-20T14:15:00Z'
      },
      {
        id: 3,
        name: '鈴木一郎',
        email: 'ichiro.suzuki@example.com',
        phone: '070-5555-6666',
        createdAt: '2024-03-10T09:45:00Z'
      }
    ]
  }
}

