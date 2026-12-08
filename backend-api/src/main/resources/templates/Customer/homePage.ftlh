<!DOCTYPE html>
<html lang="en">

<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>PrestoPaws | Cat Supplies</title>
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
    <section class="intro">
      <div>
        <h1>Good things<br>for good cats.</h1>
        <nav class="category-nav" aria-label="Product categories">
          <a href="/homePage?category=Care"<#if selectedCategory?lower_case == "care"> class="active"</#if>>Care</a>
          <a href="/homePage?category=Food"<#if selectedCategory?lower_case == "food"> class="active"</#if>>Food</a>
          <a href="/homePage?category=Toys"<#if selectedCategory?lower_case == "toys"> class="active"</#if>>Toys</a>
          <a href="/homePage?category=Feeders"<#if selectedCategory?lower_case == "feeders"> class="active"</#if>>Feeders</a>
        </nav>
      </div>
      <p>Thoughtfully chosen supplies for curious paws, cozy naps, and every little adventure.</p>
    </section>
    <section class="catalog" aria-labelledby="catalog-title">
      <div class="catalog-heading">
        <h2 id="catalog-title">Shop cat essentials</h2>
        <span>${resultCount} <#if resultCount == 1>item<#else>items</#if></span>
      </div>
      <form class="search-form" role="search" action="/homePage" method="get">
        <label class="visually-hidden" for="search">Search products</label>
        <input class="search-input" id="search" name="search" type="search"
          placeholder="Search by item, category, or description" value="${search}" autocomplete="off">
        <#if selectedCategory?has_content>
          <input type="hidden" name="category" value="${selectedCategory}">
        </#if>
        <button class="button" type="submit">Search</button>
      </form>
      <div class="products">
        <#list items as item>
          <article class="product">
            <a class="product-link" href="/productPage?id=${item.id?c}">
              <#if item.imageUrl?? && item.imageUrl?has_content>
                <img class="product-image" src="${item.imageUrl}" alt="${item.name}">
              <#else>
                <img class="product-image" src="/Images/NoImage.jpg" alt="${item.name}">
              </#if>
              <div class="product-info">
                <#if item.category?? && item.category?has_content>
                  <p class="category">${item.category}</p>
                </#if>
                <h3>${item.name}</h3>
                <#if item.price??>
                  <p class="price">$${item.price?string["0.00"]}</p>
                <#else>
                  <p class="price">Price unavailable</p>
                </#if>
                <span class="text-link">View details</span>
              </div>
            </a>
          </article>
        <#else>
          <div class="empty-state">
            <h2>No items found.</h2>
            <p>Try another item name or clear the category filter.</p>
            <a class="button secondary" href="/homePage">Show all products</a>
          </div>
        </#list>
      </div>
    </section>
  </main>
  <footer class="site-footer">© 2026 PrestoPaws. Made for cats. Chosen by people who adore them.</footer>
</body>

</html>
