<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Product Management</title>
    <link rel="stylesheet" href="${pageContext.request.scheme}://${pageContext.request.serverName}:${pageContext.request.serverPort}${pageContext.request.contextPath}/css/style.css?v=1">
    <style>
        .products-container {
            padding: 30px 20px;
            min-height: 100vh;
            background: linear-gradient(135deg, #f5f7fa 0%, #f8fbff 100%);
        }

        .products-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 30px;
            gap: 20px;
            flex-wrap: wrap;
        }

        .products-header h1 {
            font-size: 32px;
            color: #111827;
            margin: 0;
        }

        .header-actions {
            display: flex;
            gap: 12px;
        }

        .back-btn, .logout-btn {
            padding: 10px 16px;
            border: none;
            border-radius: 8px;
            cursor: pointer;
            font-size: 14px;
            font-weight: 500;
            transition: all 0.3s ease;
        }

        .back-btn {
            background: #e5e7eb;
            color: #111827;
        }

        .back-btn:hover {
            background: #d1d5db;
        }

        .logout-btn {
            background: #ef4444;
            color: white;
        }

        .logout-btn:hover {
            background: #dc2626;
        }

        .content {
            max-width: 1200px;
            margin: 0 auto;
            display: grid;
            grid-template-columns: 1fr 2fr;
            gap: 24px;
        }

        /* Form Section */
        .form-section {
            background: #ffffff;
            border: 1px solid #e5e7eb;
            border-radius: 20px;
            padding: 28px;
            box-shadow: 0 4px 15px rgba(0, 0, 0, 0.05);
            height: fit-content;
            position: sticky;
            top: 20px;
        }

        .form-section h2 {
            font-size: 20px;
            color: #111827;
            margin-bottom: 20px;
            margin-top: 0;
        }

        .form-group {
            margin-bottom: 16px;
        }

        .form-group label {
            display: block;
            font-weight: 600;
            color: #374151;
            margin-bottom: 6px;
            font-size: 14px;
        }

        .form-group input,
        .form-group textarea {
            width: 100%;
            padding: 10px 12px;
            border: 1px solid #d1d5db;
            border-radius: 8px;
            font-size: 14px;
            font-family: inherit;
            transition: border-color 0.3s ease;
        }

        .form-group input:focus,
        .form-group textarea:focus {
            outline: none;
            border-color: #3b82f6;
            box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.1);
        }

        .form-group textarea {
            resize: vertical;
            min-height: 80px;
        }

        .submit-btn {
            width: 100%;
            padding: 12px;
            background: #111827;
            color: white;
            border: none;
            border-radius: 8px;
            font-weight: 600;
            font-size: 14px;
            cursor: pointer;
            transition: background 0.3s ease;
        }

        .submit-btn:hover {
            background: #0f172a;
        }

        /* Products List Section */
        .products-list-section {
            background: #ffffff;
            border: 1px solid #e5e7eb;
            border-radius: 20px;
            padding: 28px;
            box-shadow: 0 4px 15px rgba(0, 0, 0, 0.05);
        }

        .products-list-section h2 {
            font-size: 20px;
            color: #111827;
            margin-bottom: 20px;
            margin-top: 0;
        }

        .products-grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
            gap: 16px;
        }

        .product-card {
            background: #f8fafc;
            border: 1px solid #e5e7eb;
            border-radius: 12px;
            overflow: hidden;
            transition: all 0.3s ease;
        }

        .product-card:hover {
            transform: translateY(-4px);
            box-shadow: 0 8px 20px rgba(0, 0, 0, 0.1);
        }

        .product-image {
            width: 100%;
            height: 150px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            display: flex;
            align-items: center;
            justify-content: center;
            color: white;
            font-size: 48px;
            overflow: hidden;
        }

        .product-image img {
            width: 100%;
            height: 100%;
            object-fit: cover;
            border-radius: 0;
        }

        .product-info {
            padding: 16px;
        }

        .product-name {
            font-weight: 700;
            color: #111827;
            margin: 0 0 6px 0;
            font-size: 16px;
            white-space: nowrap;
            overflow: hidden;
            text-overflow: ellipsis;
        }

        .product-tagline {
            font-size: 12px;
            color: #6b7280;
            margin: 0 0 6px 0;
            white-space: nowrap;
            overflow: hidden;
            text-overflow: ellipsis;
        }

        .product-price {
            font-weight: 700;
            color: #111827;
            font-size: 18px;
            margin: 0 0 10px 0;
        }

        .product-description {
            font-size: 13px;
            color: #6b7280;
            margin: 0 0 12px 0;
            display: -webkit-box;
            -webkit-line-clamp: 2;
            -webkit-box-orient: vertical;
            overflow: hidden;
        }

        .delete-btn {
            width: 100%;
            padding: 8px;
            background: #fee2e2;
            color: #dc2626;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            font-weight: 600;
            font-size: 13px;
            transition: all 0.3s ease;
        }

        .delete-btn:hover {
            background: #fecaca;
            color: #b91c1c;
        }

        .empty-state {
            text-align: center;
            padding: 40px 20px;
            color: #6b7280;
        }

        .empty-state p {
            margin: 0;
            font-size: 16px;
        }

        .success-message {
            background: #dcfce7;
            color: #166534;
            padding: 12px 16px;
            border-radius: 8px;
            margin-bottom: 20px;
            border-left: 4px solid #16a34a;
        }

        .error-message {
            background: #fee2e2;
            color: #991b1b;
            padding: 12px 16px;
            border-radius: 8px;
            margin-bottom: 20px;
            border-left: 4px solid #dc2626;
        }

        @media (max-width: 1024px) {
            .content {
                grid-template-columns: 1fr;
            }

            .form-section {
                position: static;
            }
        }

        @media (max-width: 640px) {
            .products-container {
                padding: 16px 12px;
            }

            .products-header {
                flex-direction: column;
                align-items: flex-start;
            }

            .products-header h1 {
                font-size: 24px;
            }

            .header-actions {
                width: 100%;
                flex-direction: column;
            }

            .back-btn, .logout-btn {
                width: 100%;
            }

            .form-section, .products-list-section {
                padding: 20px;
            }

            .products-grid {
                grid-template-columns: repeat(auto-fill, minmax(150px, 1fr));
                gap: 12px;
            }

            .product-image {
                height: 120px;
                font-size: 36px;
            }

            .product-info {
                padding: 12px;
            }

            .product-name {
                font-size: 14px;
            }

            .product-price {
                font-size: 16px;
            }
        }
    </style>
