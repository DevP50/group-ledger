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
<header class="app-header">
  <a class="home-brand" href="${pageContext.request.contextPath}/">
    <span class="brand-mark" aria-hidden="true">G</span>
    <span>GroupLedger</span>
  </a>
  <%@ include file="/WEB-INF/views/app-navigation.jspf" %>
  <div class="app-header-actions">
    <a class="btn btn-secondary" href="${pageContext.request.contextPath}/student/groups">Back to groups</a>
    <a class="btn btn-secondary" href="${pageContext.request.contextPath}/logout">Log out</a>
  </div>
</header>
<main class="app-main">
  <p class="eyebrow">TASK DETAILS</p>
  <h1 class="app-page-heading"><c:out value="${task.name}"/></h1>
  <p class="app-page-intro">${task.points} points <span class="badge ${task.status}">${task.status}</span></p>
  <section class="app-section">
    <c:if test="${param.error == '1'}"><p class="app-alert">Describe what you completed first.</p></c:if>

    <c:if test="${task.status == 'PENDING' || task.status == 'REVISION_REQUIRED'}">
      <form class="app-form" method="post"><input type="hidden" name="action" value="start">
        <button class="btn" type="submit">Start task</button></form>
    </c:if>

    <c:if test="${task.status == 'IN_PROGRESS'}">
      <form class="app-form" method="post"><input type="hidden" name="action" value="submit">
        <p><label>What did you complete?<br><textarea name="description" rows="4"></textarea></label></p>
        <p><label>Evidence or link<br><input name="link" placeholder="GitHub link, document or screenshot"></label></p>
        <button class="btn" type="submit">Submit for review</button></form>
    </c:if>

    <c:if test="${task.status == 'PENDING_LEADER_APPROVAL'}"><p>Your leader is reviewing this task.</p></c:if>
    <c:if test="${task.status == 'COMPLETED'}"><p>Approved. ${task.points} points counted.</p></c:if>
  </section>
</main></body></html>