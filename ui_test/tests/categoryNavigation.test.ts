import { expect, test } from "@playwright/test";

test("Demoblaze Navigate", async ({ page }) => {
  await page.goto("https://demoblaze.com/");

  // wait until laptops are clickable
  await expect(page.locator("a.list-group-item:nth-child(3)")).toBeVisible();
  // Navigate to Laptops
  await page.getByRole("link", { name: "Laptops" }).click();

  // Click specific product by its name
  await page
    .locator(".card")
    .filter({ hasText: "Sony vaio i5" })
    .getByRole("link", { name: "Sony vaio i5" })
    .click();

  // assertions
  await expect(page.locator("h2")).toContainText("Sony vaio i5");
  await expect(page.locator("h3")).toContainText("$790 *includes tax");
  await expect(page.locator("#more-information")).toContainText(
    "Product descriptionSony is so confident that the VAIO S is a superior ultraportable laptop that the company proudly compares the notebook to Apple's 13-inch MacBook Pro. And in a lot of ways this notebook is better, thanks to a lighter weight."
  );

  // add to cart
  await page.getByRole("link", { name: "Add to cart" }).click();

  // Wait for the dialog to actually appear and then handle it
  const dialogPromise = page.waitForEvent("dialog");
  const dialog = await dialogPromise;
  console.log(`Dialog message: ${dialog.message()}`);

  // Verify the text inside the popup
  expect(dialog.message()).toBe("Product added");

  await dialog.accept();
});
