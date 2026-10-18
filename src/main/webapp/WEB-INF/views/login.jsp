<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
 <head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Log in | GroupLedger</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
 </head>
<body>
  <header class="app-header">
    <a class="home-brand" href="${pageContext.request.contextPath}/">
      <span class="brand-mark" aria-hidden="true">G</span>
      <span>GroupLedger</span>
    </a>
    <div class="app-header-actions">
      <a class="btn btn-secondary" href="${pageContext.request.contextPath}/">Home</a>
    </div>
  </header>
  <main class="auth-page">
    <section class="auth-card">
      <p class="eyebrow">WELCOME BACK</p>
      <h1>Log in to GroupLedger</h1>
      <p>Continue to your workspace and keep your project moving.</p>
      <c:if test="${not empty error}">
        <p class="auth-error">${error}</p>
      </c:if>
      <form class="auth-form" method="post" action="${pageContext.request.contextPath}/login">
        <label>Email
          <input type="email" name="email" autocomplete="username" required>
        </label>
        <label>Password
          <input type="password" name="password" autocomplete="current-password" required>
        </label>
        <button type="submit">Log in</button>
      </form>
      <p>New student? <a href="${pageContext.request.contextPath}/register">Register</a></p>
      <c:if test="${param.registered == '1'}"><p>Account created. You can log in.</p></c:if>
    </section>
  </main>
</body>
</html>
