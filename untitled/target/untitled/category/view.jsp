<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Chi tiết Category</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-5">
    <h2 class="mb-4">Chi tiết Category</h2>

    <div class="card shadow-sm p-4">
        <c:if test="${not empty category.icon}">
            <img src="${pageContext.request.contextPath}${category.icon}" class="img-fluid mb-3"
                 style="max-height:300px; object-fit:cover;">
        </c:if>
        <p><strong>ID:</strong> ${category.id}</p>
        <p><strong>Tên:</strong> ${category.name}</p>
        <p><strong>Người tạo:</strong> ${category.user.username}</p>
    </div>

    <a href="${pageContext.request.contextPath}/category?action=list" class="btn btn-secondary mt-3">Quay lại danh sách</a>
</div>
</body>
</html>
