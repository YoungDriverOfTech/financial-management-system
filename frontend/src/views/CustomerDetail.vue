<template>
  <div class="customer-detail">
    <div class="d-flex justify-content-between align-items-center mb-4">
      <h2>顧客詳細</h2>
      <div>
        <router-link :to="`/customers/edit/${customer.id}`" class="btn btn-primary me-2">
          顧客編集
        </router-link>
        <button @click="goBack" class="btn btn-secondary">
          一覧に戻る
        </button>
      </div>
    </div>

    <div v-if="loading" class="text-center">
      <div class="spinner-border" role="status">
        <span class="visually-hidden">Loading...</span>
      </div>
    </div>

    <div v-else-if="error" class="alert alert-danger" role="alert">
      {{ error }}
    </div>

    <div v-else class="row">
      <div class="col-md-8">
        <div class="card">
          <div class="card-header">
            <h5 class="mb-0">顧客情報</h5>
          </div>
          <div class="card-body">
            <div class="row">

              <div class="col-md-6">
                <p><strong>氏名:</strong> {{ customer.name }}</p>
                <p><strong>メールアドレス:</strong> {{ customer.email }}</p>
                <p><strong>電話番号:</strong> {{ customer.phone || '-' }}</p>
                <p><strong>登録日:</strong> {{ formatDate(customer.createdAt) }}</p>
              </div>

              <div class="col-md-6">
                <p><strong>個人番号:</strong> {{ customer.myNumber }}</p>
                <p><strong>生年月日:</strong> {{ customer.birthday }}</p>
                <p><strong>住所:</strong> {{ customer.address }}</p>
              </div>
            </div>
          </div>
        </div>

        <div class="card mt-4">
          <div class="card-header">
            <h5 class="mb-0">注文履歴</h5>
          </div>
          <div class="card-body">
            <div v-if="orders.length === 0" class="text-muted text-center">
              この顧客の注文履歴はありません。
            </div>
            <div v-else class="table-responsive">
              <table class="table table-sm">
                <thead>
                  <tr>
                    <th>注文ID</th>
                    <th>注文日</th>
                    <th>金額</th>
                    <th>状態</th>
                    <th>操作</th>
                  </tr>
                </thead>
                <tbody>
                  <tr v-for="order in orders" :key="order.id">
                    <td>#{{ order.id }}</td>
                    <td>{{ formatDate(order.createdAt) }}</td>
                    <td>{{ formatCurrency(order.amount) }}</td>
                    <td>
                      <span :class="getOrderStatusBadgeClass(order.status)" class="badge">
                        {{ getStatusLabel(order.status) }}
                      </span>
                    </td>
                    <td>
                      <router-link :to="`/orders/${order.id}`" class="btn btn-sm btn-outline-primary">
                        詳細
                      </router-link>
                    </td>
                  </tr>
                </tbody>
              </table>
            </div>
          </div>
        </div>
      </div>

      <div class="col-md-4">
        <div class="card">
          <div class="card-header">
            <h5 class="mb-0">統計情報</h5>
          </div>
          <div class="card-body">
            <div class="d-flex justify-content-between mb-3">
              <span>注文総数:</span>
              <strong>{{ stats.totalOrders }}</strong>
            </div>
            <div class="d-flex justify-content-between mb-3">
              <span>総購入金額:</span>
              <strong>{{ formatCurrency(stats.totalSpent) }}</strong>
            </div>
            <div class="d-flex justify-content-between mb-3">
              <span>平均注文額:</span>
              <strong>{{ formatCurrency(stats.averageOrder) }}</strong>
            </div>
            <div class="d-flex justify-content-between">
              <span>顧客登録日:</span>
              <strong>{{ formatDate(customer.createdAt) }}</strong>
            </div>
          </div>
        </div>

        <div class="card mt-3">
          <div class="card-header">
            <h5 class="mb-0">クイック操作</h5>
          </div>
          <div class="card-body">
            <div class="d-grid gap-2">
              <router-link to="/orders/create" class="btn btn-outline-primary">
                新規注文作成
              </router-link>
              <router-link :to="`/customers/edit/${customer.id}`" class="btn btn-outline-secondary">
                顧客情報編集
              </router-link>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { customerService } from '../services/customerService'

export default {
  name: 'CustomerDetail',
  props: {
    id: {
      type: String,
      required: true
    }
  },
  data() {
    return {
      customer: {},
      orders: [],
      stats: {
        totalOrders: 0,
        totalSpent: 0,
        averageOrder: 0
      },
      loading: true,
      error: null
    }
  },
  async mounted() {
    await this.loadCustomerDetails()
  },
  methods: {
    async loadCustomerDetails() {
      try {
        this.loading = true
        this.error = null
        
        const [customer, orders] = await Promise.all([
          customerService.getCustomer(this.id),
          customerService.getCustomerOrders(this.id)
        ])
        
        this.customer = customer
        this.orders = orders
        this.calculateStats()
      } catch (error) {
        this.error = error.message
      } finally {
        this.loading = false
      }
    },
    
    calculateStats() {
      this.stats.totalOrders = this.orders.length
      this.stats.totalSpent = this.orders.reduce((sum, order) => sum + order.amount, 0)
      this.stats.averageOrder = this.stats.totalOrders > 0 
        ? this.stats.totalSpent / this.stats.totalOrders 
        : 0
    },
    
    getStatusBadgeClass(status) {
      switch (status?.toLowerCase()) {
        case 'active':
          return 'bg-success'
        case 'inactive':
          return 'bg-secondary'
        case 'suspended':
          return 'bg-warning'
        default:
          return 'bg-secondary'
      }
    },
    
    getOrderStatusBadgeClass(status) {
      switch (status?.toLowerCase()) {
        case 'completed':
          return 'bg-success'
        case 'pending':
          return 'bg-warning'
        case 'processing':
          return 'bg-info'
        case 'cancelled':
          return 'bg-danger'
        default:
          return 'bg-secondary'
      }
    },
    
    formatCurrency(amount) {
      if (!amount && amount !== 0) return '-'
      return new Intl.NumberFormat('en-US', {
        style: 'currency',
        currency: 'USD'
      }).format(amount)
    },
    
    formatDate(dateString) {
      if (!dateString) return '-'
      return new Date(dateString).toLocaleDateString()
    },
    
    getStatusLabel(status) {
      switch (status?.toLowerCase()) {
        case 'completed':
          return '完了'
        case 'pending':
          return '保留中'
        case 'processing':
          return '処理中'
        case 'cancelled':
          return 'キャンセル'
        default:
          return status
      }
    },
    
    goBack() {
      this.$router.push('/customers')
    }
  }
}
</script>