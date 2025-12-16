<template>
  <div>
    <!-- Toolbar -->
    <v-card-text class="pa-3 bg-grey-lighten-4">
      <v-row dense align="center">
        <v-col cols="12" md="6">
          <v-text-field
            v-model="search"
            placeholder="Search by name or ID..."
            prepend-inner-icon="mdi-magnify"
            density="compact"
            variant="outlined"
            clearable
            hide-details
            @input="debouncedSearch"
          />
        </v-col>
        <v-col cols="12" md="6" class="text-right">
          <v-btn
            size="small"
            variant="outlined"
            @click="loadClients"
            :loading="loading"
            prepend-icon="mdi-refresh"
            class="mr-2"
          >
            Refresh
          </v-btn>
          <v-btn
            v-if="selectedCount > 0"
            size="small"
            color="primary"
            @click="migrateSelected"
            :loading="migrating"
            prepend-icon="mdi-transfer"
          >
            Migrate Selected ({{ selectedCount }})
          </v-btn>
        </v-col>
      </v-row>
    </v-card-text>

    <!-- Data Table -->
    <v-data-table
      v-model:items-per-page="itemsPerPage"
      :headers="headers"
      :items="filteredClients"
      :loading="loading"
      show-select
      v-model="selectedClients"
      :items-per-page-options="[5, 10, 25]"
      class="elevation-1"
      mobile-breakpoint="600"
    >
      <!-- ID Column -->
      <template #[`item.id`]="{ item }">
        <span class="font-weight-medium text-grey-darken-2">#{{ item.id }}</span>
      </template>

      <!-- Status Column -->
      <template #[`item.migrated`]="{ item }">
        <v-chip :color="item.migrated ? 'success' : 'warning'" size="small">
          <v-icon start size="small">{{ item.migrated ? 'mdi-check' : 'mdi-clock' }}</v-icon>
          {{ item.migrated ? 'Migrated' : 'Pending' }}
        </v-chip>
      </template>

      <!-- Actions Column -->
      <template #[`item.actions`]="{ item }">
        <v-btn
          size="small"
          :color="item.migrated ? 'grey' : 'primary'"
          :disabled="item.migrated"
          @click="migrateSingle(item.id)"
          :loading="migratingId === item.id"
          class="text-none"
        >
          <v-icon start size="small">{{ item.migrated ? 'mdi-check' : 'mdi-transfer' }}</v-icon>
          {{ item.migrated ? 'Done' : 'Migrate' }}
        </v-btn>
      </template>

      <!-- Empty State -->
      <template #no-data>
        <div class="text-center py-8">
          <v-icon size="48" color="grey-lighten-1" class="mb-2">mdi-account-off</v-icon>
          <div class="text-subtitle-1 text-grey">No clients found</div>
        </div>
      </template>
    </v-data-table>

    <!-- Progress Dialog -->
    <v-dialog v-model="showProgress" max-width="400">
      <v-card>
        <v-card-title class="text-h6">Migrating Clients</v-card-title>
        <v-card-text>
          <v-progress-linear
            :value="progress"
            height="20"
            color="primary"
            class="mb-2"
          />
          <div class="text-center text-caption">{{ progressStatus }}</div>
        </v-card-text>
      </v-card>
    </v-dialog>
  </div>
</template>

<script>
import api from '../services/api'
import { debounce } from 'lodash-es'

export default {
  name: 'LegacyClientsTable',
  emits: ['migrated', 'countUpdate', 'clientsUpdate'],
  
  data() {
    return {
      clients: [],
      filteredClients: [],
      search: '',
      loading: false,
      migrating: false,
      migratingId: null,
      selectedClients: [],
      itemsPerPage: 10,
      showProgress: false,
      progress: 0,
      progressStatus: '',
      headers: [
        { title: 'ID', key: 'id', sortable: true, width: '100px' },
        { title: 'Client Name', key: 'name', sortable: true },
        { title: 'Status', key: 'migrated', sortable: true, width: '120px' },
        { title: 'Action', key: 'actions', sortable: false, align: 'center', width: '120px' }
      ]
    }
  },

  computed: {
    selectedCount() {
      return this.selectedClients.length
    }
  },

  methods: {
    async loadClients() {
      try {
        this.loading = true
        const { data } = await api.get('/legacy/clients')
        this.clients = data
        this.filteredClients = data
        this.$emit('clientsUpdate', data)
      } catch (error) {
        console.error('Failed to load clients:', error)
        this.$emit('error', 'Failed to load clients')
      } finally {
        this.loading = false
      }
    },

    debouncedSearch: debounce(function() {
      this.filterClients()
    }, 300),

    filterClients() {
      if (!this.search.trim()) {
        this.filteredClients = this.clients
        return
      }

      const term = this.search.toLowerCase()
      this.filteredClients = this.clients.filter(client =>
        client.name.toLowerCase().includes(term) ||
        client.id.toString().includes(term)
      )
    },

    async migrateSingle(id) {
      this.migratingId = id
      try {
        await api.post(`/migrate/${id}`)
        await this.loadClients()
        this.$emit('migrated')
        this.$emit('success', `Client #${id} migrated successfully`)
      } catch (error) {
        const message = error.response?.data?.message || 'Migration failed'
        this.$emit('error', message)
      } finally {
        this.migratingId = null
      }
    },

    async migrateSelected() {
      if (this.selectedCount === 0) return

      this.migrating = true
      this.showProgress = true
      this.progress = 0
      
      const total = this.selectedCount
      let completed = 0

      for (const client of this.selectedClients) {
        this.progressStatus = `Migrating ${client.name}...`
        
        try {
          await api.post(`/migrate/${client.id}`)
          completed++
        } catch (error) {
          console.error(`Failed to migrate client ${client.id}:`, error)
        }
        
        this.progress = (completed / total) * 100
      }

      this.progressStatus = 'Updating list...'
      await this.loadClients()
      this.$emit('migrated')

      this.showProgress = false
      this.migrating = false
      this.selectedClients = []
      
      const message = completed === total 
        ? `All ${completed} clients migrated successfully`
        : `${completed} of ${total} clients migrated successfully`
      
      this.$emit(completed === total ? 'success' : 'warning', message)
    }
  },

  mounted() {
    this.loadClients()
  }
}
</script>

<style scoped>
.v-data-table {
  min-height: 400px;
}
</style>