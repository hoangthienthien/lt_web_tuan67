<%@ page contentType="text/html;charset=UTF-8" %>
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container-fluid">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/">🚀 My Website</a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav ms-auto">
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/category">Category</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/admin/home.jsp">Admin</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/manager/home.jsp">Manager</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/user/home.jsp">User</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/logout">Logout</a></li>
            </ul>
        </div>
    </div>
</nav>
