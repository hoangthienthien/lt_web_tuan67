<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Sửa Category</title>
</head>
<body>
<h2>Sửa Category</h2>

<form action="<%= request.getContextPath() %>/category" method="post" enctype="multipart/form-data">
    <input type="hidden" name="action" value="update">
    <input type="hidden" name="id" value="${category.id}">

    <label>Tên:</label>
    <input type="text" name="name" value="${category.name}" required><br><br>

    <label>Icon:</label>
    <input type="file" name="imageFile" accept="image/*"><br><br>

    <c:if test="${not empty category.icon}">
        <p>Ảnh hiện tại:</p>
        <img src="${pageContext.request.contextPath}${category.icon}" alt="Icon"
             style="width:100px;height:100px;margin-bottom:10px;">
    </c:if>

    <button type="submit">Cập nhật</button>
</form>

<a href="<%= request.getContextPath() %>/category">Quay lại danh sách</a>
</body>
</html>
