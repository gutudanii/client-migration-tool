<template>
  <v-app>
    <!-- App Bar -->
    <v-app-bar color="primary" dark elevation="1">
      <v-app-bar-title class="d-flex align-center">
        <v-icon icon="mdi-transfer" class="mr-2" />
        <span class="font-weight-medium">Client Migration</span>
      </v-app-bar-title>
      <v-spacer />
      <v-chip color="white" text-color="primary" class="mr-2">
        <v-icon start size="small">mdi-account-group</v-icon>
        {{ totalClients }} Total
      </v-chip>
    </v-app-bar>

    <!-- Main Content -->
    <v-main>
      <v-container fluid class="pa-4">
        <!-- Dashboard Header -->
        <div class="mb-6">
          <h1 class="text-h4 font-weight-medium mb-1">Migration Dashboard</h1>
          <p class="text-subtitle-1 text-grey-darken-1">
            Transfer clients from legacy system to new platform
          </p>
        </div>

        <!-- Stats Cards -->
        <v-row class="mb-6">
          <v-col cols="12" sm="6" md="3">
            <v-card color="blue-lighten-5" variant="flat" class="pa-4">
              <div class="d-flex align-center">
                <v-avatar color="blue" size="48" class="mr-4">
                  <v-icon icon="mdi-account-multiple" color="white" />
                </v-avatar>
                <div>
                  <div class="text-h4 font-weight-bold">{{ totalClients }}</div>
                  <div class="text-caption text-grey-darken-1">Total Clients</div>
                </div>
              </div>
            </v-card>
          </v-col>

          <v-col cols="12" sm="6" md="3">
            <v-card color="orange-lighten-5" variant="flat" class="pa-4">
              <div class="d-flex align-center">
                <v-avatar color="orange" size="48" class="mr-4">
                  <v-icon icon="mdi-clock" color="white" />
                </v-avatar>
                <div>
                  <div class="text-h4 font-weight-bold">{{ legacyCount }}</div>
                  <div class="text-caption text-grey-darken-1">Pending</div>
                </div>
              </div>
            </v-card>
          </v-col>

          <v-col cols="12" sm="6" md="3">
            <v-card color="green-lighten-5" variant="flat" class="pa-4">
              <div class="d-flex align-center">
                <v-avatar color="green" size="48" class="mr-4">
                  <v-icon icon="mdi-check-circle" color="white" />
                </v-avatar>
                <div>
                  <div class="text-h4 font-weight-bold">{{ migratedCount }}</div>
                  <div class="text-caption text-grey-darken-1">Migrated</div>
                </div>
              </div>
            </v-card>
          </v-col>

          <v-col cols="12" sm="6" md="3">
            <v-card variant="flat" class="pa-4" :color="migrationRate >= 80 ? 'green-lighten-5' : 'blue-lighten-5'">
              <div class="d-flex align-center">
                <v-avatar :color="migrationRate >= 80 ? 'green' : 'blue'" size="48" class="mr-4">
                  <v-icon icon="mdi-chart-line" color="white" />
                </v-avatar>
                <div>
                  <div class="text-h4 font-weight-bold">{{ migrationRate }}%</div>
                  <div class="text-caption text-grey-darken-1">Completion</div>
                </div>
              </div>
            </v-card>
          </v-col>
        </v-row>

        <!-- Client Tables -->
        <v-row>
          <v-col cols="12" lg="6">
            <v-card elevation="2" class="h-100">
              <v-card-title class="bg-blue-lighten-5">
                <v-icon icon="mdi-account-clock" color="primary" class="mr-2" />
                Legacy Clients
              </v-card-title>
              <v-card-text class="pa-0">
                <legacy-clients-table
                  @migrated="handleMigration"
                  @clientsUpdate="updateLegacyClients"
                  @success="showSnackbar"
                  @error="showSnackbar"
                  @warning="showSnackbar"
                />
              </v-card-text>
            </v-card>
          </v-col>

          <v-col cols="12" lg="6">
            <v-card elevation="2" class="h-100">
              <v-card-title class="bg-green-lighten-5">
                <v-icon icon="mdi-account-check" color="success" class="mr-2" />
                Migrated Clients
              </v-card-title>
              <v-card-text class="pa-0">
                <migrated-clients-table
                  :refresh-trigger="refreshMigrated"
                  @success="showSnackbar"
                  @error="showSnackbar"
                />
              </v-card-text>
            </v-card>
          </v-col>
        </v-row>
      </v-container>
    </v-main>

    <!-- Snackbar -->
    <v-snackbar
      v-model="snackbar.show"
      :color="snackbar.color"
      :timeout="3000"
      location="bottom right"
    >
      <div class="d-flex align-center">
        <v-icon class="mr-2">{{ snackbar.icon }}</v-icon>
        {{ snackbar.message }}
      </div>
    </v-snackbar>
  </v-app>
</template>

<script>
import { ref, computed } from 'vue'
import LegacyClientsTable from './components/LegacyClientsTable.vue'
import MigratedClientsTable from './components/MigratedClientsTable.vue'

export default {
  name: 'App',
  components: {
    LegacyClientsTable,
    MigratedClientsTable
  },

  setup() {
    // Store all legacy clients as the source of truth
    const legacyClients = ref([])
    const refreshMigrated = ref(false)
    const snackbar = ref({
      show: false,
      message: '',
      color: 'success',
      icon: 'mdi-check-circle'
    })

    // Update legacyClients when LegacyClientsTable emits
    function updateLegacyClients(clients) {
      legacyClients.value = clients
    }

    // Derived stats
    const totalClients = computed(() => legacyClients.value.length)
    const legacyCount = computed(() => legacyClients.value.filter(c => !c.migrated).length)
    const migratedCount = computed(() => legacyClients.value.filter(c => c.migrated).length)
    const migrationRate = computed(() => {
      if (totalClients.value === 0) return 0
      return Math.round((migratedCount.value / totalClients.value) * 100)
    })

    function handleMigration() {
      refreshMigrated.value = !refreshMigrated.value
    }

    function showSnackbar(message, type = 'info') {
      const icons = {
        success: 'mdi-check-circle',
        error: 'mdi-alert-circle',
        warning: 'mdi-alert',
        info: 'mdi-information'
      }
      snackbar.value = {
        show: true,
        message,
        color: type,
        icon: icons[type] || icons.info
      }
    }

    return {
      legacyClients,
      legacyCount,
      migratedCount,
      refreshMigrated,
      snackbar,
      totalClients,
      migrationRate,
      updateLegacyClients,
      handleMigration,
      showSnackbar
    }
  }
}
</script>

<style>
.h-100 {
  height: 100%;
}

.v-card-title {
  padding: 16px 20px;
  font-weight: 600;
}

.v-data-table {
  border-radius: 0 0 8px 8px;
}

@media (max-width: 600px) {
  .v-container {
    padding: 12px;
  }
  
  .v-card {
    margin-bottom: 16px;
  }
}
</style>