import { expect, test } from "@playwright/test";
import { LoginPage } from "./LoginPage";

test("rejects empty credentials with an accessible error message", async ({ page }) => {
  const login = new LoginPage(page);
  await login.goto(process.env.BASE_URL ?? "https://example.com");
  await login.submit.click();
  await expect(page.getByRole("alert")).toBeVisible();
});
