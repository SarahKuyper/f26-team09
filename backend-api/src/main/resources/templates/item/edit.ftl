<!DOCTYPE html>
<html>
<head>
    <title>Edit Item - PrestoPaws</title>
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
        <h2>Edit Item</h2>

        <!-- Note the action URL now includes the itemId -->
        <form action="/providers/${providerId}/items/${itemId}/edit" method="post">

            <div>
                <label>Name:</label><br>
                <input type="text" name="name" value="${item.name!}" />
                <#if errors?? && errors.hasFieldErrors("name")>
                    <p style="color: red;">${errors.getFieldError("name").defaultMessage}</p>
                </#if>
            </div>

            <div>
                <label>Description:</label><br>
                <textarea name="description">${item.description!}</textarea>
            </div>

            <div>
                <label>Price:</label><br>
                <input type="number" step="0.01" name="price" value="${(item.price!)?c}" />
                <#if errors?? && errors.hasFieldErrors("price")>
                    <p style="color: red;">${errors.getFieldError("price").defaultMessage}</p>
                </#if>
            </div>

            <div>
                <label>Stock quantity:</label><br>
                <input type="number" name="stockQuantity" value="${(item.stockQuantity!)?c}" />
            </div>

            <div>
                <label>Category:</label><br>
                <select name="category">
                    <option value="Food and Treats" <#if item.category! == "Food and Treats">selected</#if>>Food and Treats</option>
                    <option value="Health and Hygiene" <#if item.category! == "Health and Hygiene">selected</#if>>Health and Hygiene</option>
                    <option value="Toys and Enrichment" <#if item.category! == "Toys and Enrichment">selected</#if>>Toys and Enrichment</option>
                    <option value="Feeding and Watering" <#if item.category! == "Feeding and Watering">selected</#if>>Feeding and Watering</option>
                </select>
            </div>

            <div>
                <label>Image URL:</label><br>
                <input type="text" name="imageUrl" value="${item.imageUrl!}" placeholder="e.g. /Images/item1.webp" />
            </div>

            <div>
                <label>
                    <input type="checkbox" name="isAvailable" value="true"
                           <#if item.isAvailable!false>checked</#if> />
                    Available
                </label>
            </div>

            <button type="submit" class="button">Save Changes</button>
        </form>

        <p style="margin-top: 20px;"><a href="/providers/${providerId}/items">Cancel</a></p>
    
    <hr>
    <h3>Reviews for this Item</h3>
    
    <!-- Use the 'reviews' attribute passed from the controller -->
    <#if reviews?size == 0>
        <p>No reviews yet.</p>
    <#else>
        <#list reviews as review>
            <div id="review-${review.id}" style="border-bottom: 1px solid #ccc; padding: 15px 0;">
                <p><strong>${review.rating} Stars</strong> by ${review.buyer.name}</p>
                <p>${review.comment}</p>
                
                <!-- Show the reply if it exists -->
                <#if review.providerReply?? && review.providerReply?has_content>
                    <div style="margin-left: 20px; background-color: #f9f9f9; padding: 10px; border-left: 4px solid #007bff;">
                        <strong>Provider Reply:</strong> ${review.providerReply}
                    </div>
                </#if>

                <!-- Show the reply form if no reply exists yet -->
                <#if !review.providerReply?? || !review.providerReply?has_content>
                    <!-- The action URL now matches the new @PostMapping path -->
                    <form action="/providers/${providerId}/items/${itemId}/reviews/${review.id}/reply" method="post" style="margin-top: 10px;">
                        <textarea name="replyText" placeholder="Write a reply..." required style="width: 100%; height: 60px;"></textarea>
                        <button type="submit">Publish Reply</button>
                    </form>
                </#if>
            </div>
        </#list>
    </#if>
    
    </main>

    <footer>
        &copy; 2026 PrestoPaws
    </footer>
</body>
</html>