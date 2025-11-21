<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="jakarta.servlet.http.HttpSession" %>
<%
    HttpSession s = request.getSession(false);
    String username = (s != null) ? (String) s.getAttribute("username") : "Guest";
%>
<html><body>
<h2>Admin Dashboard</h2>
<p>Welcome, <b><%= username %></b></p>
<p><a href="${pageContext.request.contextPath}/logout">Logout</a></p>
<!-- Add admin links: manage packages, bookings, users -->
</body></html>
