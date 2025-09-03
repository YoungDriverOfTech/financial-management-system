<template>
    <div>
        <h1>製品詳細</h1>
        <br>
        <div class="container text-center">
            <div class="row">
                <div class="col">
                    <div class="input-group mb-3">
                        <span class="input-group-text">商品名</span>
                        <input v-model="productDetial.name" type="text" class="form-control">
                    </div>
                    <div class="input-group mb-3">
                        <span class="input-group-text">商品種別</span>
                        <input v-model="productDetial.productType" type="text" class="form-control">
                    </div>
                </div>
                <div class="col">
                    <div class="input-group mb-3">
                        <span class="input-group-text">リスクレベル</span>
                        <input v-model="productDetial.riskLevel" type="text" class="form-control">
                    </div>
                    <div class="input-group mb-3">
                        <span class="input-group-text">登録日時</span>
                        <input v-model="productDetial.createdAt" type="text" class="form-control">
                    </div>
                </div>
            </div>
        </div>
    </div>
</template>
<script>
import { productService } from '../services/productService'
export default{
    data(){
        return{
            productDetial:{
                name: "",
                productType: "",
                riskLevel: "",
                createdAt: ""
            }
        }
    },
    async mounted() {
    const id = this.$route.params.id;
    await this.loadProductDetails(id)
  },
    methods: {
    async loadProductDetails(id) {
      try {
        const product = await productService.getproduct(id)
        this.productDetial = product
      } catch (error) {
       
      } finally {
        
      }
    },
  }
}
</script>
