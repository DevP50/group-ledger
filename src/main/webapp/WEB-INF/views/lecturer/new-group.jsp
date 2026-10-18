<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Create group | GroupLedger</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<header class="app-header">
  <a class="home-brand" href="${pageContext.request.contextPath}/">
    <span class="brand-mark" aria-hidden="true">G</span>
    <span>GroupLedger</span>
  </a>
  <div class="app-header-actions">
    <a class="btn btn-secondary" href="${pageContext.request.contextPath}/lecturer/home">Back to dashboard</a>
  </div>
</header>
<main class="app-main">
  <p class="eyebrow">LECTURER WORKSPACE</p>
  <h1 class="app-page-heading">Create a group</h1>
  <p class="app-page-intro">Choose a name, add available students, and select the group leader.</p>
  <section class="app-section">
    <c:if test="${not empty param.error}"><p class="app-alert"><c:out value="${param.error}"/></p></c:if>
    <form class="app-form" method="post">
      <label>Group name
        <input name="name" placeholder="Group 3" required>
      </label>
      <p><strong>Students</strong> <span class="form-help">(not yet in a group)</span></p>
      <c:forEach var="s" items="${students}">
        <label><input type="checkbox" name="member" value="${s[0]}"> <c:out value="${s[1]}"/></label>
      </c:forEach>
      <label>Group leader
        <select name="leader" required>
          <c:forEach var="s" items="${students}"><option value="${s[0]}"><c:out value="${s[1]}"/></option></c:forEach>
        </select>
      </label>
      <div class="app-form-actions"><button class="btn" type="submit">Create group</button></div>
    </form>
  </section>
</main>
</body>
</html>