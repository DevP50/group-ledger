<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Database check | GroupLedger</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
  <header class="app-header">
    <a class="home-brand" href="${pageContext.request.contextPath}/">
      <span class="brand-mark" aria-hidden="true">G</span>
      <span>GroupLedger</span>
    </a>
    <%@ include file="/WEB-INF/views/app-navigation.jspf" %>
  </header>
  <main class="app-main">
    <p class="eyebrow">SYSTEM CHECK</p>
    <h1 class="app-page-heading">Database connection</h1>
    <section class="app-section">
      <p>Users in database: <strong>${count}</strong></p>
    </section>
  </main>
</body>
</html>