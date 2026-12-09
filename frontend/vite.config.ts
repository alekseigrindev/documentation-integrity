import react from '@vitejs/plugin-react'
import { defineConfig } from 'vitest/config'

export default defineConfig({
  plugins: [react()],
  server: {
    proxy: {
      // Source CRUD (list, register, update) moved to api-service.
      // Regex keys start with '^'; the first matching key wins, so this goes first.
      '^/api/admin/sources(/[^/]+)?$': 'http://localhost:8080',
      // Publisher CRUD moved to api-service.
      '/api/admin/publishers': 'http://localhost:8080',
      // Connector catalog moved to api-service.
      '/api/admin/connectors': 'http://localhost:8080',
      // Everything else is still served by ingestion-service.
      '/api': 'http://localhost:27394',
    },
  },
  test: {
    environment: 'jsdom',
    setupFiles: './src/test/setup.ts',
  },
})
