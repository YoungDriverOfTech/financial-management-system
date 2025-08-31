<template>
  <DisplayForm
    :fields="fields"
    :customerDTO="customerDTO"
    @checkData="checkData"
    @registerCustomer="registerCustomer"
  />
</template>

<script>
import { customerService } from '../services/customerService'
import DisplayForm from '../components/DisplayForm.vue'

export default {
  name: 'CreateCustomer2',
  
  components: {
    DisplayForm
  },

  data() {
    return {
      fields: [
        {
            label: "氏名",
            key: "name"
        },
        {
            label: "メールアドレス",
            key: "email"
        },
        {
            label: "電話番号",
            key: "phone"
        },
        {
            label: "住所",
            key: "address"
        },
        {
            label: "個人番号",
            key: "myNumber"
        },
        {
            label: "生年月日",
            key: "birthday"
        },
      ],
      customerDTO: {
        name: "222",
        email: "aaa@ra.com",
        phone: "222",
        address: "222",
        myNumber: "222",
        birthday: "2025-08-30"
      }
    }
  },

  async mounted() {
    
  },

  methods: {
    checkData() {
      console.log(this.customerDTO);
    },

    registerCustomer() {
        customerService.createCustomer(this.customerDTO);
    }
  }
}

</script>