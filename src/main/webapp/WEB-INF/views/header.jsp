<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>GroupLedger</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
  <div class="topbar">
    <b>GroupLedger</b>
    <span>${sessionScope.userName} (${sessionScope.role})
      <a href="${pageContext.request.contextPath}/logout">Log out</a>
    </span>
  </div>
</body>
</html>