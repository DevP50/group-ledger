<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Your groups | GroupLedger</title>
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
      <a class="btn btn-secondary" href="${pageContext.request.contextPath}/student/home">Back to dashboard</a>
    </div>
  </header>
  <main class="app-main">
  <p class="eyebrow">STUDENT WORKSPACE</p>
  <h1 class="app-page-heading">Your groups</h1>
  <p class="app-page-intro">Open a group to see its tasks and project activity.</p>
  <section class="app-section">
  <c:choose>
    <c:when test="${empty groups}">
      <div class="app-empty-state">You are not a member of any groups yet.</div>
    </c:when>
    <c:otherwise>
      <ul>
        <c:forEach var="group" items="${groups}">
          <li>
            <a href="${pageContext.request.contextPath}/student/group?id=${group.id}">
              <c:out value="${group.name}"/>
            </a>
            <span class="status"><c:out value="${group.memberRole}"/></span>
          </li>
        </c:forEach>
      </ul>
    </c:otherwise>
  </c:choose>
  </section>
  </main>
</body>
</html>
