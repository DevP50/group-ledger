<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="/WEB-INF/views/header.jspf" %>
<html><body>
  <h2>Welcome, ${sessionScope.userName}</h2>
  <p>Your role: ${sessionScope.role}</p>
  <p>Email, ${sessionScope.user.email}!</p>
  <a href="${pageContext.request.contextPath}/logout">Log out</a>
</body></html>