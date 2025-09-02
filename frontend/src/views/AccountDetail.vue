<template>
<div>
    <h1>アカウント詳細</h1>
    <br>
    <div class="container px-4 text-center">
      <div class="row gx-5">
        <div class="col">
          <div class="p-3">
            <div class="input-group mb-3">
              <span class="input-group-text">氏名</span>
              <input disabled v-model="account.name"  type="text" class="form-control">
            </div>
          </div>
          <div class="p-3">
            <div class="input-group mb-3">
              <span class="input-group-text">メール</span>
              <input disabled v-model="account.email" type="text" class="form-control">
            </div>
          </div>
          <div class="p-3">
            <div class="input-group mb-3">
              <span class="input-group-text">電話番号</span>
              <input disabled v-model="account.phone" type="text" class="form-control">
            </div>
          </div>
          <div class="p-3">
            <div class="input-group mb-3">
              <span class="input-group-text">住所</span>
              <input disabled v-model="account.address" type="text" class="form-control">
            </div>
          </div>
        </div>
        <div class="col">
          <div class="p-3">
            <div class="input-group mb-3">
              <span class="input-group-text">マイナンバー</span>
              <input disabled v-model="account.myNumber" type="text" class="form-control">
            </div>
          </div>
          <div class="p-3">
            <div class="input-group mb-3">
              <span class="input-group-text">生年月日</span>
              <input disabled v-model="account.birthday" type="text" class="form-control">
            </div>
          </div>
          <div class="p-3">
            <div class="input-group mb-3">
              <span class="input-group-text">口座番号</span>
              <input disabled v-model="account.accountNumber" type="text" class="form-control">
            </div>
          </div>
          <div class="p-3">
            <div class="input-group mb-3">
              <span class="input-group-text">開設日時</span>
              <input disabled v-model="account.createdAt" type="text" class="form-control">
            </div>
          </div>
        </div>
      </div>
    </div>
</div>
</template>

<script>
import { accountService } from '../services/accountService'
export default{
  data(){
    return{
      account:{
        name: '',
        email: '',
        phone: '',
        address: '',
        myNumber: '',
        birthday: '',
        accountNumber: '',
        createdAt: ''
      }
    }
  },
  async mounted() {
    const accountId = this.$route.params.accountId;
    await this.loadAccountDetails(accountId)
  },
  methods: {
    async loadAccountDetails(accountId) {
      try {
        const account = await accountService.getAccount(accountId)
        this.account = account
      } catch (error) {
       
      } finally {
        
      }
    },
  }
}
</script>

