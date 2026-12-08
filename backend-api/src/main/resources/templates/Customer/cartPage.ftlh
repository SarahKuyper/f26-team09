<!DOCTYPE html>
<html lang="en">

<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Your cart | PrestoPaws</title>
  <link rel="stylesheet" href="/css/Styling.css">
</head>

<body>
  <header class="site-header">
    <a class="brand" href="/homePage"><img src="/Images/logo.jpg" alt="PrestoPaws logo"><span>PrestoPaws</span></a>
    <nav class="site-nav" aria-label="Account and cart navigation">
      <a href="/homePage">Shop</a>
      <#if buyer??>
        <a href="/profilePage">My profile</a>
      <#else>
        <a href="/loginPage">Log in</a><a href="/signupPage">Sign up</a>
      </#if>
      <a class="cart-link" href="/cartPage">Cart (${cartCount})</a>
    </nav>
  </header>
  <main>
    <p class="category">Your selection</p>
    <h1 class="page-title">Your cart</h1>
    <#if errorMessage??><p class="error-message" role="alert">${errorMessage}</p></#if>
    <#if cartLines?has_content>
      <div class="cart-layout">
        <section class="cart-items" aria-label="Cart items">
          <#list cartLines as line>
            <article class="cart-line">
              <div>
                <h2><a href="/productPage?id=${line.item.id?c}">${line.item.name}</a></h2>
                <p><#if line.item.price??>$${line.item.price?string["0.00"]}<#else>Price unavailable</#if></p>
              </div>
              <form action="/cart/update" method="post" class="quantity-form">
                <input type="hidden" name="itemId" value="${line.item.id?c}">
                <label for="quantity-${line.item.id?c}">Quantity
                  <input id="quantity-${line.item.id?c}" name="quantity" type="number" min="1"
                    max="${line.item.stockQuantity!1}" value="${line.quantity}" required>
                </label>
                <button class="button secondary" type="submit">Update</button>
              </form>
              <strong>$${line.lineTotal?string["0.00"]}</strong>
              <form action="/cart/remove" method="post">
                <input type="hidden" name="itemId" value="${line.item.id?c}">
                <button class="text-button" type="submit">Remove</button>
              </form>
            </article>
          </#list>
        </section>
        <aside class="summary">
          <h2>Order summary</h2>
          <div><span>Subtotal</span><strong>$${subtotal?string["0.00"]}</strong></div>
          <div><span>Shipping</span><span>Free</span></div>
          <div class="summary-total"><span>Total</span><strong>$${subtotal?string["0.00"]}</strong></div>
          <a class="button" href="/checkoutPage">Continue to checkout</a>
        </aside>
      </div>
    <#else>
      <section class="empty-state">
        <h2>Your cart is empty.</h2>
        <p>Find something thoughtful for your cat and it will appear here.</p>
        <a class="button" href="/homePage">Continue shopping</a>
      </section>
    </#if>
  </main>
  <footer class="site-footer">© 2026 PrestoPaws. Made for cats. Chosen by people who adore them.</footer>
</body>

</html>
