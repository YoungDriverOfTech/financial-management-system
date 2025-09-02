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
        <button @click="goToAccountList" class="btn btn-secondary">
          アカウント一覧
        </button>
        <button @click="addAccount" class="btn btn-secondary">
          アカウント追加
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
        
        const customer = await customerService.getCustomer(this.id)
        
        this.customer = customer
      } catch (error) {
        this.error = error.message
      } finally {
        this.loading = false
      }
    },
    
    formatDate(dateString) {
      if (!dateString) return '-'
      return new Date(dateString).toLocaleDateString()
    },
    
    goBack() {
      this.$router.push('/customers')
    },
    goToAccountList(){
      this.$router.push(`/account/list?customerId=${this.customer.id}`)
    },
    addAccount(){
      this.$router.push(`/account/create?customerId=${this.customer.id}`)
    }
  }
}
</script>