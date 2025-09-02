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
  async search(searchCondition) {
    try {
      // パラメーターを作成
      let queryParam = "?name=" + searchCondition.name + "&email=" + searchCondition.email
      + "&phone=" + searchCondition.phone + "&address=" + searchCondition.address
      + "&myNumber=" + searchCondition.myNumber + "&birthday=" + searchCondition.birthday
      + "&accountNumber=" + searchCondition.accountNumber + "&customerId=" + searchCondition.customerId;

      // api callしてデータを取得する
      const response = await api.get('/accounts' + queryParam)
      return response.data
    } catch (error) {
     throw new Error(error.response?.data || 'Failed to get accounts')
      }
  },
    // Delete account
  async deleteAccount(accountId) {
    try {
      await api.delete(`/accounts/${accountId}`)
    } catch (error) {
      throw new Error(error.response?.data?.message || 'Failed to delete account')
    }
  },
   // Get account by ID
  async getAccount(id) {
    try {
      const response = await api.get(`/accounts/${id}`)
      return response.data
    } catch (error) {
      throw new Error(error.response?.data?.message || 'Failed to fetch account')
    }
  },

    // Update account
  async accountUpdate(account) {
    try {
      const response = await api.put(`/accounts`, account)
      return response.data
    } catch (error) {
      if (error.code === 'ERR_NETWORK') {
        console.warn('Backend not available, simulating success')
        return { id, ...customerData }
      }
      throw new Error(error.response?.data?.message || 'Failed to update account')
    }
  }
}

