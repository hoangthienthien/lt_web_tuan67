<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Thêm Category</title>
</head>
<body>
<h2>Thêm Category</h2>

<form action="<%= request.getContextPath() %>/category" method="post" enctype="multipart/form-data">
    <input type="hidden" name="action" value="add">

    <label>Tên:</label>
    <input type="text" name="name" required><br><br>

    <label>Icon:</label>
    <input type="file" name="imageFile" accept="image/*"><br><br>

    <button type="submit">Lưu</button>
</form>

<a href="<%= request.getContextPath() %>/category">Quay lại danh sách</a>
</body>
</html>
