<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>Review</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    </head>
<body>
 <div class="topbar"><b>GroupLedger</b></div>
 <div class="container">
  <div class="card">
   <h2>Review submission</h2>
  <p><b>Task:</b> <c:out value="${sub.taskName}"/></p>
  <p><b>Student:</b> <c:out value="${sub.studentName}"/></p>
  <p><b>Submitted:</b> ${sub.submittedAt}</p>
  <p><b>Report:</b><br><c:out value="${sub.description}"/></p>
  <p><b>Evidence:</b> <c:out value="${sub.evidenceLink}"/></p>
 </div>
 <div class="card">
  <c:if test="${param.error == '1'}"><p style="color:#a8261b">Add feedback before requesting changes.</p></c:if>
  <form method="post">
   <label>Feedback (required to request changes)<br><textarea name="feedback" rows="3" style="width:100%"></textarea></label>
   <p><button class="btn" name="action" value="approve" type="submit">Approve</button>
      <button class="btn" name="action" value="reject" type="submit">Request changes</button></p>
  </form>
 </div>
  <a href="${pageContext.request.contextPath}/student/groups">Back</a>
 </div>
</body>
</html>