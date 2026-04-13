<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login Success</title>
    <link rel="stylesheet" href="${pageContext.request.scheme}://${pageContext.request.serverName}:${pageContext.request.serverPort}${pageContext.request.contextPath}/css/style.css?v=1">
</head>
<body>
    <div class="card">
        <h1>Login Successful</h1>
        <table>
            <tr>
                <th>Welcome</th>
                <td>${user.username}</td>
            </tr>
        </table>
        <a class="back-link" href="${pageContext.request.contextPath}/">Back to Home</a>
    </div>
</body>
</html>
