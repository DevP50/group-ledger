
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>GroupLedger | Admin Dashboard</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<header class="app-header">
    <a class="home-brand" href="${pageContext.request.contextPath}/">
        <span class="brand-mark" aria-hidden="true">G</span>
        <span>GroupLedger</span>
    </a>
    <p class="app-header-title">Administration</p>
    <%@ include file="/WEB-INF/views/app-navigation.jspf" %>
    <div class="app-header-actions">
        <a class="btn btn-secondary" href="${pageContext.request.contextPath}/logout">Log out</a>
    </div>
</header>

<main class="app-main">
    <p class="eyebrow">ADMIN WORKSPACE</p>
    <h1 class="app-page-heading">System overview</h1>
    <p class="app-page-intro">
        A system-wide overview of users, project activity and reviews.
    </p>

    <section class="app-card-grid">
        <article class="app-stat-card">
            <p class="app-stat-label">Registered users</p>
            <div class="app-stat-number">${userCount}</div>
        </article>

        <article class="app-stat-card">
            <p class="app-stat-label">Project groups</p>
            <div class="app-stat-number">${groupCount}</div>
        </article>

        <article class="app-stat-card">
            <p class="app-stat-label">Assignments</p>
            <div class="app-stat-number">${assignmentCount}</div>
        </article>

        <article class="app-stat-card">
            <p class="app-stat-label">Tasks</p>
            <div class="app-stat-number">${taskCount}</div>
        </article>

        <article class="app-stat-card">
            <p class="app-stat-label">Task reviews awaiting a decision</p>
            <div class="app-stat-number">${pendingTaskReviews}</div>
        </article>

        <article class="app-stat-card">
            <p class="app-stat-label">Final submissions awaiting review</p>
            <div class="app-stat-number">${pendingAssignmentReviews}</div>
        </article>
    </section>

    <section class="app-section">
        <h2>Administration</h2>
        <p class="app-page-intro">
            These totals are read-only. User creation, role changes and
            deletion should only be linked here once their server-side
            operations and permissions are implemented.
        </p>
        <a class="btn"
           href="${pageContext.request.contextPath}/home">
            Return to home routing
        </a>
    </section>
</main>
<a class="btn" href="${pageContext.request.contextPath}/admin/users">Manage users and institutions</a>
</body>
</html>
