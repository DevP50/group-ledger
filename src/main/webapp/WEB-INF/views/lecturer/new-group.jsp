<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html><head><title>New group</title></head><body>
<%@ include file="/WEB-INF/views/header.jsp" %>
<div class="container">
  <a href="${pageContext.request.contextPath}/lecturer/home">&larr; Back</a>
  <h2>New group</h2>

  <c:choose>
  <c:when test="${empty assignmentId}">
    <div class="card"><h3>Choose an assignment</h3>
      <c:forEach var="a" items="${assignments}">
        <p><b><c:out value="${a[1]}"/></b> <small>(class: <c:out value="${a[3]}"/>)</small><br>
           <a class="btn" href="${pageContext.request.contextPath}/lecturer/new-group?assignmentId=${a[0]}">Add a group</a></p>
      </c:forEach>
      <c:if test="${empty assignments}"><p>Create an assignment first.</p></c:if>
    </div>
  </c:when>

  <c:otherwise>
    <div class="card">
      <c:if test="${not empty param.error}"><p style="color:#a8261b"><c:out value="${param.error}"/></p></c:if>
      <form method="post">
        <input type="hidden" name="assignmentId" value="${assignmentId}">
        <p><label>Group name<br><input name="name" placeholder="Group 1" style="width:100%"></label></p>
        <p><b>Students of this class</b> <small>(tick to add, choose one leader)</small></p>
        <c:forEach var="s" items="${students}">
          <p><label><input type="checkbox" name="member" value="${s[0]}">
             <c:out value="${s[1]}"/> <small>(<c:out value="${s[2]}"/>)</small></label>
             &nbsp; <label><input type="radio" name="leader" value="${s[0]}"> Leader</label></p>
        </c:forEach>
        <c:if test="${empty students}"><p>No students are available for this assignment.</p></c:if>
        <button class="btn" type="submit">Create group</button>
      </form>
    </div>
  </c:otherwise>
  </c:choose>
</div></body></html>