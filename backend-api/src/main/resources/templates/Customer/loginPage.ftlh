<!DOCTYPE html>
<html lang="en">

<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Log in | PrestoPaws</title>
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
      display: block;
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
    <nav class="site-nav"><a href="/homePage">Shop</a><a href="/signupPage">Create account</a></nav>
  </header>
  <main>
    <p class="category">Customer account</p>
    <h1 class="page-title">Welcome back.</h1>
    <p>Log in to continue shopping.</p>
    <#if errorMessage??><p class="error-message" role="alert">${errorMessage}</p></#if>
    <form action="/loginPage" method="post" class="checkout-form">
      <input type="hidden" name="next" value="${next!'/profilePage'}">
      <label for="email">Email address
        <input id="email" name="email" type="email" autocomplete="email" required>
      </label>
      <label for="password">Password
        <input id="password" name="password" type="password" autocomplete="current-password" required>
      </label>
      <button class="button" type="submit">Log in</button>
    </form>
    <p>Are you a provider? <a class="text-link" href="/providers/login">Provider log in</a> or
      <a class="text-link" href="/providers/signup">create an account</a>.</p>
    <p><a href="/homePage">Back to shop</a></p>
  </main>
  <footer class="site-footer">© 2026 PrestoPaws. Made for cats. Chosen by people who adore them.</footer>
</body>

</html>