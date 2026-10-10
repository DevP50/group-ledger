<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="/WEB-INF/views/header.jspf" %>
<html><body>
    <h2>GroupLedger Login</h2>
    <p style="color:red">${error}</p>
    <form method="post" action="${pageContext.request.contextPath}/login">
      Email: <input type="email" name="email"><br>
      Password: <input type="password" name="password"><br>
      <button type="submit">Log in</button>
    </form>
</body></html>