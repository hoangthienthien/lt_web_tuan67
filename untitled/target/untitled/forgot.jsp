<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Forgot Password</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container d-flex justify-content-center align-items-center vh-100">
    <div class="card shadow p-4" style="width: 400px;">
        <h3 class="text-center mb-3">Forgot Password</h3>
        <form action="forgot" method="post">
            <div class="mb-3">
                <label class="form-label">Enter your email</label>
                <input type="email" name="email" class="form-control" required>
            </div>
            <button class="btn btn-success w-100">Reset Password</button>
            <a href="login.jsp" class="btn btn-link w-100 mt-2">Back to Login</a>
        </form>
    </div>
</div>
</body>
</html>
