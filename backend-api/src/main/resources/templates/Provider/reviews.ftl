<!DOCTYPE html>
<html>
<head>
    <title>Recent Reviews - PrestoPaws</title>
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
        <!-- Top Navigation -->
        <div style="margin-bottom: 2rem;">
            <a href="/providers/${provider.id}" class="button" style="width: auto; display: inline-block;">&larr; Back to Profile</a>
        </div>

        <h2>Recent Reviews for ${provider.name}</h2>

        <#if recentReviews?size == 0>
            <div class="card" style="padding: 2rem; text-align: center;">
                <p>No reviews yet.</p>
            </div>
        <#else>
            <!-- Container for all reviews -->
            <div style="display: flex; flex-direction: column; gap: 1.5rem; margin-top: 2rem;">
                <#list recentReviews as review>
                    <!-- Individual Review Card -->
                    <div class="card" style="padding: 1.5rem; border-left: 4px solid var(--line); text-align: left;">
                        
                        <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 1rem;">
                            <h3 style="margin: 0;">${review.item.name}</h3>
                            <span style="font-weight: bold; color: #e67d63;">${review.rating} Stars</span>
                        </div>
                        
                        <p style="font-style: italic; color: #555; margin-bottom: 1.5rem;">"${review.comment}"</p>
                        
                        <#if review.providerReply?has_content>
                            <!-- Provider Reply Box -->
                            <div style="margin-left: 1rem; background-color: #f9f9f9; padding: 1rem; border-left: 3px solid #007bff; border-radius: 4px; margin-bottom: 1.5rem;">
                                <strong style="color: #007bff;">Your Reply:</strong> 
                                <p style="margin-top: 0.5rem; margin-bottom: 0;">${review.providerReply}</p>
                            </div>
                        </#if>

                        <!-- Reply Button -->
                        <div style="margin-top: auto; text-align: right;">
                            <a href="/providers/${provider.id}/items/${review.item.id}/edit#review-${review.id}" class="button" style="width: auto; display: inline-block;">
                                <#if review.providerReply?has_content>Edit Reply<#else>Reply to Review</#if>
                            </a>
                        </div>

                    </div>
                </#list>
            </div>
        </#if>
    </main>

    <footer style="margin-top: 4rem;">
        &copy; 2026 PrestoPaws
    </footer>
</body>
</html>