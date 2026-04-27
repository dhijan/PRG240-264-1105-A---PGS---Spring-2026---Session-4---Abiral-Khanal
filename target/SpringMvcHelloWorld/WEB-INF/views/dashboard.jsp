<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Employee Dashboard</title>
    <link rel="stylesheet" href="${pageContext.request.scheme}://${pageContext.request.serverName}:${pageContext.request.serverPort}${pageContext.request.contextPath}/css/style.css?v=1">
    <style>
        .dashboard-container {
            padding: 40px 20px;
            min-height: 100vh;
            background: linear-gradient(135deg, #f5f7fa 0%, #f8fbff 100%);
        }

        .dashboard-header {
            text-align: center;
            margin-bottom: 50px;
        }

        .dashboard-header h1 {
            font-size: clamp(28px, 5vw, 42px);
            color: #111827;
            margin-bottom: 12px;
        }

        .dashboard-header p {
            color: #6b7280;
            font-size: 16px;
        }

        .user-info {
            text-align: center;
            margin-bottom: 30px;
            font-size: 14px;
            color: #6b7280;
        }

        .user-info strong {
            color: #111827;
        }

        .management-cards {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
            gap: 24px;
            max-width: 900px;
            margin: 0 auto;
        }

        .management-card {
            background: #ffffff;
            border: 2px solid #e5e7eb;
            border-radius: 20px;
            padding: 32px;
            text-align: center;
            cursor: pointer;
            transition: all 0.3s ease;
            box-shadow: 0 4px 15px rgba(0, 0, 0, 0.05);
        }

        .management-card:hover {
            transform: translateY(-8px);
            border-color: #d1d5db;
            box-shadow: 0 12px 25px rgba(0, 0, 0, 0.1);
        }

        .management-card a {
            text-decoration: none;
            color: inherit;
            display: flex;
            flex-direction: column;
            align-items: center;
            gap: 16px;
        }

        .card-icon {
            font-size: 48px;
            width: 80px;
            height: 80px;
            display: flex;
            align-items: center;
            justify-content: center;
            background: #f0f4ff;
            border-radius: 16px;
            transition: all 0.3s ease;
        }

        .management-card:hover .card-icon {
            background: #e0e7ff;
            transform: scale(1.1);
        }

        .card-title {
            font-size: 24px;
            font-weight: 700;
            color: #111827;
            margin: 0;
        }

        .card-description {
            font-size: 14px;
            color: #6b7280;
            margin: 0;
        }

        .logout-btn {
            position: absolute;
            top: 20px;
            right: 20px;
            padding: 10px 16px;
            background: #ef4444;
            color: white;
            border: none;
            border-radius: 8px;
            cursor: pointer;
            font-size: 14px;
            transition: background 0.3s ease;
        }

        .logout-btn:hover {
            background: #dc2626;
        }

        @media (max-width: 640px) {
            .dashboard-container {
                padding: 20px 10px;
            }

            .dashboard-header {
                margin-bottom: 30px;
            }

            .management-cards {
                grid-template-columns: 1fr;
                gap: 16px;
            }

            .management-card {
                padding: 24px;
            }

            .card-icon {
                width: 60px;
                height: 60px;
                font-size: 36px;
            }

            .card-title {
                font-size: 20px;
            }
        }
    </style>
</head>
<body>
    <button class="logout-btn" onclick="window.location.href='${pageContext.request.contextPath}/logout'">Logout</button>

    <div class="dashboard-container">
        <div class="dashboard-header">
            <h1>What would you like to manage?</h1>
            <p>Select an option to get started</p>
        </div>

        <div class="user-info">
            Welcome, <strong>${loggedInUser.username}</strong>
        </div>

        <div class="management-cards">
            <!-- Employees Management Card -->
            <div class="management-card">
                <a href="${pageContext.request.contextPath}/dashboard/employees">
                    <div class="card-icon">👥</div>
                    <h2 class="card-title">Employees</h2>
                    <p class="card-description">View, add, edit and manage employee records.</p>
                </a>
            </div>

            <!-- Products Management Card -->
            <div class="management-card">
                <a href="${pageContext.request.contextPath}/dashboard/products">
                    <div class="card-icon">🧴</div>
                    <h2 class="card-title">Products</h2>
                    <p class="card-description">Add, view and manage perfume products.</p>
                </a>
            </div>
        </div>
    </div>
</body>
</html>
