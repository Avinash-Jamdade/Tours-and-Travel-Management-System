<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Login - Tours</title>
</head>
<body>
<h2>Login</h2>
<c:if test="${not empty error}">
    <div style="color:red">${error}</div>
</c:if>
<form action="${pageContext.request.contextPath}/login" method="post">
    <label>Username: <input type="text" name="username" required/></label><br/>
    <label>Password: <input type="password" name="password" required/></label><br/>
    <button type="submit">Login</button>
</form>
</body>
</html>
