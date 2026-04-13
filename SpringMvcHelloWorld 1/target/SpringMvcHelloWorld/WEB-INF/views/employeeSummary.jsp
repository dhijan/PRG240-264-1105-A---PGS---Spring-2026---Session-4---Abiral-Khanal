<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Registration Summary</title>
    <link rel="stylesheet" href="${pageContext.request.scheme}://${pageContext.request.serverName}:${pageContext.request.serverPort}${pageContext.request.contextPath}/css/style.css?v=1">
</head>
<body>
    <div class="card">
        <h1>Registration Summary</h1>
        <c:if test="${not empty loggedInUser}">
            <div style="background:#f0f4ff;border:1px solid #c0ccee;border-radius:6px;padding:12px 16px;margin-bottom:18px;font-size:0.95em;">
                <strong>Registered by:</strong>
                ${loggedInUser.name} &nbsp;|&nbsp;
                <em>${loggedInUser.username}</em> &nbsp;|&nbsp;
                ${loggedInUser.email}
            </div>
        </c:if>
        <table>
            <tr>
                <th>Name</th>
                <td>${employee.name}</td>
            </tr>
            <tr>
                <th>Email</th>
                <td>${employee.email}</td>
            </tr>
            <tr>
                <th>Contact Number</th>
                <td>${employee.contactNumber}</td>
            </tr>
            <tr>
                <th>Position</th>
                <td>${employee.position}</td>
            </tr>
            <tr>
                <th>Age</th>
                <td>${employee.age}</td>
            </tr>
            <tr>
                <th>Address</th>
                <td>${employee.address}</td>
            </tr>
        </table>
        <a class="back-link" href="${pageContext.request.contextPath}/register">Register Another Employee</a>
        <a class="back-link" href="${pageContext.request.contextPath}/login" style="margin-left:12px;">Back to Login</a>
    </div>
</body>
</html>
