<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html><head><title>Assignments</title></head><body>
<%@ include file="/WEB-INF/views/header.jsp" %>
<div class="container">
  <a href="${pageContext.request.contextPath}/lecturer/home">&larr; Back</a>
  <h2>Assignments</h2>
  <c:if test="${not empty flash}"><div class="card"><b><c:out value="${flash}"/></b></div></c:if>

  <div class="card"><h3>New assignment</h3>
    <form method="post">
      <p><input name="title" placeholder="Title" style="width:100%"></p>
      <p><textarea name="description" rows="2" placeholder="Description" style="width:100%"></textarea></p>
      <p><label>Class<br><select name="classId" style="width:100%">
        <c:forEach var="c" items="${classes}"><option value="${c[0]}"><c:out value="${c[1]}"/></option></c:forEach>
      </select></label></p>
      <p><label>Deadline<br><input name="deadline" type="date"></label></p>
      <button class="btn" type="submit">Create assignment</button>
    </form>
  </div>

  <div class="card"><h3>Your assignments</h3><div style="overflow-x:auto"><table>
    <tr><th>Title</th><th>Class</th><th>Deadline</th><th>Groups</th></tr>
    <c:forEach var="a" items="${assignments}">
      <tr><td><c:out value="${a[1]}"/></td><td><c:out value="${a[3]}"/></td><td>${a[2]}</td><td>${a[4]}</td></tr>
    </c:forEach></table></div></div>
</div></body></html>