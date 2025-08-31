<template>
  <div class="base-form">
    <div class="d-flex justify-content-between align-items-center mb-4">
      <h2>{{ title }}</h2>
      <button @click="$emit('cancel')" class="btn btn-secondary">
        Back
      </button>
    </div>

    <form @submit.prevent="$emit('submit', formData)">
      <div class="row">
        <div 
          v-for="field in fields" 
          :key="field.key"
          :class="field.colClass || 'col-md-6'"
        >
          <div class="mb-3">
            <label :for="field.key" class="form-label">
              {{ field.label }}
              <span v-if="field.required" class="text-danger">*</span>
            </label>
            
            <input
              v-if="field.type === 'text' || field.type === 'email' || field.type === 'number'"
              :id="field.key"
              :type="field.type"
              :placeholder="field.placeholder"
              :required="field.required"
              v-model="formData[field.key]"
              class="form-control"
              :disabled="field.disabled"
            />
            
            <select
              v-else-if="field.type === 'select'"
              :id="field.key"
              :required="field.required"
              v-model="formData[field.key]"
              class="form-select"
              :disabled="field.disabled"
            >
              <option value="">{{ field.placeholder || 'Select...' }}</option>
              <option v-for="option in field.options" :key="option.value" :value="option.value">
                {{ option.label }}
              </option>
            </select>
            
            <textarea
              v-else-if="field.type === 'textarea'"
              :id="field.key"
              :placeholder="field.placeholder"
              :required="field.required"
              :rows="field.rows || 3"
              v-model="formData[field.key]"
              class="form-control"
              :disabled="field.disabled"
            ></textarea>
            
            <input
              v-else-if="field.type === 'date'"
              :id="field.key"
              type="date"
              :required="field.required"
              v-model="formData[field.key]"
              class="form-control"
              :disabled="field.disabled"
            />
            
            <small v-if="field.hint" class="form-text text-muted">{{ field.hint }}</small>
          </div>
        </div>
      </div>
      
      <div class="d-flex gap-2">
        <button type="submit" class="btn btn-primary" :disabled="loading">
          <span v-if="loading" class="spinner-border spinner-border-sm me-2"></span>
          {{ submitText }}
        </button>
        <button type="button" @click="$emit('cancel')" class="btn btn-secondary">
          キャンセル
        </button>
      </div>
    </form>
  </div>
</template>

<script>
export default {
  name: 'BaseForm',
  props: {
    title: String,
    fields: {
      type: Array,
      required: true
    },
    initialData: {
      type: Object,
      default: () => ({})
    },
    loading: {
      type: Boolean,
      default: false
    },
    submitText: {
      type: String,
      default: 'Save'
    }
  },
  emits: ['submit', 'cancel'],
  data() {
    return {
      formData: {}
    }
  },
  watch: {
    initialData: {
      handler(newData) {
        this.formData = { ...newData }
      },
      immediate: true,
      deep: true
    }
  },
  mounted() {
    this.initializeFormData()
  },
  methods: {
    initializeFormData() {
      const data = { ...this.initialData }
      this.fields.forEach(field => {
        if (!(field.key in data)) {
          data[field.key] = field.default || ''
        }
      })
      this.formData = data
    }
  }
}
</script>