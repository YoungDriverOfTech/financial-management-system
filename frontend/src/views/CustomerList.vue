<template>
  <BaseTable
    title="顧客管理"
    :data="filteredCustomers"
    :columns="columns"
    :loading="loading"
    :error="error"
    :actions="actions"
    add-button-text="新規顧客登録"
    empty-message="顧客が見つかりません。"
    @add="goToCreate"
    @action="handleAction"
  />

  <!-- Delete Confirmation Modal -->
  <div class="modal fade" id="deleteModal" tabindex="-1">
    <div class="modal-dialog">
      <div class="modal-content">
        <div class="modal-header">
          <h5 class="modal-title">削除確認</h5>
          <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
        </div>
        <div class="modal-body">
          顧客「<strong>{{ customerToDelete?.name }}</strong>」を削除してもよろしいですか？
          この操作は元に戻すことができません。
        </div>
        <div class="modal-footer">
          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">キャンセル</button>
          <button type="button" class="btn btn-danger" @click="confirmDelete">削除</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import BaseTable from '../components/BaseTable.vue'
import { customerService } from '../services/customerService'
import { Modal } from 'bootstrap'

export default {
  name: 'CustomerList',
  components: {
    BaseTable
  },
  data() {
    return {
      customers: [],
      filteredCustomers: [],
      loading: true,
      error: null,
      statusFilter: '',
      customerToDelete: null,
      columns: [
        { key: 'id', label: 'ID' },
        { key: 'name', label: '氏名' },
        { key: 'email', label: 'メールアドレス' },
        { key: 'phone', label: '電話番号' },
        { key: 'createdAt', label: '登録日', type: 'date' }
      ],
      actions: [
        { key: 'view', label: '詳細', class: 'btn-outline-info', title: '詳細表示' },
        { key: 'edit', label: '編集', class: 'btn-outline-primary', title: '顧客編集' },
        { key: 'delete', label: '削除', class: 'btn-outline-danger', title: '顧客削除' }
      ]
    }
  },
  async mounted() {
    await this.loadCustomers()
  },
  methods: {
    async loadCustomers() {
      try {
        this.loading = true
        this.error = null
        this.customers = await customerService.getAllCustomers()
        this.filteredCustomers = this.customers
      } catch (error) {
        this.error = error.message
      } finally {
        this.loading = false
      }
    },
    
    handleFilterChange(filterKey, value) {
      if (filterKey === 'status') {
        this.statusFilter = value
        this.filterCustomers()
      }
    },
    
    filterCustomers() {
      if (this.statusFilter === '') {
        this.filteredCustomers = this.customers
      } else {
        this.filteredCustomers = this.customers.filter(customer => 
          customer.status === this.statusFilter
        )
      }
    },
    
    handleAction(action, customer) {
      switch (action) {
        case 'view':
          this.$router.push(`/customers/${customer.id}`)
          break
        case 'edit':
          this.$router.push(`/customers/edit/${customer.id}/${customer.detailId}`)
          break
        case 'delete':
          this.deleteCustomer(customer)
          break
      }
    },
    
    goToCreate() {
      this.$router.push('/customers/create')
    },
    
    deleteCustomer(customer) {
      this.customerToDelete = customer
      const modal = new Modal(document.getElementById('deleteModal'))
      modal.show()
    },
    
    async confirmDelete() {
      try {
        await customerService.deleteCustomer(this.customerToDelete.id)
        await this.loadCustomers()
        const modal = Modal.getInstance(document.getElementById('deleteModal'))
        modal.hide()
      } catch (error) {
        alert('顧客の削除エラー: ' + error.message)
      }
    },
    
    getStatusBadgeClass(status) {
      switch (status.toLowerCase()) {
        case 'active':
          return 'bg-success'
        case 'inactive':
          return 'bg-secondary'
        case 'suspended':
          return 'bg-warning'
        default:
          return 'bg-secondary'
      }
    }
  }
}
</script>