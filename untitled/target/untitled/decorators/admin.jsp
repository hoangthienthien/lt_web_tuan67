<%@ taglib prefix="decorator" uri="http://www.opensymphony.com/sitemesh/decorator" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title><decorator:title default="Admin Panel"/></title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<jsp:include page="/commons/header.jsp"/>

<div class="container-fluid">
    <div class="row">
        <div class="col-3 bg-light p-3">
            <jsp:include page="/commons/sidebar.jsp"/>
        </div>
        <div class="col-9 p-4">
            <decorator:body/>
        </div>
    </div>
</div>

<jsp:include page="/commons/footer.jsp"/>
</body>
</html>
