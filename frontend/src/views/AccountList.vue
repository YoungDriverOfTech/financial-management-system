<template>
    <h2>アカウント一覧</h2>
    <div class="container text-center">
        <div class="row">
            <div class="col">
                氏名:<input v-model="searchCondition.name" type="text"/>
                <br>
                メール:<input v-model="searchCondition.email" type="text"/>
                <br>
                電話番号:<input v-model="searchCondition.phone" type="text"/>
                <br>
                顧客ID:<input v-model="searchCondition.customerId" type="text"/>
            </div>
            <div class="col">
                住所:<input v-model="searchCondition.address" type="text"/>
                <br>
                マイナンバー:<input v-model="searchCondition.myNumber" type="text"/>
                <br>
                生年月日:<input v-model="searchCondition.birthday" type="text"/>
                <br>
                口座番号:<input v-model="searchCondition.accountNumber" type="text"/>
            </div>
        </div>
    </div>

    <div>
        <button @click="search" class="btn btn-outline-secondary" type="button" id="button-addon2">検索</button>
        <button @click="reset" class="btn btn-outline-secondary" type="button" id="button-addon2">リセット</button>
    </div>

    <table class="table">
        <thead>
            <tr>
                <th scope="col">顧客ID</th>
                <th scope="col">氏名</th>
                <th scope="col">メール</th>
                <th scope="col">電話番号</th>
                <th scope="col">住所</th>
                <th scope="col">マイナンバー</th>
                <th scope="col">生年月日</th>
                <th scope="col">口座番号</th>
                <th scope="col">口座タイプ</th>
                <th scope="col">開設日時</th>
                <th scope="col">操作</th>

            </tr>
        </thead>
        <tbody>
            <tr v-for="(item, index) in accountData" :key="index" >
                <td>{{item.customerId}}</td>
                <td>{{item.name}}</td>
                <td>{{item.email}}</td>
                <td>{{item.phone}}</td>
                <td>{{item.address}}</td>
                <td>{{item.myNumber}}</td>
                <td>{{item.birthday}}</td>
                <td>{{item.accountNumber}}</td>
                <td>{{item.accountType}}</td>
                <td>{{item.createdAt}}</td>
                <td>
                    <button @click="goToDetails(item.accountId)" class="btn btn-outline-secondary" type="button">詳細</button>
                    <button @click="goToUpdate(item.accountId)" class="btn btn-outline-secondary" type="button">編集</button>
                    <button @click="deleteAccount(item.accountId,item)" class="btn btn-outline-secondary" type="button">削除</button>
                </td>
            </tr>
        </tbody>
</table>

</template>

<script>
import { accountService } from '../services/accountService'
export default{
  data(){
    return{
        accountData:[
        ],
        searchCondition:{
            name: "",
            email: "",
            phone: "",
            address: "",
            myNumber: "",
            birthday: "",
            accountNumber: "",
            customerId: ""
        }
    }
  },
  mounted() {
        let id = this.$route.query.customerId
        if(id){
            this.searchCondition.customerId = id
            this.search()
        }
  },
  methods:{
    async search() {
        this.accountData = await accountService.search(this.searchCondition);
    },
    reset(){
        this.searchCondition = {
            name: "",
            email: "",
            phone: "",
            address: "",
            myNumber: "",
            birthday: "",
            accountNumber: "",
            customerId: ""
        }
    },
    async deleteAccount(accountId,item) {
        console.log(item);
        await accountService.deleteAccount(accountId);
        this.search();
    },
    goToDetails(accountId){
        this.$router.push(`/account/detail/${accountId}`)
    },
    goToUpdate(accountId){
        this.$router.push(`/account/edit/${accountId}`)
    },
}
}
</script>