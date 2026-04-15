import { defineConfig, devices } from '@playwright/test';

export default defineConfig({
  testDir: './specs',
  fullyParallel: false,
  forbidOnly: !!process.env.CI,
  retries: process.env.CI ? 2 : 0,
  workers: 1,
  reporter: [['html', { open: 'never', outputFolder: '../reports/playwright' }]],
  outputDir: '../results/e2e',
  use: {
    baseURL: 'http://localhost:5173/',
    trace: 'on-first-retry',
  },
  webServer: [
    {
      command: '..\\..\\backend\\mvnw.cmd -f ..\\..\\backend\\pom.xml spring-boot:run',
      env: {
        ...process.env,
        APP_BOOTSTRAP_TEST_DATA: 'true',
        APP_FRONTEND_URL: 'http://localhost:5173',
        UPLOAD_DIR: '..\\..\\backend\\uploads',
      },
      url: 'http://localhost:8080/',
      reuseExistingServer: !process.env.CI,
      timeout: 180000,
    },
    {
      command: 'npm --prefix ..\\..\\frontend run dev -- --host localhost --port 5173',
      url: 'http://localhost:5173/',
      reuseExistingServer: !process.env.CI,
      timeout: 120000,
    }
  ],
  projects: [
    {
      name: 'chromium',
      use: { ...devices['Desktop Chrome'] },
    },
  ],
});
