<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Employee Registration</title>
    <link rel="stylesheet" href="${pageContext.request.scheme}://${pageContext.request.serverName}:${pageContext.request.serverPort}${pageContext.request.contextPath}/css/style.css?v=1">
</head>
<body>
    <div class="card">
        <h1>Employee Registration</h1>
        <c:if test="${not empty loggedInUser}">
            <div style="background:#f0f4ff;border:1px solid #c0ccee;border-radius:6px;padding:12px 16px;margin-bottom:18px;font-size:0.95em;">
                <strong>Logged in as:</strong>
                ${loggedInUser.name} &nbsp;|&nbsp;
                <em>${loggedInUser.username}</em> &nbsp;|&nbsp;
                ${loggedInUser.email}
            </div>
        </c:if>
        <form action="${pageContext.request.contextPath}/register" method="post">
            <label for="name">Name</label>
            <input type="text" id="name" name="name" required>

            <label for="email">Email</label>
            <input type="email" id="email" name="email" required>

            <label for="contactNumber">Contact Number</label>
            <input type="tel" id="contactNumber" name="contactNumber" required>

            <label for="position">Position</label>
            <input type="text" id="position" name="position" required>

            <label for="age">Age</label>
            <input type="number" id="age" name="age" min="0" required>

            <label for="address">Address</label>
            <input type="text" id="address" name="address" required>

            <button type="submit">Submit</button>
        </form>
    </div>
</body>
</html>
