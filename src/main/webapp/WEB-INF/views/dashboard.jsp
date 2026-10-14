<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Dashboard | GroupLedger</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
  <div class="topbar"><b>GroupLedger</b></div>
  <div class="container">
  <div class="card">
  <h2>Welcome, ${sessionScope.userName}</h2>
  <p>Your role: ${sessionScope.role}</p>
  <p>Email, ${sessionScope.user.email}!</p>
  <a class="btn" href="${pageContext.request.contextPath}/logout">Log out</a>
  </div>
  </div>
</body>
</html>