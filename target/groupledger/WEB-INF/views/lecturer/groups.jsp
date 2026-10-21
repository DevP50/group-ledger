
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
</head>
<body>

<header class="app-header">
    <a class="home-brand" href="<%= request.getContextPath() %>/">
        <span class="brand-mark" aria-hidden="true">G</span>
        <span>GroupLedger</span>
    </a>
    <p class="app-header-title">Lecturer workspace</p>
    <%@ include file="/WEB-INF/views/app-navigation.jspf" %>
    <div class="app-header-actions">
        <a class="btn btn-secondary" href="<%= request.getContextPath() %>/lecturer/home">Back to dashboard</a>
    </div>
</header>

<main class="app-main">
    <p class="eyebrow">LECTURER WORKSPACE</p>
    <h1 class="app-page-heading">My project groups</h1>
    <p class="app-page-intro">
        View group membership, assigned tasks and submitted work.
    </p>

    <% if (groups == null || groups.isEmpty()) { %>
        <div class="app-empty-state">
            <h2>No groups found</h2>
            <p>No groups are currently linked to your lecturer account.</p>
        </div>
    <% } else {
        for (Map<String, Object> group : groups) {
    %>
        <section class="app-section group-card">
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

            <a class="btn"
               href="<%= request.getContextPath() %>/lecturer/group?id=<%= esc(group.get("id")) %>">
                View Group Details
            </a>
        </section>
    <%
        }
    } %>

</main>

</body>
</html>
