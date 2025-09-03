<template>
  <div>
    <h1>製品一覧</h1>
    <br>
    商品種別: 
    <select v-model="searchCondition.productType" class="form-select">
        <option value="" selected>すべて</option>
        <option value="投資信託">投資信託</option>
        <option value="ローン">ローン</option>
        <option value="保険">保険</option>
    </select>
    <br>
    リスクレベル:
    <select v-model="searchCondition.riskLevel" class="form-select">
        <option value="" selected>すべて</option>
        <option value="低">低</option>
        <option value="中">中</option>
        <option value="高">高</option>
    </select>
    <br>
        <button @click="getProducts" type="button" class="btn btn-info">検索</button>
    <br>
    <table class="table">
        <thead>
            <tr>
            <th scope="col">商品名</th>
            <th scope="col">商品種別</th>
            <th scope="col">リスクレベル</th>
            <th scope="col">登録日時</th>
            <th scope="col">操作</th>
            </tr>
        </thead>
        <tbody>
            <tr v-for="(item,index) in product" :key="index">
            <td>{{item.name}}</td>
            <td>{{item.productType}}</td>
            <td>{{item.riskLevel}}</td>
            <td>{{item.createdAt}}</td>
            <td>
                <button @click="goToDetail(item.id)" type="button" class="btn btn-primary">詳細</button>
                <button @click="goToUpdate(item.id)" type="button" class="btn btn-secondary">編集</button>
                <button @click="deleteProduct(item.id)" type="button" class="btn btn-success">削除</button>
            </td>
            </tr>
        </tbody>
    </table>
  </div>
</template>

<script>
import { productService } from '../services/productService'

export default{
    data(){
        return{
            product:[],
            searchCondition:{
            productType: "",
            riskLevel: ""
        }

        }
    },
    methods: {
    async getProducts() {
       this.product = await productService.getProducts(this.searchCondition);
    },
    async deleteProduct(id) {
        await productService.deleteProduct(id);
        this.getProducts();
    },
    goToDetail(id){
        this.$router.push(`/product/detail/${id}`)
    },
    goToUpdate(id){
        this.$router.push(`/product/update/${id}`)
    },
  }
}
</script>