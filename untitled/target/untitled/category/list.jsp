<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Danh sách Category</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-5">
    <h2 class="mb-4">Danh sách Category</h2>
    <a href="<%= request.getContextPath() %>/category?action=add" class="btn btn-success mb-3">Thêm Category</a>

    <div class="row">
        <c:forEach var="c" items="${categories}">
            <div class="col-md-4 mb-4">
                <div class="card shadow-sm h-100">
                    <c:if test="${not empty c.icon}">
                        <img src="${pageContext.request.contextPath}${c.icon}" class="card-img-top"
                             style="height:200px; object-fit:cover;">
                    </c:if>
                    <div class="card-body">
                        <h5 class="card-title">${c.name}</h5>
                        <p class="card-text">Người tạo: ${c.user.username}</p>
                        <a href="category?action=view&id=${c.id}" class="btn btn-primary btn-sm">Xem</a>
                        <c:if test="${sessionScope.user.roleId == 3 || sessionScope.user.id == c.user.id}">
                            <a href="category?action=edit&id=${c.id}" class="btn btn-warning btn-sm">Sửa</a>
                            <a href="category?action=delete&id=${c.id}" class="btn btn-danger btn-sm"
                               onclick="return confirm('Bạn có chắc muốn xóa?')">Xóa</a>
                        </c:if>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
</div>
</body>
</html>
