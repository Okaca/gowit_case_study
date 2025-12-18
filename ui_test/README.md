````markdown
# Playwright UI Automation Suite

This project contains end-to-end (E2E) tests for the [Demoblaze](https://demoblaze.com/) website. It uses Playwright to validate user flows such as category navigation and the "Add to Cart" functionality.

## 📋 Features

- **Randomized Testing**: Selects products dynamically from the laptop category.
- **Dialog Handling**: Automatically handles browser alerts and confirms product additions.
- **Assertions**: Validates product names and prices across the product page and the cart.

## ⚙️ Installation

1. Navigate to this directory:

   ```bash
   cd ui_test
   ```

2. Install dependencies:

   ```bash
   npm install
   ```

3. Install required browsers:

   ```bash
   npx playwright install --with-deps
   ```

4. Run tests
   ```bash
   npx playwright test
   ```
````
