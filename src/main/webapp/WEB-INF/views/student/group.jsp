<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/WEB-INF/views/header.jspf" %>

<html><body>
 <div class="container">
  <h2><c:out value="${group.name}"/> (you are the ${group.memberRole})</h2>

  <h3>Tasks</h3>
  <table border="1" cellpadding="5">
    <tr><th>Task</th><th>Points</th><th>Weight</th></tr>
    <c:forEach var="t" items="${tasks}">
      <tr><td><c:out value="${t.name}"/></td><td>${t.points}</td><td>${t.status}</td></tr>
    </c:forEach>
  </table>
  <c:if test="${empty tasks}"><p>No tasks yet.</p></c:if>

  <c:if test="${group.memberRole == 'leader'}"><!--This if statement checks if the user is the leader of the group and then allows them to add tasks-->
    <h3>Add a task</h3>
    <p style="color:red"><c:out value="${error}"/></p>
    <form method="post" action="${pageContext.request.contextPath}/student/group">
      <input type="hidden" name="id" value="${group.id}">
      Name: <input type="text" name="name"><br>
      Duration (days): <input type="number" name="duration" min="1"><br>
      Weight (1-5): <input type="number" name="weight" min="1" max="5"><br>
      <button type="submit">Add task</button>
    </form>
  </c:if>

  <a href="${pageContext.request.contextPath}/student/groups">Back</a>
  <a href="${pageContext.request.contextPath}/logout">Logout</a>
 </div>
</body></html>