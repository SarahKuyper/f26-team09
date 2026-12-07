**Project Name:** PrestoPaws \
**Version:** 1.0 \
**Date:** 2026-12-6 \
**Purpose:** Requirements test plan for the PrestoPaws application

## Actors

- Customer C1: User purchasing items
- Provider P1: Item seller

## Use Cases

#### 1. Provider US-1 - Make a business profile

1. Provider P1 submits information and creates a business acount

#### 2. Provider US-4 - Manage inventory

1. Provider P1 logs in and submits a price change for one of the items
2. Then the item's price in the database should be updated
3. P1 deletes an item
4. Then the item should no longer appear on the public shop page

#### 1. Provider US-6 - Update item stock

1. Provider P1 logs in and sets the stock quantity of an item to 0
2. Then the item should be marked as "isAvailable: false" and customers should not be able to add it to their cart 

#### 1. Customer US-1 - Search and filter

1. Customer C1 applies filters for category, brand, or a specific price range
2. Then the search results update to display only products matching all selected criteria
3. C1 searches for an item
4. Then the search results update to display only products searched for

#### 1. Customer US-2 - View product details

1. Customer C1 clicks on an item
2. Then the the detailed product description and the ingredients and size information should be visible

#### 1. Customer US-3 - Add items to cart & complete checkout

1. Customer C1 selects a quantity and clicks "Add to Cart"
2. Then the item should be added to their shopping cart
3. C1 goes to shopping cart, enters valid shipping and payment details, and confirms the order
4. Then C1 should see an order confirmation screen with a unique order ID

#### 1. Customer US-4 - Write a review after a purchase

1. Customer C1 writes a review after a purchase has been made
2. Then the review should be saved and visible to other customers

#### 1. Provider US-5 - View store dashboard
1. Provider P1 logs in to main dashboard
2. Then the total number of items published and average rating is visible

#### 1. Provider US-2 - See customer reviews
1. Provider P1 navigates to the reviews section of the dashboard
2. Then a list of all reviews left on items is visible

#### 1. Provider US-3 - Respond to reviews
1. Provider P1 responds to a review
2. Then the response is saved and visible


## CROSS-CUTTING TEST SCENARIOS (Non-Functional Requirements)

### Performance Requirements

### Usability Requirements
