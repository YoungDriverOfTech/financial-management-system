
<template>
    <div>
        <h1>製品更新</h1>
        <br>
        <div class="container text-center">
            <div class="row">
                <div class="col">
                    <div class="input-group mb-3">
                        <span class="input-group-text">商品名</span>
                        <input v-model="productDetial.name" type="text" class="form-control">
                    </div>
                </div>
                
                <div class="col">
                    <div class="input-group mb-3">
                        <span class="input-group-text">登録日時</span>
                        <input disabled v-model="productDetial.createdAt" type="text" class="form-control">
                    </div>
                </div>
            </div>
            <div class="row">
                <div class="col">
                    商品種別
                    <select v-model="productDetial.productType" class="form-select">
                        <option value="投資信託">投資信託</option>
                        <option value="ローン">ローン</option>
                        <option value="保険">保険</option>
                    </select>
                </div>
                <div class="col">
                    リスクレベル
                    <select v-model="productDetial.riskLevel" class="form-select">
                        <option value="低">低</option>
                        <option value="中">中</option>
                        <option value="高">高</option>
                    </select>
                </div>
            </div>
        </div>
        <br>
        <div>
            <button @click="update" type="button" class="btn btn-primary">更新</button>
        </div>

    </div>
</template>
<script>
import { productService } from '../services/productService'
export default{
    data(){
        return{
            productDetial:{
                id:1,
                name: "1",
                productType: "1",
                riskLevel: "1",
                createdAt: "1"
            },
        }
    },
    async mounted() {
    const id = this.$route.params.id;
    await this.loadProductUpdate(id)
  },
    methods: {
    async loadProductUpdate(id) {
      try {
        const product = await productService.getproduct(id)
        console.log(product)
        this.productDetial = product
      } catch (error) {
       
      } finally {
        
      }
    },
    async update() {
      try {
        await productService.update(this.productDetial)
        this.$router.push(`/product/list`)
      } catch (error) {
       
      } finally {
        
      }
    }
  }
}
</script>
