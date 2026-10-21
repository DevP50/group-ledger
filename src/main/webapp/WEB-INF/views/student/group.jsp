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
 <header class="app-header">
   <a class="home-brand" href="${pageContext.request.contextPath}/">
     <span class="brand-mark" aria-hidden="true">G</span>
     <span>GroupLedger</span>
   </a>
   <%@ include file="/WEB-INF/views/app-navigation.jspf" %>
   <div class="app-header-actions">
     <a class="btn btn-secondary" href="${pageContext.request.contextPath}/student/groups">Back to groups</a>
     <a class="btn btn-secondary" href="${pageContext.request.contextPath}/logout">Log out</a>
   </div>
 </header>
 <main class="app-main">
 <p class="eyebrow">STUDENT WORKSPACE</p>
 <h1 class="app-page-heading"><c:out value="${group.name}"/></h1>
 <p class="app-page-intro">Track tasks, review progress, and keep the group’s work together.</p>
 <c:if test="${group.memberRole == 'leader' && not empty pending}">
  <section class="app-section">
    <h3>Pending reviews (${pending.size()})</h3>
    <c:forEach var="s" items="${pending}">
      <p>
        <b><c:out value="${s.studentName}"/></b>: <c:out value="${s.taskName}"/><br>
        <small>Submitted ${s.submittedAt}</small><br>
        <a class="btn" href="${pageContext.request.contextPath}/student/review?id=${s.id}">Review submission</a>
      </p>
    </c:forEach>
  </section>
 </c:if>
  <section class="app-section">
  <h2>Tasks</h2>
  <div class="app-table-wrap"><table>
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
  </table></div>
  <c:if test="${empty tasks}"><p>No tasks yet.</p></c:if>
  </section>

  <c:if test="${group.memberRole == 'leader'}"><!--This if statement checks if the user is the leader of the group and then allows them to add tasks-->
   <section class="app-section">
    <h3>Add a task</h3>
    <c:if test="${not empty error}"><p class="app-alert"><c:out value="${error}"/></p></c:if>
   </section>
  </c:if>
  <c:if test="${group.memberRole == 'leader'}">
  <section class="app-section">
    <c:if test="${group.memberRole == 'leader'}">
  <div class="card">
    <h3>Assign a task</h3>
   <c:if test="${not empty param.error}"><p style="color:#a8261b"><c:out value="${param.error}"/></p></c:if>
    <form method="post" action="${pageContext.request.contextPath}/student/assign-task">
      <input type="hidden" name="groupId" value="${group.id}">
      <p><label>Task name<br><input name="name" required style="width:100%"></label></p>
      <p><label>Assign to<br><select name="memberId" style="width:100%">
        <c:forEach var="m" items="${assignable}"><option value="${m[0]}"><c:out value="${m[1]}"/></option></c:forEach>
      </select></label></p>
      <p><label>Points (1 to 100)<br><input name="points" type="number" min="1" max="100" value="10"></label></p>
      <button class="btn" type="submit">Assign task</button>
    </form>
  </div>
  </c:if>
    <h3>Submit final assignment</h3>
    <c:if test="${not empty param.error}"><p class="app-alert"><c:out value="${param.error}"/></p></c:if>
    <form class="app-form" method="post" action="${pageContext.request.contextPath}/student/final">
      <input type="hidden" name="groupId" value="${group.id}">
      <label>Link to the compiled document<br><input name="link"></label>
      <label>Note (optional)<br><textarea name="notes" rows="2"></textarea></label>
      <button class="btn" type="submit">Submit to lecturer</button>
    </form>
  </section>
</c:if>
 </main>
</body></html>