<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:redirect url="/student/dashboard"/>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>GroupLedger | Student</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<header class="app-header">
    <a class="home-brand" href="${pageContext.request.contextPath}/">
        <span class="brand-mark" aria-hidden="true">G</span>
        <span>GroupLedger</span>
    </a>
    <p class="app-header-title">Student workspace</p>
    <%@ include file="/WEB-INF/views/app-navigation.jspf" %>
    <div class="app-header-actions">
        <a class="btn btn-secondary" href="${pageContext.request.contextPath}/logout">Log out</a>
    </div>
</header>
<main class="app-main">
    <p class="eyebrow">STUDENT WORKSPACE</p>
    <h1 class="app-page-heading">Your project workspace</h1>
    <p class="app-page-intro">
        Check your group, follow assigned tasks and submit reports
        on the work you have completed.
    </p>

    <section class="app-section">
        <h2>My groups</h2>
        <p class="app-page-intro">
            Open your groups to find the relevant project work.
        </p>
        <a class="btn"
           href="${pageContext.request.contextPath}/student/groups">
            View my groups
        </a>
    </section>
</main>
</body>
</html>
