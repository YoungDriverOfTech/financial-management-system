import { createRouter, createWebHistory } from 'vue-router'
import Dashboard from '../views/Dashboard.vue'
import CustomerList from '../views/CustomerList.vue'
import CustomerForm from '../views/CustomerForm.vue'
import CustomerDetail from '../views/CustomerDetail.vue'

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
      path: '/customers/edit/:id',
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