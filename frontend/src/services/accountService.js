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

export const accountService = {
  // Create new account
  async createAccount(account) {
    try {
      const response = await api.post('/accounts', account)
      return response.data
    } catch (error) {
      throw new Error(error.response?.data || 'Failed to create account')
    }
  },  

  // Get all account
  async getAllAccounts() {
    try {
      const response = await api.get('/accounts')
      return response.data
    } catch (error) {
     throw new Error(error.response?.data || 'Failed to get accounts')
      }
  }
}

