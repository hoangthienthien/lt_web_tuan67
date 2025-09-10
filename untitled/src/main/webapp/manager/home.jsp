<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="model.User" %>
<%
    User user = (User) session.getAttribute("user");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Trang Admin</title>
</head>
<body>
<h2>Xin chào <%= user != null ? user.getUsername() : "" %> (Admin)</h2>
<a href="<%= request.getContextPath() %>/category">Quản lý tất cả Category</a>
</body>
</html>
