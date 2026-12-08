<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Provider sign up | PrestoPaws</title>
    <link rel="stylesheet" href="/css/Styling.css">
    <style>
        body { justify-content: center; }
        .auth-card {
            width: min(100% - 2rem, 520px);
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
        .field-error { color: #a4262c; font-size: 0.85rem; font-weight: 400; }
        .validation-summary { color: #7d1d22; }
    </style>
</head>
<body>
    <header class="site-header">
        <a class="brand" href="/homePage"><img src="/Images/logo.jpg" alt="PrestoPaws logo"><span>PrestoPaws</span></a>
        <nav class="site-nav"><a href="/providers/login">Provider log in</a><a href="/homePage">Shop</a></nav>
    </header>
    <main class="auth-card">
        <p class="category">Provider account</p>
        <h1 class="page-title">Join PrestoPaws.</h1>
        <p>Create an account to publish products and manage your inventory.</p>
        <#if errors?? && errors.hasErrors()>
            <div class="validation-summary" role="alert">
                <p>Please correct the highlighted account details.</p>
            </div>
        </#if>
        <form action="/providers/signup" method="post">
            <label for="name">Business name
                <input id="name" name="name" type="text" autocomplete="organization"
                    value="${providerForm.name!}" required
                    aria-invalid="<#if errors?? && errors.hasFieldErrors('name')>true<#else>false</#if>">
                <#if errors?? && errors.hasFieldErrors("name")>
                    <span class="field-error">${errors.getFieldError("name").defaultMessage}</span>
                </#if>
            </label>
            <label for="email">Email address
                <input id="email" name="email" type="email" autocomplete="email"
                    value="${providerForm.email!}" required
                    aria-invalid="<#if errors?? && errors.hasFieldErrors('email')>true<#else>false</#if>">
                <#if errors?? && errors.hasFieldErrors("email")>
                    <span class="field-error">${errors.getFieldError("email").defaultMessage}</span>
                </#if>
            </label>
            <label for="password">Password
                <input id="password" name="password" type="password" autocomplete="new-password"
                    minlength="8" required
                    aria-invalid="<#if errors?? && errors.hasFieldErrors('password')>true<#else>false</#if>">
                <#if errors?? && errors.hasFieldErrors("password")>
                    <span class="field-error">${errors.getFieldError("password").defaultMessage}</span>
                </#if>
            </label>
            <label for="confirmPassword">Confirm password
                <input id="confirmPassword" name="confirmPassword" type="password" autocomplete="new-password"
                    minlength="8" required
                    aria-invalid="<#if errors?? && errors.hasFieldErrors('confirmPassword')>true<#else>false</#if>">
                <#if errors?? && errors.hasFieldErrors("confirmPassword")>
                    <span class="field-error">${errors.getFieldError("confirmPassword").defaultMessage}</span>
                </#if>
            </label>
            <button class="button" type="submit">Create provider account</button>
        </form>
        <p>Already a provider? <a class="text-link" href="/providers/login">Log in</a></p>
    </main>
    <footer class="site-footer">© 2026 PrestoPaws. Made for cats. Chosen by people who adore them.</footer>
</body>
</html>
