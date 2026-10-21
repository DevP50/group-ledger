<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html lang="en"><head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Assignments | GroupLedger</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head><body>
<%@ include file="/WEB-INF/views/header.jsp" %>
<main class="app-main">
  <p class="eyebrow">LECTURER WORKSPACE</p>
  <h1 class="app-page-heading">Assignments</h1>
  <c:if test="${not empty flash}"><div class="card"><b><c:out value="${flash}"/></b></div></c:if>

  <section class="app-section"><h3>New assignment</h3>
    <form method="post">
      <p><input name="title" placeholder="Title" style="width:100%"></p>
      <p><textarea name="description" rows="2" placeholder="Description" style="width:100%"></textarea></p>
      <p><label>Class<br><select name="classId" style="width:100%">
        <c:forEach var="c" items="${classes}"><option value="${c[0]}"><c:out value="${c[1]}"/></option></c:forEach>
      </select></label></p>
      <p><label>Deadline<br><input name="deadline" type="date"></label></p>
      <button class="btn" type="submit">Create assignment</button>
    </form>
  </section>

  <section class="app-section"><h3>Your assignments</h3><div class="app-table-wrap"><table>
    <tr><th>Title</th><th>Class</th><th>Deadline</th><th>Groups</th></tr>
    <c:forEach var="a" items="${assignments}">
      <tr><td><c:out value="${a[1]}"/></td><td><c:out value="${a[3]}"/></td><td>${a[2]}</td><td>${a[4]}</td></tr>
    </c:forEach></table></div></section>
</main></body></html>