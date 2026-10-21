<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html lang="en"><head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Setup | GroupLedger</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head><body>
<%@ include file="/WEB-INF/views/header.jsp" %>
<main class="auth-page">
  <section class="auth-card">
    <p class="eyebrow">INITIAL SETUP</p>
    <h1>Create the first administrator</h1>
    <p>This page is only available until the first admin exists.</p>
    <c:if test="${not empty param.error}"><p style="color:#a8261b"><c:out value="${param.error}"/></p></c:if>
    <form class="auth-form" method="post">
      <p><input name="name" placeholder="Full name" style="width:100%"></p>
      <p><input name="email" type="email" placeholder="Email" style="width:100%"></p>
      <p><input name="password" type="password" placeholder="Password (8+ characters)" style="width:100%"></p>
      <button class="btn" type="submit">Create administrator</button>
    </form>
  </section>
</main></body></html>