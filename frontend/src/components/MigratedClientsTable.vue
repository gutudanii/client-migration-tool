<template>
  <div>
    <!-- Stats Bar -->
    <v-card-text class="pa-3 bg-green-lighten-4">
      <v-row dense align="center">
        <v-col cols="12" md="8">
          <div class="d-flex align-center">
            <v-icon color="success" class="mr-2">mdi-check-circle</v-icon>
            <span class="text-subtitle-1 font-weight-medium">{{ clients.length }} Clients Migrated</span>
            <v-divider vertical class="mx-4" />
            <span class="text-caption text-grey-darken-1">Updated: {{ lastUpdated }}</span>
          </div>
        </v-col>
        <v-col cols="12" md="4" class="text-right">
          <v-btn
            size="small"
            variant="outlined"
            @click="refresh"
            :loading="loading"
            class="mr-2"
          >
            <v-icon start>mdi-refresh</v-icon>
            Refresh
          </v-btn>
          <v-btn
            size="small"
            color="success"
            @click="exportData"
            :disabled="clients.length === 0"
          >
            <v-icon start>mdi-download</v-icon>
            Export
          </v-btn>
        </v-col>
      </v-row>
    </v-card-text>

    <!-- Data Table -->
    <v-data-table
      :headers="headers"
      :items="clients"
      :loading="loading"
      :items-per-page="10"
      class="elevation-1"
      mobile-breakpoint="600"
    >
      <!-- ID Column -->
      <template #[`item.id`]="{ item }">
        <span class="font-weight-medium text-grey-darken-2">#{{ item.id }}</span>
      </template>

      <!-- Name Column -->
      <template #[`item.name`]="{ item }">
        <div class="d-flex align-center">
          <v-avatar size="32" color="green-lighten-5" class="mr-3">
            <v-icon size="small" color="success">mdi-account</v-icon>
          </v-avatar>
          <div>
            <div class="font-weight-medium">{{ item.name }}</div>
            <div class="text-caption text-grey">ID: {{ item.id }}</div>
          </div>
        </div>
      </template>

      <!-- Status Column -->
      <template #[`item.migrated`]="{ item }">
        <v-chip color="success" size="small">
          <v-icon start size="small">mdi-check</v-icon>
          Migrated
        </v-chip>
      </template>

      <!-- Empty State -->
      <template #no-data>
        <div class="text-center py-8">
          <v-icon size="48" color="grey-lighten-1" class="mb-2">mdi-database-export</v-icon>
          <div class="text-subtitle-1 text-grey mb-2">No migrated clients yet</div>
          <div class="text-caption text-grey-darken-1">Migrate clients from the legacy list to see them here</div>
        </div>
      </template>
    </v-data-table>
  </div>
</template>

<script>
import api from '../services/api'
import { format } from 'date-fns'

export default {
  name: 'MigratedClientsTable',
  props: {
    refreshTrigger: Boolean
  },

  data() {
    return {
      clients: [],
      loading: false,
      lastUpdated: null,
      headers: [
        { title: 'ID', key: 'id', sortable: true, width: '100px' },
        { title: 'Client', key: 'name', sortable: true },
        { title: 'Status', key: 'migrated', sortable: true, width: '120px' }
      ]
    }
  },

  watch: {
    refreshTrigger() {
      this.refresh()
    }
  },

  methods: {
    async refresh() {
      try {
        this.loading = true
        const { data } = await api.get('/new/clients')
        this.clients = data
        this.$emit('countUpdate', data.length)
        this.lastUpdated = format(new Date(), 'HH:mm:ss')
      } catch (error) {
        console.error('Failed to load migrated clients:', error)
        this.$emit('error', 'Failed to load migrated clients')
      } finally {
        this.loading = false
      }
    },

    exportData() {
      const csvContent = [
        ['ID', 'Name', 'Status'],
        ...this.clients.map(c => [c.id, c.name, 'Migrated'])
      ].map(row => row.join(',')).join('\n')

      const blob = new Blob([csvContent], { type: 'text/csv' })
      const url = URL.createObjectURL(blob)
      const link = document.createElement('a')
      link.href = url
      link.download = `migrated-clients-${format(new Date(), 'yyyy-MM-dd')}.csv`
      document.body.appendChild(link)
      link.click()
      document.body.removeChild(link)
      URL.revokeObjectURL(url)

      this.$emit('success', `Exported ${this.clients.length} clients`)
    }
  },

  mounted() {
    this.refresh()
  }
}
</script>

<style scoped>
.v-data-table {
  min-height: 400px;
}
</style>