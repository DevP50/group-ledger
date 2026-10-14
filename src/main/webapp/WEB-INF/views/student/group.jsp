<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Group | GroupLedger</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
 <div class="topbar"><b>GroupLedger</b></div>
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
        <td>
          <a href="${pageContext.request.contextPath}/student/task?id=${t.id}"><c:out value="${t.name}"/></a>
          <c:if test="${t.assignedTo eq currentUserId}">
            <span class="assigned-to-you"><span aria-hidden="true">★</span> Your task</span>
          </c:if>
        </td>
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
   </div>
  </c:if>
  <c:if test="${group.memberRole == 'leader'}">
  <div class="card">
    <h3>Submit final assignment</h3>
    <c:if test="${not empty param.error}"><p style="color:#a8261b"><c:out value="${param.error}"/></p></c:if>
    <form method="post" action="${pageContext.request.contextPath}/student/final">
      <input type="hidden" name="groupId" value="${group.id}">
      <label>Link to the compiled document<br><input name="link" style="width:100%"></label>
      <label>Note (optional)<br><textarea name="notes" rows="2" style="width:100%"></textarea></label>
      <button class="btn" type="submit">Submit to lecturer</button>
    </form>
  </div>
</c:if>
  <a href="${pageContext.request.contextPath}/student/groups">Back</a>
  <a href="${pageContext.request.contextPath}/logout">Logout</a>
 </div>
</body></html>