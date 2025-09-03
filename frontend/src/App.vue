<template>
  <div id="app">
    <!-- Top Header -->
    <nav class="navbar navbar-expand-lg navbar-dark" style="background: #343a40; border-bottom: 1px solid #dee2e6;">
      <div class="container-fluid">
        <button 
          class="btn btn-outline-light me-3" 
          @click="toggleSidebar"
          style="border: none;"
        >
          <i class="bi bi-list fs-4"></i>
        </button>
        <router-link class="navbar-brand fw-bold" to="/">
          <i class="bi bi-building me-2"></i>
          経営管理システム
        </router-link>
      </div>
    </nav>

    <div class="app-container">
      <!-- Left Sidebar -->
      <nav 
        class="sidebar shadow-lg" 
        :class="{ 'sidebar-collapsed': !sidebarVisible }"
      >
        <div class="sidebar-header p-4">
          <h6 class="text-muted mb-0" v-show="sidebarVisible">メニュー</h6>
        </div>
        
        <ul class="sidebar-nav">
          <li class="nav-item">
            <router-link 
              to="/" 
              class="nav-link"
              :class="{ 'text-center': !sidebarVisible }"
            >
              <i class="bi bi-house-door me-2"></i>
              <span v-show="sidebarVisible">ダッシュボード</span>
            </router-link>
          </li>
          
          <li class="nav-item">
            <div 
              class="nav-link nav-section"
              :class="{ 'text-center': !sidebarVisible }"
              @click="toggleCustomerSection"
              style="cursor: pointer;"
            >
              <i class="bi bi-people me-2"></i>
              <span v-show="sidebarVisible">
                顧客管理
                <i class="bi bi-chevron-down ms-auto transition-transform" :class="{ 'rotate-180': customerSectionOpen }"></i>
              </span>
            </div>
            
            <ul class="submenu" v-show="customerSectionOpen && sidebarVisible">
              <li>
                <router-link to="/customers" class="nav-link submenu-link">
                  <i class="bi bi-list-ul me-2"></i>
                  顧客一覧
                </router-link>
              </li>
              <li>
                <router-link to="/customers/create" class="nav-link submenu-link">
                  <i class="bi bi-plus-circle me-2"></i>
                  新規顧客
                </router-link>
              </li>
            </ul>
          </li>

          <li class="nav-item">
            <div 
              class="nav-link nav-section"
              :class="{ 'text-center': !sidebarVisible }"
              @click="toggleCustomerSection"
              style="cursor: pointer;"
            >
              <i class="bi bi-people me-2"></i>
              <span v-show="sidebarVisible">
                アカウント管理
                <i class="bi bi-chevron-down ms-auto transition-transform" :class="{ 'rotate-180': customerSectionOpen }"></i>
              </span>
            </div>
            
            <ul class="submenu" v-show="customerSectionOpen && sidebarVisible">
              <li>
                <router-link to="/account/list" class="nav-link submenu-link">
                  <i class="bi bi-plus-circle me-2"></i>
                  アカウント一覧
                </router-link>
              </li>
            </ul>
          </li>

          <li class="nav-item">
            <div 
              class="nav-link nav-section"
              :class="{ 'text-center': !sidebarVisible }"
              @click="toggleCustomerSection"
              style="cursor: pointer;"
            >
              <i class="bi bi-people me-2"></i>
              <span v-show="sidebarVisible">
                製品管理
                <i class="bi bi-chevron-down ms-auto transition-transform" :class="{ 'rotate-180': customerSectionOpen }"></i>
              </span>
            </div>
            
            <ul class="submenu" v-show="customerSectionOpen && sidebarVisible">
              <li>
                <router-link to="/product/create" class="nav-link submenu-link">
                  <i class="bi bi-plus-circle me-2"></i>
                  製品登録
                </router-link>
              </li>
            </ul>

            <ul class="submenu" v-show="customerSectionOpen && sidebarVisible">
              <li>
                <router-link to="/product/list" class="nav-link submenu-link">
                  <i class="bi bi-plus-circle me-2"></i>
                  製品一覧
                </router-link>
              </li>
            </ul>
          </li>
        </ul>
      </nav>

      <!-- Main Content -->
      <main class="main-content" :class="{ 'main-content-expanded': !sidebarVisible }">
        <div class="content-wrapper p-4">
          <router-view />
        </div>
      </main>
    </div>
  </div>
