<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html lang="en"><head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>New group | GroupLedger</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head><body>
<%@ include file="/WEB-INF/views/header.jsp" %>
<main class="app-main">
  <p class="eyebrow">LECTURER WORKSPACE</p>
  <h1 class="app-page-heading">New group</h1>

  <c:choose>
  <c:when test="${empty assignmentId}">
    <section class="app-section"><h3>Choose an assignment</h3>
      <c:forEach var="a" items="${assignments}">
        <p><b><c:out value="${a[1]}"/></b> <small>(class: <c:out value="${a[3]}"/>)</small><br>
           <a class="btn" href="${pageContext.request.contextPath}/lecturer/new-group?assignmentId=${a[0]}">Add a group</a></p>
      </c:forEach>
      <c:if test="${empty assignments}"><p>Create an assignment first.</p></c:if>
    </section>
  </c:when>

  <c:otherwise>
    <section class="app-section">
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
    </section>
  </c:otherwise>
  </c:choose>
</main></body></html>