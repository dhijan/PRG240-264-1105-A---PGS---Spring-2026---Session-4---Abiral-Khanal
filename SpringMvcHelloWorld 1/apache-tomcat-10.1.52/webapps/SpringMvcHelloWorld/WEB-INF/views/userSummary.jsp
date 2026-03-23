<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>User Summary</title>
    <link rel="stylesheet" href="${pageContext.request.scheme}://${pageContext.request.serverName}:${pageContext.request.serverPort}${pageContext.request.contextPath}/css/style.css?v=1">
</head>
<body>
    <div class="card">
        <h1>User Summary</h1>
        <table>
            <tr>
                <th>Username</th>
                <td>${user.username}</td>
            </tr>
            <tr>
                <th>Password</th>
                <td>******</td>
            </tr>
        </table>
        <a class="back-link" href="${pageContext.request.contextPath}/signup">Sign Up Another User</a>
        <a class="back-link" href="${pageContext.request.contextPath}/login">Login with this account</a>
    </div>
</body>
</html>