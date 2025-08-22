<template>
  <div class="base-table">
    <div class="d-flex justify-content-between align-items-center mb-4">
      <h2>{{ title }}</h2>
      <button v-if="showAddButton" @click="$emit('add')" class="btn btn-primary">
        <i class="bi bi-plus-circle"></i> {{ addButtonText }}
      </button>
    </div>

    <div v-if="loading" class="text-center">
      <div class="spinner-border" role="status">
        <span class="visually-hidden">Loading...</span>
      </div>
    </div>

    <div v-else-if="error" class="alert alert-danger" role="alert">
      {{ error }}
    </div>

    <div v-else>
      <div class="row mb-3" v-if="filters && filters.length > 0">
        <div class="col-md-6" v-for="filter in filters" :key="filter.key">
          <select :value="filter.value" @change="$emit('filter-change', filter.key, $event.target.value)" class="form-select">
            <option value="">{{ filter.placeholder }}</option>
            <option v-for="option in filter.options" :key="option.value" :value="option.value">
              {{ option.label }}
            </option>
          </select>
        </div>
      </div>

      <div class="table-responsive">
        <table class="table table-striped table-hover">
          <thead class="table-dark">
            <tr>
              <th v-for="column in columns" :key="column.key">{{ column.label }}</th>
              <th v-if="actions && actions.length > 0">Actions</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="item in data" :key="item.id">
              <td v-for="column in columns" :key="column.key">
                <slot :name="'cell-' + column.key" :item="item" :value="item[column.key]">
                  {{ formatValue(item[column.key], column.type) }}
                </slot>
              </td>
              <td v-if="actions && actions.length > 0">
                <div class="btn-group btn-group-sm">
                  <button 
                    v-for="action in actions" 
                    :key="action.key"
                    @click="$emit('action', action.key, item)"
                    :class="['btn', action.class || 'btn-outline-primary']"
                    :title="action.title"
                  >
                    {{ action.label }}
                  </button>
                </div>
              </td>
            </tr>
          </tbody>
        </table>
      </div>

      <div v-if="data.length === 0" class="text-center mt-4">
        <p class="text-muted">{{ emptyMessage || 'No data found.' }}</p>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'BaseTable',
  props: {
    title: String,
    data: {
      type: Array,
      default: () => []
    },
    columns: {
      type: Array,
      required: true
    },
    loading: {
      type: Boolean,
      default: false
    },
    error: String,
    showAddButton: {
      type: Boolean,
      default: true
    },
    addButtonText: {
      type: String,
      default: 'Add New'
    },
    actions: Array,
    filters: Array,
    emptyMessage: String
  },
  emits: ['add', 'action', 'filter-change'],
  methods: {
    formatValue(value, type) {
      if (!value && value !== 0) return '-'
      
      switch (type) {
        case 'date':
          return new Date(value).toLocaleDateString()
        case 'currency':
          return new Intl.NumberFormat('en-US', {
            style: 'currency',
            currency: 'USD'
          }).format(value)
        case 'status':
          return value.toUpperCase()
        default:
          return value
      }
    }
  }
}
</script>