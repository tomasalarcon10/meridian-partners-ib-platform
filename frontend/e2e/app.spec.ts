import { expect, test } from '@playwright/test';

test('home shows the brand and the modules', async ({ page }) => {
  await page.goto('/');
  await expect(page.locator('h1')).toContainText('Meridian Partners');
  await expect(page.locator('.card-module').first()).toBeVisible();
});

test('a module lists records and opens a detail', async ({ page }) => {
  await page.goto('/#/e/clientes');
  await expect(page.locator('h1')).toContainText('Cliente');
  await page.locator('tbody tr').first().click();
  await expect(page.locator('.calc')).toBeVisible();
});

test('unknown routes show the 404 page', async ({ page }) => {
  await page.goto('/#/no-existe/de-verdad/no');
  await expect(page.getByText('404')).toBeVisible();
});
