import { expect, test } from "@playwright/test";

test("Demoblaze Add To Cart", async ({ page }) => {
  // go to url
  await page.goto("https://demoblaze.com/");
  // open homepage
  await page.getByRole("link", { name: "Home (current)" }).click();

  // Locate all the product cards
  const cards = page.locator(".card");

  // Count how many cards are actually on the page
  const cardCount = await cards.count();

  // Generate a random index between 0 and (cardCount - 1)
  const randomIndex = Math.floor(Math.random() * cardCount);

  // Click the link inside the randomly chosen card
  await cards.nth(randomIndex).locator("a").first().click();

  const nameLocator = page.locator("h2.name");
  const priceLocator = page.locator("h3.price-container");

  // Wait for the element to be visible before grabbing text
  await nameLocator.waitFor({ state: "visible" });

  const productName = await nameLocator.textContent();
  const productPrice = await priceLocator.textContent();

  // Clean the price (extracting digits only) to avoid assertion errors later
  const cleanPrice = productPrice?.match(/\d+/)?.[0];

  console.log(`Product: ${productName?.trim()}, Price: ${cleanPrice}`);

  await page.getByRole("link", { name: "Add to cart" }).click();

  // Wait for the dialog to actually appear and then handle it
  const dialogPromise = page.waitForEvent("dialog");
  const dialog = await dialogPromise;
  console.log(`Dialog message: ${dialog.message()}`);

  // Verify the text inside the popup
  expect(dialog.message()).toBe("Product added");

  await dialog.accept();

  // go to cart
  await page.getByRole("link", { name: "Cart", exact: true }).click();
  // 3. Assertions using the cleaned variables
  // The '!' tells TypeScript these won't be null
  await expect(page.locator("#tbodyid")).toContainText(productName!);
  await expect(page.locator("#tbodyid")).toContainText(cleanPrice!);
  await expect(page.locator("#totalp")).toContainText(cleanPrice!);
});
