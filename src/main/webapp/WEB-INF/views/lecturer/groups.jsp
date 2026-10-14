
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List,java.util.Map" %>

<%!
    private String esc(Object value) {
        if (value == null) return "";
        return value.toString()
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
%>

<%
    List<Map<String, Object>> groups =
        (List<Map<String, Object>>) request.getAttribute("groups");
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>My Groups | GroupLedger</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6fa;
            color: #1f2937;
            margin: 0;
        }
        header {
            background: #172554;
            color: white;
            padding: 22px 7%;
        }
        main {
            max-width: 1050px;
            margin: 35px auto;
            padding: 0 20px;
        }
        .group-card {
            background: white;
            padding: 22px;
            margin-bottom: 16px;
            border-radius: 12px;
            border: 1px solid #e5e7eb;
        }
        .group-card h2 { margin-top: 0; }
        .muted { color: #64748b; }
        .button {
            display: inline-block;
            padding: 10px 15px;
            background: #1d4ed8;
            color: white;
            text-decoration: none;
            border-radius: 7px;
        }
        .empty {
            background: white;
            padding: 24px;
            border-radius: 12px;
        }
    </style>
</head>
<body>

<header>
    <h1>GroupLedger</h1>
    <p>Lecturer portal · My Groups</p>
</header>

<main>
    <h1>My Project Groups</h1>
    <p class="muted">
        View group membership, assigned tasks and submitted work.
    </p>

    <% if (groups == null || groups.isEmpty()) { %>
        <div class="empty">
            <h2>No groups found</h2>
            <p>No groups are currently linked to your lecturer account.</p>
        </div>
    <% } else {
        for (Map<String, Object> group : groups) {
    %>
        <section class="group-card">
            <h2><%= esc(group.get("name")) %></h2>

            <p>
                <strong>Assignment:</strong>
                <%= esc(group.get("assignment_title")) %>
            </p>

            <p>
                <strong>Status:</strong>
                <%= esc(group.get("status")) %>
            </p>

            <p>
                <strong>Members:</strong>
                <%= esc(group.get("member_count")) %>
                &nbsp; | &nbsp; 
                <strong>Tasks:</strong>
                <%= esc(group.get("task_count")) %>
            </p>

            <a class="button"
               href="<%= request.getContextPath() %>/lecturer/group?id=<%= esc(group.get("id")) %>">
                View Group Details
            </a>
        </section>
    <%
        }
    } %>

    <p>
        <a href="<%= request.getContextPath() %>/home">
            Back to Dashboard
        </a>
    </p>
</main>

</body>
</html>
