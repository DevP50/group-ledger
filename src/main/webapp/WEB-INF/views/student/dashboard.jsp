<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html><head><title>My dashboard</title></head><body>
<%@ include file="/WEB-INF/views/header.jsp" %>
<div class="container">
  <h2>My dashboard</h2>
  <p><small><c:out value="${profile[0]}"/> &middot; <c:out value="${profile[1]}"/></small></p>

  <c:if test="${pendingReviews > 0}">
    <div class="card" style="background:#fdecc2"><b>Reports waiting for your review: ${pendingReviews}</b></div>
  </c:if>

  <c:choose>
    <c:when test="${empty myGroups}">
      <div class="card">
        <h3>You're not in a group yet</h3>
        <p>Your lecturer will add you to a group for your class. When that happens,
           your group and your tasks will appear here. Refresh this page to check.</p>
      </div>
    </c:when>
    <c:otherwise>
      <c:forEach var="g" items="${myGroups}">
        <div class="card">
          <small><c:out value="${g[2]}"/></small>
          <h3><c:out value="${g[1]}"/> <span class="badge ${g[4]}">${g[4]}</span></h3>
          <p>You are the ${g[3]}.</p>
          <a class="btn" href="${pageContext.request.contextPath}/student/group?id=${g[0]}">View group</a>
        </div>
      </c:forEach>
      <div class="card"><h3>My tasks</h3>
        <c:if test="${empty myTasks}"><p>No tasks have been assigned to you yet.</p></c:if>
        <c:if test="${not empty myTasks}"><div style="overflow-x:auto"><table>
          <tr><th>Task</th><th>Group</th><th>Pts</th><th>Status</th><th></th></tr>
          <c:forEach var="t" items="${myTasks}">
            <tr><td><c:out value="${t[1]}"/></td><td><c:out value="${t[2]}"/></td><td>${t[3]}</td>
                <td><span class="badge ${t[4]}">${t[4]}</span></td>
                <td><a href="${pageContext.request.contextPath}/student/task?id=${t[0]}">Open</a></td></tr>
          </c:forEach></table></div></c:if>
      </div>
    </c:otherwise>
  </c:choose>
</div></body></html>