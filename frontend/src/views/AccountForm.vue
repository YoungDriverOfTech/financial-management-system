<template>
<div>
    <h1>アカウント更新</h1>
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
          <div class="p-3">
            <div class="input-group mb-3">
              <span class="input-group-text">口座ID</span>
              <input disabled v-model="account.accountId" type="text" class="form-control">
            </div>
          </div>
          <div class="p-3">
            <div class="input-group mb-3">
              <span class="input-group-text">顧客ID</span>
              <input disabled v-model="account.customerId" type="text" class="form-control">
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
          <div class="p-3">
            <div class="input-group mb-3">
              <span class="input-group-text">残高</span>
              <input  v-model="account.balance" type="text" class="form-control">
            </div>
          </div>
          <div class="input-group mb-3">
                <label class="input-group-text" for="inputGroupSelect01">口座種別</label>
                    <select class="form-select" id="inputGroupSelect01" v-model="account.accountType">
                        <option selected>口座種別を選択してください</option>
                        <option v-for="(option,index) in accountTypeOptions" :key="index" >
                            {{option}}
                        </option>
                    </select>
          </div>
          <div>
              <button @click="accountUpdate">更新</button>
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
        createdAt: '',
        accountId: '',
        customerId: '',
        balance: '',
        accountType: ''
      },
      accountTypeOptions: ["普通預金", "当座預金", "定期預金"],
    }
  },
  async mounted() {
    const accountId = this.$route.params.accountId;
    await this.getAccount(accountId)
  },
  methods: {
    async getAccount(accountId) {
      try {
        const account = await accountService.getAccount(accountId)
        this.account = account
      } catch (error) {
       
      } finally {
        
      }
    },
    async accountUpdate() {
      try {
        await accountService.accountUpdate(this.account)
        this.$router.push(`/account/list`)
      } catch (error) {
       
      } finally {
        
      }
    }
  }
}
</script>

