<!DOCTYPE html>
<html lang="en">

<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>My profile | PrestoPaws</title>
  <link rel="stylesheet" href="/css/Styling.css">
</head>

<body>
  <header class="site-header">
    <a class="brand" href="/homePage"><img src="/Images/logo.jpg" alt="PrestoPaws logo"><span>PrestoPaws</span></a>
    <nav class="site-nav" aria-label="Account and cart navigation">
      <a href="/homePage">Shop</a><a href="/cartPage">Cart (${cartCount!0})</a>
      <form action="/logout" method="post"><button class="nav-button" type="submit">Log out</button></form>
    </nav>
  </header>
  <main>
    <p class="category">Customer account</p>
    <h1 class="page-title">My profile</h1>
    <#if profileUpdated?? && profileUpdated><p class="success-message" role="status">Your profile was updated.</p></#if>
    <#if errorMessage??>
      <div class="validation-summary" role="alert">
        <p>${errorMessage}</p>
        <ul>
          <#list validationErrors as validationError>
            <li>${validationError}</li>
          </#list>
        </ul>
      </div>
    </#if>
    <form action="/profilePage" method="post" class="checkout-form profile-form">
      <section class="form-section">
        <h2>Account details</h2>
        <label for="name">Full name
          <input id="name" name="name" type="text" autocomplete="name" value="${profileForm.name!}" required
            aria-invalid="<#if fieldErrors?? && fieldErrors.name??>true<#else>false</#if>">
          <#if fieldErrors?? && fieldErrors.name??><span class="field-error">${fieldErrors.name}</span></#if>
        </label>
        <label for="email">Email address
          <input id="email" name="email" type="email" autocomplete="email" value="${profileForm.email!}" required
            aria-invalid="<#if fieldErrors?? && fieldErrors.email??>true<#else>false</#if>">
          <#if fieldErrors?? && fieldErrors.email??><span class="field-error">${fieldErrors.email}</span></#if>
        </label>
        <label for="phoneNumber">Phone number
          <input id="phoneNumber" name="phoneNumber" type="tel" autocomplete="tel" value="${profileForm.phoneNumber!}">
        </label>
      </section>
      <section class="form-section">
        <h2>Saved shipping address</h2>
        <label for="shippingAddress">Street address
          <input id="shippingAddress" name="shippingAddress" autocomplete="street-address"
            value="${profileForm.shippingAddress!}">
        </label>
        <label for="shippingCity">City
          <input id="shippingCity" name="shippingCity" autocomplete="address-level2" value="${profileForm.shippingCity!}">
        </label>
        <label for="shippingState">State
          <input id="shippingState" name="shippingState" autocomplete="address-level1" value="${profileForm.shippingState!}">
        </label>
        <label for="shippingPostalCode">ZIP code
          <input id="shippingPostalCode" name="shippingPostalCode" autocomplete="postal-code"
            value="${profileForm.shippingPostalCode!}">
        </label>
      </section>
      <button class="button" type="submit">Save profile</button>
    </form>
    <p><a href="/homePage">Continue shopping</a></p>
  </main>
  <footer class="site-footer">© 2026 PrestoPaws. Made for cats. Chosen by people who adore them.</footer>
</body>

</html>
