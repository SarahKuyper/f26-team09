<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Provider log in | PrestoPaws</title>
    <link rel="stylesheet" href="/css/Styling.css">
    <style>
        body { justify-content: center; }
        .auth-card {
            width: min(100% - 2rem, 430px);
            margin: auto;
            padding: 2rem;
            background: white;
            border: 1px solid var(--line);
            border-radius: 10px;
        }
        .auth-card > p, .auth-card label { font-family: Arial, sans-serif; }
        .auth-card form { display: grid; gap: 1rem; margin-top: 1.5rem; }
        .auth-card label { display: grid; gap: 0.4rem; font-weight: 700; }
        .auth-card input { padding: 0.75rem; border: 1px solid var(--line); border-radius: 5px; font: inherit; }
        .auth-card .button { color: white; background: var(--teal); border-radius: 5px; }
        .auth-card .text-link { color: var(--teal); }
        .error-message { color: #a4262c; }
    </style>
</head>
<body>
    <header class="site-header">
        <a class="brand" href="/homePage"><img src="/Images/logo.jpg" alt="PrestoPaws logo"><span>PrestoPaws</span></a>
        <nav class="site-nav"><a href="/loginPage">Customer log in</a><a href="/homePage">Shop</a></nav>
    </header>
    <main class="auth-card">
        <p class="category">Provider account</p>
        <h1 class="page-title">Welcome back.</h1>
        <p>Log in to manage your provider profile and inventory.</p>
        <#if errorMessage??><p class="error-message" role="alert">${errorMessage}</p></#if>
        <form action="/providers/login" method="post">
            <label for="email">Email address
                <input id="email" name="email" type="email" autocomplete="email" required>
            </label>
            <label for="password">Password
                <input id="password" name="password" type="password" autocomplete="current-password" required>
            </label>
            <button class="button" type="submit">Log in</button>
        </form>
        <p>New provider? <a class="text-link" href="/providers/signup">Create a provider account</a></p>
    </main>
    <footer class="site-footer">© 2026 PrestoPaws. Made for cats. Chosen by people who adore them.</footer>
</body>
</html>
