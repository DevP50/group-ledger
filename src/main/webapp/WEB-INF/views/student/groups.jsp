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
  <div class="topbar"><b>GroupLedger</b></div>
  <div class="container">
  <div class="card">
  <h2>Your groups</h2>
  <c:choose>
    <c:when test="${empty groups}">
      <p>You are not a member of any groups.</p>
    </c:when>
    <c:otherwise>
      <ul>
        <c:forEach var="group" items="${groups}">
          <li>
            <a href="${pageContext.request.contextPath}/student/group?id=${group.id}">
              <c:out value="${group.name}"/>
            </a>
            (<c:out value="${group.memberRole}"/>)
          </li>
        </c:forEach>
      </ul>
    </c:otherwise>
  </c:choose>
  <a class="btn" href="${pageContext.request.contextPath}/student/home">Back</a>
  </div>
  </div>
</body>
</html>
