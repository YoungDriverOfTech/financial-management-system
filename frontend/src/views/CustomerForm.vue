<template>
  <BaseForm
    :title="isEdit ? '顧客編集' : '新規顧客登録'"
    :fields="fields"
    :initial-data="customer"
    :loading="loading"
    :submit-text="isEdit ? '更新' : '登録'"
    @submit="handleSubmit"
    @cancel="goBack"
  />
</template>

<script>
import BaseForm from '../components/BaseForm.vue'
import { customerService } from '../services/customerService'

export default {
  name: 'CustomerForm',
  components: {
    BaseForm
  },
  props: {
    id: String,
    detailId: String
  },
  data() {
    return {
      customer: {},
      loading: false,
      fields: [
        {
          key: 'name',
          label: '氏名',
          type: 'text',
          placeholder: '氏名を入力してください',
          required: true,
          colClass: 'col-md-6',
          disabled: true
        },
        {
          key: 'email',
          label: 'メールアドレス',
          type: 'email',
          placeholder: 'メールアドレスを入力してください',
          required: true,
          colClass: 'col-md-6',
          disabled: true
        },
        {
          key: 'phone',
          label: '電話番号',
          type: 'text',
          placeholder: '電話番号を入力してください',
          colClass: 'col-md-6'
        },
        {
          key: 'address',
          label: '住所',
          type: 'text',
          placeholder: '住所を入力してください',
          colClass: 'col-md-6'
        },
        {
          key: 'myNumber',
          label: '個人番号',
          type: 'text',
          placeholder: '個人番号を入力してください',
          colClass: 'col-md-6',
          disabled: true
        },
        {
          key: 'birthday',
          label: '生年月日',
          type: 'date',
          placeholder: '生年月日を入力してください',
          colClass: 'col-md-6'
        }
      ]
    }
  },
  computed: {
    isEdit() {
      return !!this.id
    }
  },
  async mounted() {
    if (this.isEdit) {
      await this.loadCustomer()
    }
  },
  methods: {
    async loadCustomer() {
      try {
        this.loading = true
        this.customer = await customerService.getCustomer(this.id)
      } catch (error) {
        alert('顧客の読み込みエラー: ' + error.message)
        this.goBack()
      } finally {
        this.loading = false
      }
    },
    
    async handleSubmit(formData) {
      try {
        this.loading = true
        
        if (this.isEdit) {
          await customerService.updateCustomer(this.id, this.detailId, formData)
        } else {
          await customerService.createCustomer(formData)
        }
        
        this.$router.push('/customers')
      } catch (error) {
        alert('顧客の保存エラー: ' + error.message)
      } finally {
        this.loading = false
      }
    },
    
    goBack() {
      this.$router.push('/customers')
    }
  }
}
</script>