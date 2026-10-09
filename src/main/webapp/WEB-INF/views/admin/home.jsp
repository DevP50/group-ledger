<%@ page contentType="text/html;charset=UTF-8" %>
<html><body>
    <h2>Admin portal</h2>
    <p>Welcome, ${sessionScope.user.name}!</p>
    <p>Email, ${sessionScope.user.email}!</p>
    <a href="${pageContext.request.contextPath}/logout">Logout</a>
    
</body></html>