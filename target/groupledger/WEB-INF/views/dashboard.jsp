<%@ page contentType="text/html;charset=UTF-8" %>
<html><body>
  <h2>Welcome, ${sessionScope.userName}</h2>
  <p>Your role: ${sessionScope.role}</p>
  <p>Email, ${sessionScope.user.email}!</p>
  <a href="${pageContext.request.contextPath}/logout">Log out</a>
</body></html>