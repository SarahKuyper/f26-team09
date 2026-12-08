<!DOCTYPE html>
<html lang="en">

<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Checkout | PrestoPaws</title>
  <link rel="stylesheet" href="/css/Styling.css">
</head>

<body>
  <header class="site-header">
    <a class="brand" href="/homePage"><img src="/Images/logo.jpg" alt="PrestoPaws logo"><span>PrestoPaws</span></a>
    <nav class="site-nav"><a href="/homePage">Shop</a><a href="/cartPage">Cart (${cartCount!0})</a></nav>
  </header>
  <main>
    <#if orderCreated?? && orderCreated>
      <section class="confirmation" role="status">
        <p class="category">Order received</p>
        <h1 class="page-title">Thank you for your order.</h1>
        <p>Your order has been recorded. No payment was processed.</p>
        <p class="order-id">Order ID: <strong>${orderId?c}</strong></p>
        <a class="button" href="/homePage">Continue shopping</a>
      </section>
    <#else>
      <p class="category">Almost there</p>
      <h1 class="page-title">Checkout</h1>
      <#if errorMessage??><p class="error-message" role="alert">${errorMessage}</p></#if>
      <div class="checkout-layout">
        <form action="/checkoutPage" method="post" class="checkout-form">
          <section class="form-section">
            <h2>Contact</h2>
            <label for="email">Email address
              <input id="email" type="email" name="email" autocomplete="email" value="${checkoutForm.email!}" required>
            </label>
          </section>
          <section class="form-section">
            <h2>Shipping address</h2>
            <label for="name">Full name
              <input id="name" type="text" name="name" autocomplete="name" value="${checkoutForm.name!}" required>
            </label>
            <label for="address">Street address
              <input id="address" type="text" name="address" autocomplete="street-address"
                value="${checkoutForm.address!}" required>
            </label>
            <label for="city">City
              <input id="city" type="text" name="city" autocomplete="address-level2" value="${checkoutForm.city!}" required>
            </label>
            <label for="state">State
              <input id="state" type="text" name="state" autocomplete="address-level1" value="${checkoutForm.state!}" required>
            </label>
            <label for="zip">ZIP code
              <input id="zip" type="text" name="zip" autocomplete="postal-code" value="${checkoutForm.zip!}" required>
            </label>
          </section>
          <section class="form-section">
            <h2>Demo payment</h2>
            <p>This noncommercial demo does not accept or process payment credentials. Do not enter card details.</p>
            <label for="paymentMethod">Payment option (demo only)
              <select id="paymentMethod" name="paymentMethod" required>
                <option value="">Choose a demo option</option>
                <option value="DEMO_CARD">Simulated card payment</option>
                <option value="DEMO_WALLET">Simulated digital wallet</option>
              </select>
            </label>
            <label class="confirmation-check">
              <input type="checkbox" name="demoPaymentConfirmed" value="true" required>
              I understand this is a demo and no payment will be taken.
            </label>
          </section>
          <button class="button" type="submit">Place demo order</button>
        </form>
        <aside class="summary">
          <h2>Order summary</h2>
          <#list cartLines as line>
            <div><span>${line.quantity} × ${line.item.name}</span><strong>$${line.lineTotal?string["0.00"]}</strong></div>
          </#list>
          <div><span>Shipping</span><span>Free</span></div>
          <div class="summary-total"><span>Total</span><strong>$${subtotal?string["0.00"]}</strong></div>
          <a class="text-link" href="/cartPage">Edit cart</a>
        </aside>
      </div>
    </#if>
  </main>
  <footer class="site-footer">© 2026 PrestoPaws. Made for cats. Chosen by people who adore them.</footer>
</body>

</html>
