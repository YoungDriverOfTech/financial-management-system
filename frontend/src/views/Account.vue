<template>
    <h1>アカウント登録</h1>
    <br>

    <div v-if="errorFlag" class="alert alert-danger" role="alert">
        {{errorMessage}}
    </div>

    <div class="input-group mb-3">
        <span class="input-group-text" id="basic-addon1">顧客ID&nbsp;&nbsp;&nbsp;&nbsp;</span>
        <input disabled v-model="account.customerId" type="text" class="form-control" aria-label="customer_id" aria-describedby="basic-addon1">
    </div>

    <div class="input-group mb-3">
        <span class="input-group-text" id="basic-addon1">口座番号</span>
        <input v-model="account.accountNumber" type="text" class="form-control" aria-label="account_number" aria-describedby="basic-addon1">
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

    <div class="input-group mb-3">
        <span class="input-group-text" id="basic-addon1">開設日時</span>
        <input v-model="account.createdAt" type="text" class="form-control" aria-label="created_at" aria-describedby="basic-addon1">
    </div>

    <div class="input-group mb-3">
        <span class="input-group-text" id="basic-addon1">残高&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</span>
        <input v-model="account.balance" type="text" class="form-control" aria-label="balance" aria-describedby="basic-addon1">
    </div>

    <button @click="registerAccount" type="button" class="btn btn-warning">登録</button>
    <button @click="check" type="button" class="btn btn-warning">check</button>
</template>

<script>
import { accountService } from '../services/accountService'
export default {
  name: 'Account',
  data() {
    return {
      account: {
        customerId: "",                 
        accountNumber: "",            
        accountType: "普通預金", 
        createdAt: "", 
        balance: 0
      },
      accountTypeOptions: ["普通預金", "当座預金", "定期預金"],
      errorFlag: false,
      errorMessage: ''
    }
  },
  mounted() {
        let id = this.$route.query.customerId
        this.account.customerId = id
  },
  methods: {
    check() {
      console.log(this.account);
    },
    async registerAccount() {
      this.errorFlag = false;
      this.errorMessage = '';
      try {
        await accountService.createAccount(this.account);
        this.$router.push('/account/list')   

      } catch (error) {
        this.errorFlag = true;
        this.errorMessage = error.message;
      } finally {
        
      }
    }
  }
}
</script>