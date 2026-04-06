<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>User Login</title>
    <link rel="stylesheet" href="${pageContext.request.scheme}://${pageContext.request.serverName}:${pageContext.request.serverPort}${pageContext.request.contextPath}/css/style.css?v=1">
</head>
<body>
    <div class="card">
        <h1>User Login</h1>
        <c:if test="${not empty error}">
            <p style="color: #ff7b7b; margin-bottom: 12px;">${error}</p>
        </c:if>
        <p style="color:#aaa;font-size:0.85em;margin-bottom:14px;">Default account: <strong style="color:#ccc;">user</strong> / <strong style="color:#ccc;">user123</strong></p>
        <form action="${pageContext.request.contextPath}/login" method="post">
            <label for="username">Username</label>
            <input type="text" id="username" name="username" value="${enteredUsername}" required>

            <label for="password">Password</label>
            <input type="password" id="password" name="password" required>

            <button type="submit" class="btn btnPrimary">Login</button>
        </form>

        <p style="margin-top: 12px;">
            No account?
            <a href="${pageContext.request.contextPath}/signup">Sign up</a>
        </p>
    </div>
</body>
</html>
