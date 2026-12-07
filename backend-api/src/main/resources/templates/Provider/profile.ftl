        <!-- Dashboard Cards -->
        <div class="card-row">
            <!-- ... (Keep your Manage Inventory, Publish Item, Recent Reviews cards here) ... -->
        </div>

        <hr>
        <h2>Customer Statistics</h2>
        <table border="1" style="width: 100%; text-align: left; margin-bottom: 2rem;">
            <thead>
                <tr>
                    <th>Product Name</th>
                    <th>Units Sold</th>
                </tr>
            </thead>
            <tbody>
                <#if salesStats?size == 0>
                    <tr><td colspan="2">No sales yet.</td></tr>
                <#else>
                    <#list salesStats as stat>
                        <tr>
                            <td>${stat[0]}</td>
                            <td>${stat[1]}</td>
                        </tr>
                    </#list>
                </#if>
            </tbody>
        </table>

        <hr>
        <h2>Recent Reviews</h2>
        <#if recentReviews?size == 0>
            <p>No reviews yet.</p>
        <#else>
            <#list recentReviews as review>
                <div style="border: 1px solid #ccc; padding: 10px; margin-bottom: 10px;">
                    <p><strong>${review.rating} Stars</strong> for ${review.item.name}</p>
                    <p>${review.comment}</p>
                    
                    <!-- Link to Story 4 (Send to the item page) -->
                    <a href="/items/${review.item.id}#review-${review.id}">Reply to this review</a>
                </div>
            </#list>
        </#if>

        <!-- Profile Actions -->
        <div style="margin-top: 3rem; padding-top: 1.5rem; border-top: 1px solid var(--line);">
            <!-- Keep your edit/delete buttons here -->
        </div>