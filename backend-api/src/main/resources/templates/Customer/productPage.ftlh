<!DOCTYPE html>
<html lang="en">

<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>${product.name} | PrestoPaws</title>
  <link rel="stylesheet" href="/css/Styling.css">
</head>

<body>
  <header class="site-header">
    <a class="brand" href="/homePage"><img src="/Images/logo.jpg" alt="PrestoPaws logo"><span>PrestoPaws</span></a>
    <nav class="site-nav" aria-label="Account and cart navigation">
      <#if buyer??>
        <a href="/profilePage">My profile</a>
        <form action="/logout" method="post"><button class="nav-button" type="submit">Log out</button></form>
      <#else>
        <a href="/loginPage">Log in</a><a href="/signupPage">Sign up</a>
      </#if>
      <a class="cart-link" href="/cartPage">Cart (${cartCount!0})</a>
    </nav>
  </header>
  <main>
    <a class="breadcrumb" href="/homePage">← Back to shop</a>
    <section class="detail-layout" aria-live="polite">
      <div class="detail-image-wrap">
        <#if product.imageUrl?? && product.imageUrl?has_content>
          <img class="detail-image" src="${product.imageUrl}" alt="${product.name}">
        <#else>
          <img class="detail-image" src="/Images/NoImage.jpg" alt="${product.name}">
        </#if>
      </div>
      <div class="detail-copy">
        <#if product.category?? && product.category?has_content>
          <p class="category">${product.category}</p>
        </#if>
        <h1>${product.name}</h1>
        <#if product.price??>
          <p class="detail-price">$${product.price?string["0.00"]}</p>
        <#else>
          <p class="detail-price">Price unavailable</p>
        </#if>
        <#if product.description?? && product.description?has_content>
          <p class="description">${product.description}</p>
        <#else>
          <p class="description">No description is available for this item.</p>
        </#if>
        <p class="availability">
          <#if product.isAvailable?? && product.isAvailable && product.stockQuantity?? && product.stockQuantity gt 0>
            In stock (${product.stockQuantity} available)
          <#else>
            Currently unavailable
          </#if>
        </p>
        <#if product.isAvailable?? && product.isAvailable && product.stockQuantity?? && product.stockQuantity gt 0>
          <form action="/cart/add" method="post" class="add-to-cart-form">
            <input type="hidden" name="itemId" value="${product.id?c}">
            <label for="quantity">Quantity
              <input id="quantity" name="quantity" type="number" min="1" max="${product.stockQuantity}" value="1" required>
            </label>
            <button class="button" type="submit">Add to cart</button>
          </form>
        </#if>
      </div>
    </section>
    <section class="reviews" aria-labelledby="reviews-title">
      <h2 id="reviews-title">Customer reviews</h2>
      <#if reviewMessage??><p class="success-message" role="status">${reviewMessage}</p></#if>
      <#if reviewError??><p class="error-message" role="alert">${reviewError}</p></#if>
      <#list reviews as review>
        <article class="review">
          <p class="rating">Rating: ${review.rating}/5</p>
          <p class="review-text">${review.comment}</p>
          <#if review.replyText?? && review.replyText?has_content>
            <p class="review-reply"><strong>Provider reply:</strong> ${review.replyText}</p>
          </#if>
        </article>
      <#else>
        <p>No reviews yet for this item.</p>
      </#list>
      <#if canReview>
        <form action="/productPage/review" method="post" class="review-form">
          <input type="hidden" name="itemId" value="${product.id?c}">
          <label for="rating">Your rating
            <select id="rating" name="rating" required>
              <option value="">Choose a rating</option>
              <option value="5">5 — Excellent</option>
              <option value="4">4 — Good</option>
              <option value="3">3 — Okay</option>
              <option value="2">2 — Poor</option>
              <option value="1">1 — Bad</option>
            </select>
          </label>
          <label for="comment">Your review
            <textarea id="comment" name="comment" rows="4" maxlength="2000" required></textarea>
          </label>
          <button class="button" type="submit">Submit review</button>
        </form>
      <#elseif buyer??>
        <p>Purchase this item to leave a review.</p>
      <#else>
        <p><a href="/loginPage?next=%2FproductPage%3Fid%3D${product.id?c}">Log in after purchasing to leave a review.</a></p>
      </#if>
    </section>
  </main>
  <footer class="site-footer">© 2026 PrestoPaws. Made for cats. Chosen by people who adore them.</footer>
</body>

</html>
