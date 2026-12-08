<!DOCTYPE html>
<html>
<head>
    <title>Error - PrestoPaws</title>
    <link rel="stylesheet" href="/css/Styling.css">
</head>
<body>
    <header>
        <a class="brand" href="/">
            <img src="/Images/logo.jpg" alt="PrestoPaws Logo">
            PrestoPaws
        </a>
    </header>

    <main>
        <h2>Oops!</h2>
        <p style="color: #e67d63; font-weight: bold;">${message!"Something went wrong."}</p>
        
        <!-- Navigation buttons -->
        <div style="margin-top: 2rem;">
            <!-- This button uses JavaScript to go back to the exact page you came from (e.g., the Profile) -->
            <button onclick="history.back()" class="button" style="width: auto; margin-right: 15px;">&larr; Return to previous page</button>
            
            <!-- This is your standard home button -->
            <a href="/" class="button" style="width: auto; display: inline-block; text-decoration: none; text-align: center;">Return to home</a>
        </div>
    </main>

    <footer style="margin-top: 3rem;">
        &copy; 2026 PrestoPaws
    </footer>
</body>
</html>