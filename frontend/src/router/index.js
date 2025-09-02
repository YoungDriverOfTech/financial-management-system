import { createRouter, createWebHistory } from 'vue-router'
import Dashboard from '../views/Dashboard.vue'
import CustomerList from '../views/CustomerList.vue'
import CustomerForm from '../views/CustomerForm.vue'
import CustomerDetail from '../views/CustomerDetail.vue'
import CustomerForm2 from '../views/CustomerForm2.vue'
import Account from '../views/Account.vue'
import AccountDetail from '../views/AccountDetail.vue'
import AccountList from '../views/AccountList.vue'
import AccountForm from '../views/Accountform.vue'
const router = createRouter({
  history: createWebHistory(),
  routes: [
    {
      path: '/',
      name: 'Dashboard',
      component: Dashboard
    },
    // Customer Management Routes
    {
      path: '/customers',
      name: 'CustomerList',
      component: CustomerList
    },
    {
      path: '/customers/create',
      name: 'CreateCustomer',
      component: CustomerForm
    },
    {
      path: '/customers/create2',
      name: 'CreateCustomer2',
      component: CustomerForm2
    },
    {
      path: '/account/create',
      name: 'Account',
      component: Account
    },
    {
      path: '/account/detail/:accountId',
      name: 'AccountDetail',
      component: AccountDetail
    },
    {
      path: '/account/list',
      name: 'AccountList',
      component: AccountList
    },
    {
      path: '/account/edit/:accountId',
      name: 'EditAccount',
      component: AccountForm,
      props: true
    },
    {
      path: '/customers/edit/:id/:detailId',
      name: 'EditCustomer',
      component: CustomerForm,
      props: true
    },
    {
      path: '/customers/:id',
      name: 'CustomerDetail',
      component: CustomerDetail,
      props: true
    },
  ]
})

export default router