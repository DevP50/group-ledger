<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/WEB-INF/views/header.jspf" %>
<!DOCTYPE html>
<html>
<head><title>Group</title></head>
<body>
 <div class="container">
 <c:if test="${group.memberRole == 'leader' && not empty pending}">
  <div class="card">
    <h3>Pending reviews (${pending.size()})</h3>
    <c:forEach var="s" items="${pending}">
      <p>
        <b><c:out value="${s.studentName}"/></b>: <c:out value="${s.taskName}"/><br>
        <small>Submitted ${s.submittedAt}</small><br>
        <a class="btn" href="${pageContext.request.contextPath}/student/review?id=${s.id}">Review submission</a>
      </p>
    </c:forEach>
  </div>
 </c:if>
  <h3>Tasks</h3>
  <table>
    <tr><th>Task</th><th>Points</th><th>Status</th></tr>
    <c:forEach var="t" items="${tasks}">
      <tr>
        <td><a href="${pageContext.request.contextPath}/student/task?id=${t.id}"><c:out value="${t.name}"/></a></td>
        <td>${t.points}</td>
        <td><span class="badge ${t.status}">${t.status}</span></td>
      </tr>
    </c:forEach>
  </table>
  <c:if test="${empty tasks}"><p>No tasks yet.</p></c:if>
  </div>

  <c:if test="${group.memberRole == 'leader'}"><!--This if statement checks if the user is the leader of the group and then allows them to add tasks-->
   <div class="card">
    <h3>Add a task</h3>
    <p style="color:red"><c:out value="${error}"/></p>
    <form method="post" action="${pageContext.request.contextPath}/student/group">
      <input type="hidden" name="id" value="${group.id}">
      Name: <input type="text" name="name"><br>
      Duration (days): <input type="number" name="duration" min="1"><br>
      Weight (1-5): <input type="number" name="weight" min="1" max="5"><br>
      <button class="btn" type="submit">Add task</button>
    </form>
   </div>
  </c:if>
  <a href="${pageContext.request.contextPath}/student/groups">Back</a>
 </div>
</body></html>