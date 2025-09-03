<template>
    <div>
      <h1>製品登録</h1>
      <br>
      <div class="input-group mb-3">
        <span class="input-group-text">商品名</span>
        <input v-model="product.name" type="text" class="form-control">
      </div>
      商品種別:
      <select v-model="product.productType" class="form-select">
        <option value="投資信託">投資信託</option>
        <option value="ローン">ローン</option>
        <option value="保険">保険</option>
      </select>
      <br>
      リスクレベル:
      <select selected v-model="product.riskLevel" class="form-select">
        <option value="低">低</option>
        <option value="中">中</option>
        <option value="高">高</option>
      </select>
      <br>
      <button @click="add" type="button" class="btn btn-success">登録</button>
    </div>
</template>

<script>
import { productService } from '../services/productService'
export default{
    data(){
        return{
            product:{
                name: '',
                productType: '投資信託',
                riskLevel: '低'
            }
        }
    },
    methods: {
    async add() {
      try {
        await productService.input(this.product)
      } catch (error) {
       
      } finally {
        
      }
    }
  }

}


</script>