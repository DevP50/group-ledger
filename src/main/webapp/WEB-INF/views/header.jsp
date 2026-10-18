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
  <header class="app-header">
    <a class="home-brand" href="${pageContext.request.contextPath}/">
      <span class="brand-mark" aria-hidden="true">G</span>
      <span>GroupLedger</span>
    </a>
    <p class="app-header-title">${sessionScope.userName} · ${sessionScope.role}</p>
    <div class="app-header-actions">
      <a class="btn btn-secondary" href="${pageContext.request.contextPath}/logout">Log out</a>
    </div>
  </header>
</body>
</html>