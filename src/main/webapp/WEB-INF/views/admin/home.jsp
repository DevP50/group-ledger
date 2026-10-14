
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>GroupLedger | Admin Dashboard</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <style>
        * { box-sizing: border-box; }
        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: #f5f7fb;
            color: #172033;
        }
        header {
            background: white;
            padding: 20px 6%;
            display: flex;
            justify-content: space-between;
            align-items: center;
            border-bottom: 1px solid #e4e8f0;
        }
        main { max-width: 1100px; margin: 35px auto; padding: 0 22px; }
        .muted { color: #667085; }
        .stats {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 16px;
            margin-top: 25px;
        }
        .card {
            background: white;
            border: 1px solid #e4e8f0;
            border-radius: 12px;
            padding: 22px;
        }
        .number { font-size: 32px; font-weight: bold; margin: 12px 0 4px; }
        .button {
            display: inline-block;
            padding: 10px 14px;
            border-radius: 8px;
            background: #2449d8;
            color: white;
            text-decoration: none;
        }
        .actions { margin-top: 25px; }
    </style>
</head>
<body>
<header>
    <strong>GroupLedger / Admin</strong>
    <a class="button"
       href="${pageContext.request.contextPath}/logout">Log out</a>
</header>

<main>
    <h1>Admin dashboard</h1>
    <p class="muted">
        A system-wide overview of users, project activity and reviews.
    </p>

    <section class="stats">
        <article class="card">
            <p class="muted">Registered users</p>
            <div class="number">${userCount}</div>
        </article>

        <article class="card">
            <p class="muted">Project groups</p>
            <div class="number">${groupCount}</div>
        </article>

        <article class="card">
            <p class="muted">Assignments</p>
            <div class="number">${assignmentCount}</div>
        </article>

        <article class="card">
            <p class="muted">Tasks</p>
            <div class="number">${taskCount}</div>
        </article>

        <article class="card">
            <p class="muted">Task reviews awaiting a decision</p>
            <div class="number">${pendingTaskReviews}</div>
        </article>

        <article class="card">
            <p class="muted">Final submissions awaiting review</p>
            <div class="number">${pendingAssignmentReviews}</div>
        </article>
    </section>

    <section class="actions">
        <h2>Administration</h2>
        <p class="muted">
            These totals are read-only. User creation, role changes and
            deletion should only be linked here once their server-side
            operations and permissions are implemented.
        </p>
        <a class="button"
           href="${pageContext.request.contextPath}/home">
            Return to home routing
        </a>
    </section>
</main>
</body>
</html>
