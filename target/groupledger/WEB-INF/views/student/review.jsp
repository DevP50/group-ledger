<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>Review</title>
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
     <c:choose>
      <c:when test="${lecturerReview}">
       <a class="btn btn-secondary" href="${pageContext.request.contextPath}/lecturer/group?id=${groupId}">Back to group</a>
      </c:when>
      <c:otherwise>
       <a class="btn btn-secondary" href="${pageContext.request.contextPath}/student/groups">Back to groups</a>
      </c:otherwise>
     </c:choose>
   </div>
 </header>
 <main class="app-main">
  <p class="eyebrow">TASK REVIEW</p>
  <h1 class="app-page-heading">Review submission</h1>
  <section class="app-section">
  <p><b>Task:</b> <c:out value="${sub.taskName}"/></p>
  <p><b>Student:</b> <c:out value="${sub.studentName}"/></p>
  <p><b>Submitted:</b> ${sub.submittedAt}</p>
  <p><b>Report:</b><br><c:out value="${sub.description}"/></p>
  <p><b>Evidence:</b>
  <c:choose>
   <c:when test="${sub.evidenceLink.startsWith('http://') || sub.evidenceLink.startsWith('https://')}">
    <a href="<c:out value='${sub.evidenceLink}'/>" target="_blank" rel="noopener noreferrer">Open evidence</a>
   </c:when>
   <c:otherwise><c:out value="${sub.evidenceLink}"/></c:otherwise>
  </c:choose></p>
 </section>
 <section class="app-section">
  <c:if test="${param.error == '1'}"><p class="app-alert">Add feedback before requesting changes.</p></c:if>
  <form class="app-form" method="post">
   <label>Feedback (required to request changes)<br><textarea name="feedback" rows="3"></textarea></label>
   <div class="app-form-actions"><button class="btn" name="action" value="approve" type="submit">Approve</button>
      <button class="btn" name="action" value="reject" type="submit">Request changes</button>
   </div>
  </form>
 </section>
 </main>
</body>
</html>