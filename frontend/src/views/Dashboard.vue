<template>
  <div class="dashboard">
    <div class="welcome-section">
      <div class="text-center">
        <h1 class="display-4 fw-bold text-primary">
          <i class="bi bi-building me-3"></i>
          経営管理システム
        </h1>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Dashboard'
}
</script>

<style scoped>
.dashboard {
  display: flex;
  align-items: center;
  justify-content: center;
  min-height: 400px;
  padding: 2rem;
}

.welcome-section {
  max-width: 600px;
}

.text-primary {
  color: #0d6efd !important;
}

.bi-building {
  color: #0d6efd;
}
</style>