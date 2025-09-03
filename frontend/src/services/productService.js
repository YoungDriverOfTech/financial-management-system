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

export const productService = {
  // Create new product
  async input(product) {
    try {
      const response = await api.post('/products', product)
      return response.data
    } catch (error) {
      throw new Error(error.response?.data || 'Failed to create product')
    }
  },
    // Get all product
  async getProducts(searchCondition) {
    try {
      // パラメーターを作成
      let queryParam = "?productType=" + searchCondition.productType + "&riskLevel=" + searchCondition.riskLevel;

      // api callしてデータを取得する
      const response = await api.get('/products' + queryParam)
      return response.data
    } catch (error) {
     throw new Error(error.response?.data || 'Failed to get accounts')
      }
  },
      // Delete product
  async deleteProduct(id) {
    try {
      await api.delete(`/products/${id}`)
    } catch (error) {
      throw new Error(error.response?.data?.message || 'Failed to delete product')
    }
  },
     // Get product by ID
  async getproduct(id) {
    try {
      const response = await api.get(`/products/${id}`)
      return response.data
    } catch (error) {
      throw new Error(error.response?.data?.message || 'Failed to fetch product')
    }
  },
      // Update product
  async update(productDetial) {
    try {
      const response = await api.put(`/products`, productDetial)
      return response.data
    } catch (error) {
      if (error.code === 'ERR_NETWORK') {
        console.warn('Backend not available, simulating success')
        return { id, ...customerData }
      }
      throw new Error(error.response?.data?.message || 'Failed to update product')
    }
  }
}

