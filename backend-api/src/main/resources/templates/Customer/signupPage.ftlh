<!DOCTYPE html>
<html lang="en">

<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title><#if editing>Update profile<#else>Sign up</#if> | PrestoPaws</title>
  <link rel="stylesheet" href="/css/Styling.css">
  <style>
    :root {
      --ink: #28313b;
      --muted: #697581;
      --cream: #fffaf1;
      --teal: #2c7772;
      --line: #eadfd2;
    }

    * {
      box-sizing: border-box;
    }

    body {
      display: flex;
      flex-direction: column;
      justify-content: center;
      align-items: center;
      min-height: 100vh;
      margin: 0;
      padding: 1rem;
      color: var(--ink);
      background: var(--cream);
      font-family: Georgia, "Times New Roman", serif;
    }

    main {
      width: min(100%, 430px);
      padding: 2.5rem;
      background: white;
      border: 1px solid var(--line);
      border-radius: 10px;
      text-align: center;
    }

    img {
      width: 70px;
      height: 70px;
      border-radius: 0;
      object-fit: cover;
    }

    h1 {
      margin: 1rem 0 0.5rem;
      font-size: 2.5rem;
    }

    p {
      color: var(--muted);
      font-family: Arial, sans-serif;
    }

    form {
      display: grid;
      gap: 1rem;
      margin-top: 1.5rem;
      text-align: left;
    }

    label {
      color: var(--ink);
      font-family: Arial, sans-serif;
      font-size: 0.9rem;
      font-weight: 700;
    }

    input {
      width: 100%;
      margin-top: 0.35rem;
      padding: 0.75rem;
      border: 1px solid var(--line);
      border-radius: 5px;
      color: var(--ink);
      font: inherit;
    }

    button {
      padding: 0.8rem;
      border: 0;
      border-radius: 5px;
      color: white;
      background: var(--teal);
      cursor: pointer;
      font: 700 1rem Arial, sans-serif;
    }

    a {
      display: inline-block;
      margin-top: 1rem;
      color: var(--teal);
      font-family: Arial, sans-serif;
      font-weight: 700;
      text-decoration: none;
    }

    footer {
      margin-top: 1rem;
      color: var(--muted);
      font-size: 0.9rem;
      font-family: Arial, sans-serif;
    }
  </style>
</head>

<body>
  <header class="site-header">
    <a class="brand" href="/homePage"><img src="/Images/logo.jpg" alt="PrestoPaws logo"><span>PrestoPaws</span></a>
    <nav class="site-nav"><a href="/homePage">Shop</a><a href="/loginPage">Log in</a></nav>
  </header>
  <main>
    <p class="category">Customer account</p>
    <h1 class="page-title"><#if editing>Update your profile<#else>Join the pack.</#if></h1>
    <p><#if editing>Keep your contact and shipping details up to date.<#else>Create an account to shop and review items.</#if></p>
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
    <form action="<#if editing>/profilePage<#else>/signupPage</#if>" method="post" class="checkout-form">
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
        <h2>Shipping address</h2>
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
      <#if !editing>
        <section class="form-section">
          <h2>Password</h2>
          <label for="password">Password
            <input id="password" name="password" type="password" autocomplete="new-password" minlength="8" required
              aria-invalid="<#if fieldErrors?? && fieldErrors.password??>true<#else>false</#if>">
            <#if fieldErrors?? && fieldErrors.password??><span class="field-error">${fieldErrors.password}</span></#if>
          </label>
          <label for="confirmPassword">Confirm password
            <input id="confirmPassword" name="confirmPassword" type="password" autocomplete="new-password"
              minlength="8" required
              aria-invalid="<#if fieldErrors?? && fieldErrors.confirmPassword??>true<#else>false</#if>">
            <#if fieldErrors?? && fieldErrors.confirmPassword??><span class="field-error">${fieldErrors.confirmPassword}</span></#if>
          </label>
        </section>
      </#if>
      <button class="button" type="submit"><#if editing>Save profile<#else>Create account</#if></button>
    </form>
    <#if !editing>
      <p>Are you a provider? <a class="text-link" href="/providers/login">Provider log in</a> or
        <a class="text-link" href="/providers/signup">create an account</a>.</p>
    </#if>
    <p><a href="/homePage">Back to shop</a></p>
  </main>
  <footer class="site-footer">© 2026 PrestoPaws. Made for cats. Chosen by people who adore them.</footer>
</body>

</html>