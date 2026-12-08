# PrestoPaws
> Fall 2026 CSC 340-01 - Team 09

## Team Members
> Team Member #1 Sarah Kuyper (Provider)

> Team Member #2 Colin Todd (Customer)

## Description 
> PrestoPaws is an app dedicated to helping new cat owners find quality food, toys, etc. for their cats from official businesses using feedback from owners who have previously bought and used the item(s).
> The motivation for this app is to help cat owners maintain and care for their cats.

### Technical Implementation Summary
PrestoPaws is implemented as a full-stack Java web application using **Spring Boot**. 
* **Backend:** Java, Spring Boot, Spring Data JPA (for database interactions).
* **Frontend:** Thymeleaf (server-side HTML templating) and custom CSS.
* **Database:** Relational database mapped via JPA Entities (Provider, Item, Review, Order).
* **Architecture:** The project strictly follows the Model-View-Controller (MVC) design pattern. We utilize custom JPQL queries in our repositories to aggregate data (like calculating units sold) and map those results to dynamic Thymeleaf views.

### Folder Compartmentalization
The repository is structured to cleanly separate backend logic, frontend views, and documentation:
* **`/backend-api/src/main/java/com/csc340/prestopaws/`**: The core Java application.
  * **`controller/`**: Routes requests. Contains both REST API controllers (returning JSON) and MVC controllers (returning Thymeleaf HTML pages).
  * **`entity/`**: The JPA database models mapping to our database tables (e.g., `Item`, `Provider`, `Review`).
  * **`repository/`**: Spring Data JPA interfaces. Contains custom `@Query` annotations to fetch statistics and sort reviews.
  * **`service/`**: Business logic layer that connects controllers to repositories.
  * **`DTO/`**: Data Transfer Objects used for validating form submissions.
* **`/backend-api/src/main/resources/`**: 
  * **`templates/`**: Thymeleaf `.ftl` files organized by feature (`/provider`, `/item`).
  * **`static/`**: CSS stylesheets and image assets.
* **`/docs/`**: Contains the SRS Document, UML Class Diagram, and Test Plan.
* **`/high-fidelity-prototype/`**: Contains the initial UI/UX design mockups.

## App Functions

### 1. Customer (Colin Todd):
1. **Create/modify customer profile** - App will provide a button which leads to a profile setup page.
2. **View available items** - App will display a list of items that can be purchased. They can be searched for and filtered, and items will have info as well as their ratings/reviews displayed.
3. **Purchase items** - User can input payment/shipping info and purchase listed items.
4. **Create reviews** - User can leave a review and a rating for items purchased.

### 2. Provider (Sarah Kuyper):
1. **Create/modify/remove provider profile** - Businesses can create, modify, and remove a profile representing themselves; these profiles should be kept to one profile per business.
2. **Create services** - Providers can create pages that display a product, a description of the product, a price for the product, and other information about the product. Providers can also edit existing items.
3. **View customer statistics** - Providers can view in their profile an aggregated table showing how many of which products have sold. They also have a dedicated "Recent Reviews" tab to view the most recent reviews left on their products.
4. **Reply to reviews** - Providers can, in their reviews tab, click on a review to be sent to the page where the review was left. On the page, they can write, publish, and edit their response directly below the customer's review.
