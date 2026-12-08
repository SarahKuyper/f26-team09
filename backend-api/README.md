# PrestoPaws Backend API

## UML Diagram

![UML Diagram](../docs/team09%20UML%20design%20END.png "UML Design")

## Endpoints

Customer (Colin Todd)
| Method | Path | Description | Success |
|--------|------|-------------|---------|
| `POST` | `/api/customers` | Create a customer profile | 201 |
| `GET` | `/api/customers` | List all customers | 200 |
| `GET` | `/api/customers/{id}` | Get a specific customer | 200 |
| `POST` | `/api/customers/orders` | Create an order | 201 |
| `GET` | `/api/customers/orders` | List orders | 200 |
| `GET` | `/api/customers/orders/{id}` | Get a specific order | 200 |
| `GET` | `/api/customers/orders/buyer/{buyerId}` | List a customer’s orders | 200 |
| `POST` | `/api/customers/order-items/order/{orderId}` | Add an item to an existing order | 201 |
| `GET` | `/api/customers/order-items` | List all ordered items | 200 |
| `GET` | `/api/customers/order-items/{id}` | Get a specific ordered item | 200 |
| `POST` | `/api/customers/reviews` | Create a review | 201 |

#### `POST /api/customers` example
```json
{
"name": "Alex Buyer",
"email": "alex@example.com",
"password": "example-password"
}
```

#### `POST /api/customers/orders` example
```json
{
  "buyerId": 1,
  "shippingPrice": 5.00,
  "orderItems": [
    {
      "itemId": 3,
      "quantity": 2
    },
    {
      "itemId": 4,
      "quantity": 1
    }
  ]
}
```
Please note that you must use existing IDs when Posting.

#### `POST /api/customers/order-items/order/{orderId}` example
```json
{
"itemId": 4,
"quantity": 2
}
```

#### `POST /api/customers/reviews` example
```json
{
"buyerId": 12,
"itemId": 4,
"rating": 5,
"comment": "Exactly what I was looking for."
}
```


Provider (Sarah Kuyper)
| Method | Path | Description | Success |
|--------|------|-------------|---------|
| `GET` | `/api/providers/reviews` | List reviews | 200 |
| `GET` | `/api/providers/reviews/{id}` | Get a specific review | 200 |
| `GET` | `/api/providers/reviews/item/{itemId}` | List reviews for an item | 200 |
| `GET` | `/api/providers/reviews/provider/{providerId}` | List reviews for a provider | 200 |
| `POST` | `/api/items` | Creates an item | 201 |
| `GET` | `/api/items` | Returns all items | 200 |
| `POST` | `/api/providers` | Creates a provider profile | 201 |
| `GET` | `/api/providers` | List all providers | 200 |
| `GET` | `/api/providers/{id}` | Get a specific provider | 200 |

#### `POST /api/items` example
```json
{
"name": "Paw Balm",
"description": "Moisturizing balm for paws",
"price": 12.99,
"stockQuantity": 25,
"category": "Grooming",
"isAvailable": true,
"imageUrl": "https://example.com/paw-balm.jpg",
"providerId": 3
}
```
#### `POST /api/providers` example
```json
{
"name": "Example Provider",
"email": "provider@example.com",
"password": "example-password"
}
```

There are currently no update or delete endpoints.

### Link to deployed API on Render

https://f26-team09-prestopaws-backend.onrender.com

NOTICE: Free Render services sleep when idle, so the first request can take up to a minute.

---

## Part 2: MVC Implementation Mapping

### 1. Create/modify/remove provider profile
*   **Model (Entities):** `Provider.java`
*   **Controller:** `ProviderMvcController.java` (`createForm()`, `create()`, `editForm()`, `update()`, `delete()`)
*   **View:** `templates/provider/form.ftl`, `templates/provider/profile.ftl`

### 2. Create services (products)
*   **Model (Entities):** `Item.java`, DTO: `ItemRequest.java`
*   **Controller:** `ItemMvcController.java` (`createForm()`, `create()`, `editForm()`, `update()`)
*   **View:** `templates/item/form.ftl`, `templates/item/list.ftl`

### 3. View customer statistics
*   **Model (Entities):** `OrderItem.java`, `Review.java`
*   **Repository Queries:** 
    *   `OrderRepository.findSalesStatsByProviderId()` (Uses custom JPQL `@Query` to `SUM(oi.quantity)` and `GROUP BY` item).
    *   `ReviewRepository.findRecentReviewsByProviderId()` (Orders reviews by ID descending).
*   **Controller:** 
    *   `ProviderMvcController.viewProfile()` (Fetches stats for the main profile dashboard).
    *   `ProviderMvcController.viewReviews()` (Fetches reviews for the dedicated reviews tab).
*   **View:** `templates/provider/profile.ftl` (Renders the statistics table), `templates/provider/reviews.ftl` (Renders the review cards).

### 4. Reply to reviews
*   **Model (Entities):** `Review.java` (Contains the `providerReply` string field).
*   **Controller:** `ItemMvcController.submitReviewReply()` (Handles the POST request, validates the review belongs to the item, saves the reply to the DB, and redirects back).
*   **View:** `templates/item/form.ftl` (Contains Thymeleaf logic to render the review, display the reply if it exists, or show the text area form if it doesn't).

---

## Part 3: Provider Test Scenarios

### Scenario 1: Viewing Customer Statistics and Recent Reviews
1. Navigate to a Provider's profile page (e.g., `/providers/1`).
2. **Expected Result:** The page loads. The "Customer Statistics" table displays product names and total units sold. 
3. Click the "Recent Reviews" dashboard card.
4. **Expected Result:** The user is routed to `/providers/{id}/reviews`. The page displays a styled list of recent reviews, including rating, product name, and text.

### Scenario 2: Replying to a Review
1. On the Recent Reviews page, locate a review and click "Reply to Review".
2. **Expected Result:** The user is routed to the Item's edit page. The browser scrolls down to the specific review. A text box and "Publish Reply" button are visible.
3. Type a response and click "Publish Reply".
4. **Expected Result:** The page reloads. The text box disappears, and the provider's reply is displayed in a styled blue box beneath the customer's review.
5. Refresh the page.
6. **Expected Result:** The reply remains, confirming database persistence.