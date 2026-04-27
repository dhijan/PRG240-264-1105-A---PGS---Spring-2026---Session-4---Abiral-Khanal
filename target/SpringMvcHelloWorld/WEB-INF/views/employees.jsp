<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Employee Management</title>
    <link rel="stylesheet" href="${pageContext.request.scheme}://${pageContext.request.serverName}:${pageContext.request.serverPort}${pageContext.request.contextPath}/css/style.css?v=1">
    <style>
        .employees-container {
            padding: 30px 20px;
            min-height: 100vh;
            background: linear-gradient(135deg, #f5f7fa 0%, #f8fbff 100%);
        }

        .employees-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 30px;
            gap: 20px;
            flex-wrap: wrap;
        }

        .employees-header h1 {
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
        }

        .section {
            background: #ffffff;
            border: 1px solid #e5e7eb;
            border-radius: 20px;
            padding: 28px;
            box-shadow: 0 4px 15px rgba(0, 0, 0, 0.05);
            margin-bottom: 24px;
        }

        .section h2 {
            font-size: 20px;
            color: #111827;
            margin-top: 0;
            margin-bottom: 20px;
        }

        .info-card {
            background: #f0f4ff;
            border-left: 4px solid #3b82f6;
            padding: 16px;
            border-radius: 8px;
            margin-bottom: 20px;
        }

        .info-card p {
            margin: 0;
            color: #1e40af;
            font-size: 14px;
        }

        .form-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 16px;
            margin-bottom: 20px;
        }

        .form-group {
            display: flex;
            flex-direction: column;
        }

        .form-group label {
            font-weight: 600;
            color: #374151;
            margin-bottom: 6px;
            font-size: 14px;
        }

        .form-group input,
        .form-group select,
        .form-group textarea {
            padding: 10px 12px;
            border: 1px solid #d1d5db;
            border-radius: 8px;
            font-size: 14px;
            font-family: inherit;
            transition: border-color 0.3s ease;
        }

        .form-group input:focus,
        .form-group select:focus,
        .form-group textarea:focus {
            outline: none;
            border-color: #3b82f6;
            box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.1);
        }

        .submit-btn {
            padding: 12px 24px;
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

        .employees-table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 16px;
        }

        .employees-table thead {
            background: #f9fafb;
        }

        .employees-table th {
            padding: 12px;
            text-align: left;
            font-weight: 600;
            color: #374151;
            font-size: 13px;
            border-bottom: 1px solid #e5e7eb;
        }

        .employees-table td {
            padding: 12px;
            border-bottom: 1px solid #e5e7eb;
            font-size: 14px;
            color: #6b7280;
        }

        .employees-table tr:hover {
            background: #f9fafb;
        }

        .employees-table tbody tr:last-child td {
            border-bottom: none;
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

        .feature-coming {
            background: #fef3c7;
            border-left: 4px solid #f59e0b;
            padding: 16px;
            border-radius: 8px;
            color: #92400e;
        }

        .feature-coming strong {
            color: #78350f;
        }

        @media (max-width: 640px) {
            .employees-container {
                padding: 16px 12px;
            }

            .employees-header {
                flex-direction: column;
                align-items: flex-start;
            }

            .employees-header h1 {
                font-size: 24px;
            }

            .header-actions {
                width: 100%;
                flex-direction: column;
            }

            .back-btn, .logout-btn {
                width: 100%;
            }

            .section {
                padding: 20px;
            }

            .form-grid {
                grid-template-columns: 1fr;
            }

            .employees-table {
                font-size: 12px;
            }

            .employees-table th,
            .employees-table td {
                padding: 8px;
            }
        }
    </style>
</head>
<body>
    <div class="employees-container">
        <div class="employees-header">
            <h1>👥 Employee Management</h1>
            <div class="header-actions">
                <button class="back-btn" onclick="window.location.href='${pageContext.request.contextPath}/dashboard'">← Back to Dashboard</button>
                <button class="logout-btn" onclick="window.location.href='${pageContext.request.contextPath}/logout'">Logout</button>
            </div>
        </div>

        <div class="content">
            <!-- Add New Employee Section -->
            <div class="section">
                <h2>➕ Add New Employee</h2>
                <form action="${pageContext.request.contextPath}/register" method="post">
                    <div class="form-grid">
                        <div class="form-group">
                            <label for="name">Full Name *</label>
                            <input 
                                type="text" 
                                id="name" 
                                name="name" 
                                placeholder="e.g., John Doe" 
                                required
                            >
                        </div>

                        <div class="form-group">
                            <label for="email">Email Address *</label>
                            <input 
                                type="email" 
                                id="email" 
                                name="email" 
                                placeholder="e.g., john@example.com" 
                                required
                            >
                        </div>

                        <div class="form-group">
                            <label for="contactNumber">Contact Number *</label>
                            <input 
                                type="tel" 
                                id="contactNumber" 
                                name="contactNumber" 
                                placeholder="e.g., +1234567890" 
                                required
                            >
                        </div>

                        <div class="form-group">
                            <label for="position">Position *</label>
                            <select id="position" name="position" required>
                                <option value="">Select Position</option>
                                <option value="Manager">Manager</option>
                                <option value="Sales Executive">Sales Executive</option>
                                <option value="Product Specialist">Product Specialist</option>
                                <option value="Customer Support">Customer Support</option>
                                <option value="Inventory Manager">Inventory Manager</option>
                                <option value="Marketing Executive">Marketing Executive</option>
                                <option value="Other">Other</option>
                            </select>
                        </div>

                        <div class="form-group">
                            <label for="age">Age</label>
                            <input 
                                type="number" 
                                id="age" 
                                name="age" 
                                placeholder="e.g., 28" 
                                min="18" 
                                max="70"
                            >
                        </div>

                        <div class="form-group">
                            <label for="address">Address</label>
                            <input 
                                type="text" 
                                id="address" 
                                name="address" 
                                placeholder="e.g., 123 Main St, City, Country"
                            >
                        </div>
                    </div>

                    <button type="submit" class="submit-btn">+ Add Employee</button>
                </form>
            </div>

            <!-- Employee List Section -->
            <div class="section">
                <h2>📋 Employee Records</h2>
                <div class="feature-coming">
                    <strong>📌 Note:</strong> Employee records are managed through the employee registration form above. 
                    The complete employee list view with filtering and editing capabilities is coming soon!
                </div>
            </div>

            <!-- Current Employee Info -->
            <div class="section">
                <h2>ℹ️ Logged In Employee</h2>
                <div class="info-card">
                    <p><strong>You are logged in as:</strong> ${loggedInUser.username}</p>
                </div>
                <p style="color: #6b7280; font-size: 14px; margin: 0;">
                    Manage this employee and add new team members using the forms above.
                </p>
            </div>
        </div>
    </div>
</body>
</html>