</template>

<script>
export default {
  name: 'App',
  data() {
    return {
      sidebarVisible: true,
      customerSectionOpen: true
    }
  },
  methods: {
    toggleSidebar() {
      this.sidebarVisible = !this.sidebarVisible
    },
    toggleCustomerSection() {
      if (this.sidebarVisible) {
        this.customerSectionOpen = !this.customerSectionOpen
      }
    }
  }
}
</script>

<style>
#app {
  min-height: 100vh;
  background-color: #f8f9fa;
}

.app-container {
  display: flex;
  min-height: calc(100vh - 56px);
}

/* Sidebar Styles */
.sidebar {
  width: 280px;
  background: linear-gradient(180deg, #ffffff 0%, #f8f9fa 100%);
  border-right: 1px solid #e9ecef;
  transition: all 0.3s ease;
  position: relative;
}

.sidebar-collapsed {
  width: 70px;
}

.sidebar-header {
  border-bottom: 1px solid #e9ecef;
}

.sidebar-nav {
  list-style: none;
  padding: 0;
  margin: 0;
}

.sidebar-nav .nav-item {
  margin-bottom: 4px;
}

.sidebar-nav .nav-link {
  display: flex;
  align-items: center;
  padding: 12px 20px;
  color: #495057;
  text-decoration: none;
  transition: all 0.2s ease;
  border-radius: 0;
  position: relative;
}

.sidebar-nav .nav-link:hover {
  background-color: #e9ecef;
  color: #667eea;
  transform: translateX(4px);
}

.sidebar-nav .nav-link.router-link-active {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
}

.sidebar-nav .nav-link.router-link-active::before {
  content: '';
  position: absolute;
  left: 0;
  top: 0;
  bottom: 0;
  width: 4px;
  background: #667eea;
}

.nav-section {
  font-weight: 600;
  background-color: #f8f9fa !important;
}

.nav-section:hover {
  background-color: #e9ecef !important;
}

.submenu {
  list-style: none;
  padding: 0;
  margin: 0;
  background-color: #f8f9fa;
}

.submenu-link {
  padding: 10px 20px 10px 50px !important;
  font-size: 0.9rem;
  color: #6c757d;
}

.submenu-link:hover {
  background-color: #e9ecef;
  color: #667eea;
}

.submenu-link.router-link-active {
  background: linear-gradient(135deg, rgba(102, 126, 234, 0.1) 0%, rgba(118, 75, 162, 0.1) 100%);
  color: #667eea;
  border-left: 3px solid #667eea;
}

/* Main Content */
.main-content {
  flex: 1;
  transition: all 0.3s ease;
  background-color: #f8f9fa;
}

.main-content-expanded {
  margin-left: 0;
}

.content-wrapper {
  background-color: white;
  border-radius: 12px;
  box-shadow: 0 2px 4px rgba(0,0,0,0.1);
  margin: 20px;
  min-height: calc(100vh - 120px);
}

/* Animations */
.transition-transform {
  transition: transform 0.2s ease;
}

.rotate-180 {
  transform: rotate(180deg);
}

/* Bootstrap Icons Enhancement */
.bi {
  font-size: 1.1em;
}

/* Responsive */
@media (max-width: 768px) {
  .sidebar {
    position: fixed;
    z-index: 1050;
    height: 100vh;
    transform: translateX(-100%);
  }
  
  .sidebar:not(.sidebar-collapsed) {
    transform: translateX(0);
  }
  
  .sidebar-collapsed {
    transform: translateX(-100%);
  }
  
  .main-content {
    margin-left: 0;
    width: 100%;
  }
}

/* Custom scrollbar for sidebar */
.sidebar {
  overflow-y: auto;
}

.sidebar::-webkit-scrollbar {
  width: 6px;
}

.sidebar::-webkit-scrollbar-track {
  background: #f1f1f1;
}

.sidebar::-webkit-scrollbar-thumb {
  background: #c1c1c1;
  border-radius: 3px;
}

.sidebar::-webkit-scrollbar-thumb:hover {
  background: #a8a8a8;
}
</style>