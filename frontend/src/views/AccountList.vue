<template>
    <h2>アカウント一覧</h2>
    <br>
    <div class="input-group mb-3">
        <input type="text" class="form-control" placeholder="検索条件を入力してください"  aria-describedby="button-addon2">
        <button @click="getAllAccounts" class="btn btn-outline-secondary" type="button" id="button-addon2">検索</button>
    </div>

    <table class="table">
        <thead>
            <tr>
                <th scope="col">氏名</th>
                <th scope="col">メール</th>
                <th scope="col">電話番号</th>
                <th scope="col">住所</th>
                <th scope="col">マイナンバー</th>
                <th scope="col">生年月日</th>
                <th scope="col">口座番号</th>
                <th scope="col">口座タイプ</th>
                <th scope="col">開設日時</th>
            </tr>
        </thead>
        <tbody>
            <tr v-for="(item, index) in accountData" :key="index" >
                <td>{{item.name}}</td>
                <td>{{item.email}}</td>
                <td>{{item.phone}}</td>
                <td>{{item.address}}</td>
                <td>{{item.myNumber}}</td>
                <td>{{item.birthday}}</td>
                <td>{{item.accountNumber}}</td>
                <td>{{item.accountType}}</td>
                <td>{{item.createdAt}}</td>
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
        ]
    }
  },
  methods:{
    async getAllAccounts() {
        let aaa = await accountService.getAllAccounts();
        console.log(aaa);
        this.accountData = aaa;
    }  
}
}
</script>