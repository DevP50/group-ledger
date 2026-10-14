<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Task | GroupLedger</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="topbar"><b>GroupLedger</b></div>
<div class="container">
  <div class="card">
    <h2><c:out value="${task.name}"/></h2>
    <p>${task.points} points <span class="badge ${task.status}">${task.status}</span></p>

    <c:if test="${param.error == '1'}"><p style="color:#a8261b">Describe what you completed first.</p></c:if>

    <c:if test="${task.status == 'PENDING' || task.status == 'REVISION_REQUIRED'}">
      <form method="post"><input type="hidden" name="action" value="start">
        <button class="btn" type="submit">Start task</button></form>
    </c:if>

    <c:if test="${task.status == 'IN_PROGRESS'}">
      <form method="post"><input type="hidden" name="action" value="submit">
        <p><label>What did you complete?<br><textarea name="description" rows="4" style="width:100%"></textarea></label></p>
        <p><label>Evidence or link<br><input name="link" style="width:100%" placeholder="GitHub link, document or screenshot"></label></p>
        <button class="btn" type="submit">Submit for review</button></form>
    </c:if>

    <c:if test="${task.status == 'PENDING_LEADER_APPROVAL'}"><p>Your leader is reviewing this task.</p></c:if>
    <c:if test="${task.status == 'COMPLETED'}"><p>Approved. ${task.points} points counted.</p></c:if>
  </div>
  <a href="${pageContext.request.contextPath}/student/groups">Back</a>
  <a href="${pageContext.request.contextPath}/logout">Logout</a>
</div></body></html>