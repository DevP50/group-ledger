<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/WEB-INF/views/header.jspf" %>
<html><body>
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
  <a href="${pageContext.request.contextPath}/student/home">Back</a>
</body></html>
