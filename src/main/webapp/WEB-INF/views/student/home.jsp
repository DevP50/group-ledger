<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="/WEB-INF/views/header.jspf" %>
<html><body>
    <h2>Student dashboard</h2>
    <p>Welcome, ${sessionScope.userName}!</p>
    <p>You are a ${sessionScope.role} of this Group</p>
    <button type="button" onclick="window.location.href='${pageContext.request.contextPath}/student/groups'">Groups</button>
    <a href="${pageContext.request.contextPath}/logout">Logout</a>
</body></html>