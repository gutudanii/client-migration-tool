import { createApp } from 'vue';
import { createVuetify } from 'vuetify';
import App from './App.vue';

// Vuetify components and directives
import * as components from 'vuetify/components';
import * as directives from 'vuetify/directives';

// Icons
import { aliases, mdi } from 'vuetify/iconsets/mdi';
import '@mdi/font/css/materialdesignicons.css';

// Vuetify styles
import 'vuetify/styles';

// Create Vuetify with proper configuration
const vuetify = createVuetify({
  components,
  directives,
  icons: {
    defaultSet: 'mdi',
    aliases,
    sets: { mdi }
  },
  theme: {
    defaultTheme: 'light',
    themes: {
      light: {
        colors: {
          primary: '#1976D2', // More standard blue
          secondary: '#424242',
          accent: '#82B1FF',
          error: '#FF5252',
          info: '#2196F3',
          success: '#4CAF50',
          warning: '#FFC107'
        }
      }
    }
  },
  defaults: {
    VBtn: {
      variant: 'tonal',
      class: 'text-none',
      rounded: 'sm'
    },
    VCard: {
      rounded: 'md',
      elevation: 1
    },
    VTextField: {
      variant: 'outlined',
      density: 'comfortable'
    },
    VSelect: {
      variant: 'outlined',
      density: 'comfortable'
    },
    VDataTable: {
      fixedHeader: true,
      hover: true
    }
  }
});

// Create and mount the app
const app = createApp(App);
app.use(vuetify);
app.mount('#app');