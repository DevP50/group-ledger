<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html><head>
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Setup</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head><body>
<div class="topbar"><b>GroupLedger setup</b></div>
<div class="container">
  <div class="card">
    <h2>Create the first administrator</h2>
    <p>This page is only available until the first admin exists.</p>
    <c:if test="${not empty param.error}"><p style="color:#a8261b"><c:out value="${param.error}"/></p></c:if>
    <form method="post">
      <p><input name="name" placeholder="Full name" style="width:100%"></p>
      <p><input name="email" type="email" placeholder="Email" style="width:100%"></p>
      <p><input name="password" type="password" placeholder="Password (8+ characters)" style="width:100%"></p>
      <button class="btn" type="submit">Create administrator</button>
    </form>
  </div>
</div></body></html>