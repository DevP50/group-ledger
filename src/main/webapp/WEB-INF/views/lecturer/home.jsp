
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>GroupLedger | Lecturer</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<header class="app-header">
    <a class="home-brand" href="${pageContext.request.contextPath}/">
        <span class="brand-mark" aria-hidden="true">G</span>
        <span>GroupLedger</span>
    </a>
    <p class="app-header-title">Lecturer workspace</p>
    <%@ include file="/WEB-INF/views/app-navigation.jspf" %>
    <div class="app-header-actions">
        <a class="btn btn-secondary" href="${pageContext.request.contextPath}/logout">Log out</a>
    </div>
</header>
<main class="app-main">
    <p class="eyebrow">LECTURER WORKSPACE</p>
    <h1 class="app-page-heading">Your groups and assignments</h1>
    <p class="app-page-intro">
        Review your assignments, inspect group members and monitor
        submitted work.
    </p>

    <section class="app-section">
        <h2>Your groups</h2>
        <p class="app-page-intro">
            View the groups connected to assignments you own.
        </p>
        <a class="btn"
           href="${pageContext.request.contextPath}/lecturer/group">
            View my groups
        </a>
    </section>
</main>
 <a class="btn" href="${pageContext.request.contextPath}/lecturer/assignments">Assignments</a>
</body>
</html>
