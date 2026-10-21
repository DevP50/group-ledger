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
  <header class="app-header">
    <a class="home-brand" href="${pageContext.request.contextPath}/">
      <span class="brand-mark" aria-hidden="true">G</span>
      <span>GroupLedger</span>
    </a>
    <%@ include file="/WEB-INF/views/app-navigation.jspf" %>
    <div class="app-header-actions">
      <a class="btn btn-secondary" href="${pageContext.request.contextPath}/logout">Log out</a>
    </div>
  </header>
  <main class="app-main">
    <p class="eyebrow">YOUR WORKSPACE</p>
    <h1 class="app-page-heading">Welcome, ${sessionScope.userName}</h1>
    <p class="app-page-intro">Here’s your account overview.</p>
    <section class="app-section">
      <p><strong>Role</strong><br>${sessionScope.role}</p>
      <p><strong>Email</strong><br>${sessionScope.user.email}</p>
    </section>
  </main>
</body>
</html>