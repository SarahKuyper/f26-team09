
# Requirements – Starter Template

**Project Name:** PrestoPaws
**Team: 9** Sarah Kuyper (Provider) and Colin Todd (Customer)
**Course:** CSC 340-01\
**Version:** 1.0\
**Date:** 2026-09-25

---

## 1. Overview
**Vision.** This app is for cat owners. The core problem we're trying to solve is "Owners want to find quality items for their cats". The outcome we're hoping for is to create a website for cat owners to buy cat-focused items from pet businesses.

**Glossary** Terms used in the project
- **Buyer/Customer:** The people who visit our website in order to buy item(s).
- **Seller/Provider:** The suppliers who use our website to sell their item(s).
- **Profile:** A collection of information about a user (for both customers and providers). This profile would include personal details (name, addresses, and payment type for customers), average shop ratings (for providers only), and a page for submitting new items to the shop (for providers only).
- **Item(s)/Inventory:** The specific item(s) that are sold by a supplier.

**Primary Users / Roles.**
**Provider (e.g., Teacher/Doctor/Pet Sitter/etc. )** — Overall goal is to be able to make an account and sell items on the website.

**Scope (this semester) - Provider only**
- User profiles (for Providers)
- Ability to see and respond to item reviews
- Selling items

**Out of scope (deferred) - Provider only**
- Provider verification
- Item subscription

> This document is **requirements‑level** and solution‑neutral; design decisions (UI layouts, API endpoints, schemas) are documented separately.

---

## 2. Functional Requirements (User Stories)
Write each story as: **As a `<role>`, I want `<capability>`, so that `<benefit>`.** Each story includes at least one **Given/When/Then** scenario.

### 2.1 Customer Stories
- **US-1 - Search and filter**

  _Story:_ As a customer, I want to search and filter products by category, brand, and price range so that I can find relevant supplies.

  _Acceptance:_
  ```gherkin
  Scenario: Filter products by category, brand, and price range
    Given the customer is on the product search page
    When they apply filters for category, brand, and a specific price range
    Then the search results update to display only products matching all selected criteria
    And the applied filter tags are visibly displayed on the page
  ```

- **US-2 - View product details**

  _Story:_ As a customer, I want to view detailed product descriptions, ingredients/size info, reviews and ratings to make informed purchases.

  _Acceptance:_
  ```gherkin
  Scenario: Viewing comprehensive product details
    Given the customer is on a product details page
    When the page finishes loading
    Then the customer should see the detailed product description
    And the ingredients and size information should be visible
    And the customer rating and user reviews should be displayed
  ```

- **US-3 - Add items to cart, complete checkout**

  _Story:_ As a customer, I want to add items to a shopping cart and complete a secure checkout

  _Acceptance:_
  ```gherkin
  Scenario: Add an item to the shopping cart
    Given the customer is viewing a product page
    When they select a quantity and click "Add to Cart"
    Then the item should be added to their shopping cart
    And the cart icon should update to show the correct total item count
  Scenario: Complete a secure checkout
    Given the customer has at least one item in their shopping cart
    When they proceed to checkout, enter valid shipping and payment details, and confirm the order
    Then the payment should be processed securely
    And the customer should see an order confirmation screen with a unique order ID
  ```

- **US-4 - Write a review after a purchase**

  _Story:_ As a customer, I want to write a review so that others can make informed purchases.

  _Acceptance:_
  ```gherkin
  Scenario: Write a review after a purchase
    Given I have purchased and recieved an item
    When I submit a review for that item
    Then the review should be saved and visible to other customers
  ```

### 2.2 Provider Stories

- **US-1 — Create, modify, and remove provider profile**  
  _Story:_ As a provider, I want to create, modify, and remove my business profile, so that customers have accurate information about my business and I can sell my items.  
  _Acceptance:_
  ```gherkin
  Scenario: Successfully register a business profile
    Given I am not registered
    When I submit my information and create a business account
    Then customers can view my account
    And I can manage my inventory
  
  Scenario: Remove a provider profile
    Given I am logged in as a provider
    When I click "Delete Profile" on my dashboard
    Then my profile and associated access are removed from the system
  ```

- **US-2 — <Create and manage products>**
  _Story:_ As a provider, I want to create pages that display a product, description, price, and other information, so that customers can view and purchase my items.
  _Acceptance:_
  ```gherkin
  Scenario: Create a new service item
    Given I am logged in as a provider
    When I fill out the "Publish Item" form with a name, description, price, stock, and category
    And I submit the form
    Then the item is saved to my inventory
    And customers can view the new item page
  ```

- **US-3 — <View customer statistics>**  
  _Story:_ As a provider, I want to view how many of which products have sold, as well as view the most recent reviews left on products, so that I can monitor my business performance.
  
  _Acceptance:_
  ```gherkin
  Scenario: View dashboard statistics and reviews
    Given I am logged in as a provider
    When I navigate to my main dashboard
    Then I should see a table displaying the total units sold for each of my products
    And I should see a "Recent Reviews" tab
    When I click the "Recent Reviews" tab
    Then I should see a list of all recent reviews left on my items
  ```

- **US-4 — <Reply to reviews>**  
  _Story:_ As a provider, I want to click on a review to be sent to the page where the review was left, so that I can reply to the review and publish the response. 
  _Acceptance:_
  ```gherkin
  Scenario: Respond to a review
    Given I am logged in as a provider on the Recent Reviews tab
    When I click "Reply to Review" on a specific review
    Then I am taken to the item page where the review was left
    When I enter a response and publish it
    Then the response is saved to the database
    And the reply is displayed visibly below the customer's review
  ```
---

## 3. Non-Functional Requirements
- **Performance:** Product search results and product detail pages should load within a few seconds under normal usage. Applying a search filter should update results within a few seconds.
- **Availability/Reliability:** The application should be available at least 99% of the time during testing. Cart contents should not be lost when a customer refreshes the page or navigates between pages.
- **Security/Privacy:** 
- **Usability:** A customer should be able to search for a product, add it to the cart, and begin checkout. The application should work in modern web browsers.

---

## 4. Assumptions, Constraints, and Policies
- **Assumptions**
- Customers have internet access and use a modern web browser.
- Providers are responsible for accurately describing products, prices, ingredients, sizes, and availability.
- Product reviews are submitted by customers who purchased the item.
- **Constraints**
- The project must be completed within the milestones listed.
- **Policies**
- Users must provide accurate account information.
- Providers may only list legal, cat-related products and must not post misleading information.
- Reviews must be relevant to the purchased product and must not contain abusive, offensive, or personal information.
---

## 5. Milestones (course‑aligned)
- **M1 Requirements** — this file + stories opened as issues. 
- **M2 High‑fidelity prototype** — core customer/provider flows fully interactive. 
- **M3 Design** — architecture, schema, API outline. 
- **M4 Backend API** — key endpoints + tests. 
- **M5 Increment** — ≥2 use cases end‑to‑end. 
- **M6 Final** — complete system & documentation. 

---

## 6. Change Management
- Stories are living artifacts; changes are tracked via repository issues and linked pull requests.  
- Major changes should update this SRS.