</head>
<body>
    <div class="products-container">
        <div class="products-header">
            <h1>🧴 Product Management</h1>
            <div class="header-actions">
                <button class="back-btn" onclick="window.location.href='${pageContext.request.contextPath}/dashboard'">← Back to Dashboard</button>
                <button class="logout-btn" onclick="window.location.href='${pageContext.request.contextPath}/logout'">Logout</button>
            </div>
        </div>

        <c:if test="${not empty param.success}">
            <div class="success-message">
                ✓ Product added successfully!
            </div>
        </c:if>

        <c:if test="${not empty error}">
            <div class="error-message">
                ✗ ${error}
            </div>
        </c:if>

        <div class="content">
            <!-- Add New Product Form -->
            <div class="form-section">
                <h2>Add New Product</h2>
                <form action="${pageContext.request.contextPath}/dashboard/products/add" method="post">
                    <div class="form-group">
                        <label for="productName">Product Name *</label>
                        <input 
                            type="text" 
                            id="productName" 
                            name="productName" 
                            placeholder="e.g., Lavender Bliss" 
                            required
                        >
                    </div>

                    <div class="form-group">
                        <label for="tagline">Title / Tagline *</label>
                        <input 
                            type="text" 
                            id="tagline" 
                            name="tagline" 
                            placeholder="e.g., Fresh & Calming" 
                            required
                        >
                    </div>

                    <div class="form-group">
                        <label for="price">Price (₹) *</label>
                        <input 
                            type="number" 
                            id="price" 
                            name="price" 
                            placeholder="e.g., 1500" 
                            min="1" 
                            required
                        >
                    </div>

                    <div class="form-group">
                        <label for="imageUrl">Product Image URL</label>
                        <input 
                            type="url" 
                            id="imageUrl" 
                            name="imageUrl" 
                            placeholder="https://example.com/image.jpg" 
                        >
                    </div>

                    <div class="form-group">
                        <label for="notes">Notes / Description</label>
                        <textarea 
                            id="notes" 
                            name="notes" 
                            placeholder="Describe the product features, ingredients, usage instructions..."
                        ></textarea>
                    </div>

                    <button type="submit" class="submit-btn">+ Add Product</button>
                </form>
            </div>

            <!-- Products List -->
            <div class="products-list-section">
                <h2>Product List (<span id="productCount">${products.size()}</span>)</h2>
                
                <c:if test="${empty products}">
                    <div class="empty-state">
                        <p>No products added yet.</p>
                        <p>Add your first product using the form on the left!</p>
                    </div>
                </c:if>

                <c:if test="${not empty products}">
                    <div class="products-grid">
                        <c:forEach var="product" items="${products}">
                            <div class="product-card">
                                <div class="product-image">
                                    <c:if test="${not empty product.imageUrl}">
                                        <img src="${product.imageUrl}" alt="${product.name}" onerror="this.parentElement.innerHTML='🧴'">
                                    </c:if>
                                    <c:if test="${empty product.imageUrl}">
                                        🧴
                                    </c:if>
                                </div>
                                <div class="product-info">
                                    <h3 class="product-name">${product.name}</h3>
                                    <p class="product-tagline">${product.tagline}</p>
                                    <p class="product-price">₹${product.price}</p>
                                    <p class="product-description">${product.notes}</p>
                                    <a href="${pageContext.request.contextPath}/dashboard/products/delete/${product.id}" 
                                       class="delete-btn" 
                                       onclick="return confirm('Are you sure you want to delete this product?');">
                                        🗑️ Delete
                                    </a>
                                </div>
                            </div>
                        </c:forEach>
                    </div>
                </c:if>
            </div>
        </div>
    </div>

    <script>
        // Update product count dynamically if needed
        function updateProductCount() {
            const cards = document.querySelectorAll('.product-card');
            document.getElementById('productCount').textContent = cards.length;
        }

        // Initialize on page load
        document.addEventListener('DOMContentLoaded', updateProductCount);
    </script>
</body>
</html>
