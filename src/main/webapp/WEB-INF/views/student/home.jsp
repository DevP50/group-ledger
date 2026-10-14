
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>GroupLedger | Student</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <style>
        body { margin: 0; font-family: Arial, sans-serif; background: #f5f7fb; color: #172033; }
        header { display: flex; justify-content: space-between; align-items: center; background: white; padding: 20px 6%; }
        main { max-width: 950px; margin: 45px auto; padding: 0 22px; }
        .panel { background: white; border: 1px solid #e4e8f0; border-radius: 12px; padding: 25px; margin-top: 22px; }
        .button { display: inline-block; background: #2449d8; color: white; padding: 12px 16px; border-radius: 8px; text-decoration: none; }
        .muted { color: #667085; line-height: 1.6; }
    </style>
</head>
<body>
<header>
    <strong>GroupLedger / Student</strong>
    <a href="${pageContext.request.contextPath}/logout">Log out</a>
</header>
<main>
    <h1>Your project workspace</h1>
    <p class="muted">
        Check your group, follow assigned tasks and submit reports
        on the work you have completed.
    </p>

    <section class="panel">
        <h2>My groups</h2>
        <p class="muted">
            Open your groups to find the relevant project work.
        </p>
        <a class="button"
           href="${pageContext.request.contextPath}/student/groups">
            View my groups
        </a>
    </section>
</main>
</body>
</html>
