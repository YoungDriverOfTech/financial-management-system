<template>
    <div v-for="field in fields" :key="field.key" class="input-group">
        <span class="input-group-text">{{ field.label }}</span>
        <input type="text" class="form-control" v-model="customerDTO[field.key]">
    </div>

    <button @click="registerCustomer" type="button" class="btn btn-primary">登録</button>
    <button type="button" class="btn btn-secondary">キャンセル</button>

    <button @click="checkData" type="button" class="btn btn-secondary">check</button>
</template>

<script>

export default {
  name: 'DisplayForm',

  props: {
    fields: Array,
    customerDTO: Object
  },

  emits: ['registerCustomer', 'checkData'],
}
</script>