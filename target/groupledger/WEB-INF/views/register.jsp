<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html lang="en"><head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Register | GroupLedger</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head><body>
<%@ include file="/WEB-INF/views/header.jsp" %>
<main class="auth-page">
  <section class="auth-card">
    <p class="eyebrow">GET STARTED</p>
    <h1>Create a student account</h1>
    <p>Join your class and keep your group project work in one place.</p>
    <c:if test="${not empty param.error}"><p style="color:#a8261b"><c:out value="${param.error}"/></p></c:if>
    <form class="auth-form" method="post">
      <p><label>Full name<br><input name="name" style="width:100%"></label></p>
      <p><label>Email<br><input name="email" type="email" style="width:100%"></label></p>
      <p><label>Institution and class<br><select name="classId" style="width:100%">
       <c:forEach var="c" items="${classes}"><option value="${c[0]}"><c:out value="${c[1]}"/></option></c:forEach>
      </select></label></p>
      <p><label>Password<br><input name="password" type="password" style="width:100%"></label></p>
      <p><label>Confirm password<br><input name="confirm" type="password" style="width:100%"></label></p>
      <button class="btn" type="submit">Register</button>
    </form>
    <p>Already registered? <a href="${pageContext.request.contextPath}/login">Log in</a></p>
  </section>
</main></body></html>