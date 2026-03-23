<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>User Signup</title>
    <link rel="stylesheet" href="${pageContext.request.scheme}://${pageContext.request.serverName}:${pageContext.request.serverPort}${pageContext.request.contextPath}/css/style.css?v=1">
</head>
<body>
    <div class="card">
        <h1>User Signup</h1>
        <c:if test="${not empty error}">
            <p style="color: #ff7b7b; margin-bottom: 12px;">${error}</p>
        </c:if>
        <form action="${pageContext.request.contextPath}/signup" method="post">
            <label for="username">Username</label>
            <input type="text" id="username" name="username" value="${enteredUsername}" required>

            <label for="password">Password</label>
            <input type="password" id="password" name="password" required>

            <button type="submit" class="btn btnPrimary">Sign Up</button>
        </form>
        <p style="margin-top: 12px;">
            Already have an account?
            <a href="${pageContext.request.contextPath}/login">Login</a>
        </p>
    </div>
</body>
</html>