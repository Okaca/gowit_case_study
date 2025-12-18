# Multi-Platform Test Suite

This repository contains automated test suites for both UI and API layers of the application.

## 📂 Project Structure

- **ui_test/**: UI Automation suite using Playwright (JavaScript).
- **mockapi/**: API Mock tests and validation using Java.

## 🛠 Prerequisites

Before running the tests, ensure you have the following installed:

- [Node.js](https://nodejs.org/) (v18+)
- [Java JDK](https://adoptium.net/) (v21 recommended)
- [Maven](https://maven.apache.org/) (for Java API tests)

---

## 🚀 Quick Start

### UI Tests (Playwright)

```bash
cd ui_test
npm install
npx playwright install --with-deps  # Installs browsers and system dependencies
npx playwright test
```
