import { defineConfig } from '@playwright/test';

// End-to-end tests run against the demo build (bundled seed data, no backend needed).
export default defineConfig({
  testDir: './e2e',
  use: { baseURL: 'http://localhost:4300', launchOptions: process.env['BP'] ? { executablePath: process.env['BP'] } : {} },
  webServer: { command: 'python3 -m http.server 4300 -d dist/frontend/browser', port: 4300, reuseExistingServer: true }
});
