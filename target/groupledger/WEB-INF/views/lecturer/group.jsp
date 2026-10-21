
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List,java.util.Map" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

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
    Map<String, Object> group =
        (Map<String, Object>) request.getAttribute("group");
    List<Map<String, Object>> members =
        (List<Map<String, Object>>) request.getAttribute("members");
    List<Map<String, Object>> tasks =
        (List<Map<String, Object>>) request.getAttribute("tasks");
    List<Map<String, Object>> taskSubmissions =
        (List<Map<String, Object>>) request.getAttribute("taskSubmissions");
    List<Map<String, Object>> assignmentSubmissions =
        (List<Map<String, Object>>) request.getAttribute("assignmentSubmissions");
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Group Details | GroupLedger</title>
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
        <a class="btn btn-secondary" href="<%= request.getContextPath() %>/lecturer/group">Back to groups</a>
        <a class="btn btn-secondary" href="${pageContext.request.contextPath}/logout">Log out</a>
    </div>
</header>

<main class="app-main">
    <% if (group == null) { %>
        <section class="app-section">
            <h2>Group information unavailable</h2>
            <p>Return to the groups list and select a group.</p>
        </section>
    <% } else { %>

        <p class="eyebrow">GROUP DETAILS</p>
        <section class="app-section">
            <h1><%= esc(group.get("name")) %></h1>
            <p>
                <strong>Assignment:</strong>
                <%= esc(group.get("assignment_title")) %>
            </p>
            <p>
                <strong>Group status:</strong>
                <span class="status"><%= esc(group.get("status")) %></span>
            </p>
            <p>
                <strong>Deadline:</strong>
                <%= esc(group.get("deadline")) %>
            </p>
            <p>
                <strong>Assignment status:</strong>
                <%= esc(group.get("assignment_status")) %>
            </p>
            <p>
                <strong>Lecturer feedback:</strong>
                <%= esc(group.get("feedback")) %>
            </p>
        </section>

        <section class="app-section">
            <h2>Group Members</h2>
            <% if (members == null || members.isEmpty()) { %>
                <p class="muted">No members found.</p>
            <% } else { %>
                <div class="app-table-wrap">
                    <table>
                        <thead>
                            <tr>
                                <th>Name</th>
                                <th>Email</th>
                                <th>Role</th>
                            </tr>
                        </thead>
                        <tbody>
                        <% for (Map<String, Object> member : members) { %>
                            <tr>
                                <td><%= esc(member.get("name")) %></td>
                                <td><%= esc(member.get("email")) %></td>
                                <td><%= esc(member.get("member_role")) %></td>
                            </tr>
                        <% } %>
                        </tbody>
                    </table>
                </div>
            <% } %>
        </section>

        <section class="app-section">
            <h2>Tasks</h2>
            <% if (tasks == null || tasks.isEmpty()) { %>
                <p class="muted">No tasks have been created for this group.</p>
            <% } else { %>
                <div class="app-table-wrap">
                    <table>
                        <thead>
                            <tr>
                                <th>Task</th>
                                <th>Assigned to</th>
                                <th>Points</th>
                                <th>Status</th>
                            </tr>
                        </thead>
                        <tbody>
                        <% for (Map<String, Object> task : tasks) { %>
                            <tr>
                                <td>
                                    <strong><%= esc(task.get("name")) %></strong>
                                    <p><%= esc(task.get("description")) %></p>
                                </td>
                                <td><%= esc(task.get("assigned_student")) %></td>
                                <td><%= esc(task.get("points")) %></td>
                                <td><%= esc(task.get("status")) %></td>
                            </tr>
                        <% } %>
                        </tbody>
                    </table>
                </div>
            <% } %>
        </section>

        <section class="app-section">
            <h2>Task Submissions</h2>
            <% if (taskSubmissions == null || taskSubmissions.isEmpty()) { %>
                <p class="muted">No task submissions found.</p>
            <% } else { %>
                <div class="app-table-wrap">
                    <table>
                        <thead>
                            <tr>
                                <th>Task</th>
                                <th>Student</th>
                                <th>Submission</th>
                                <th>Evidence</th>
                                <th>Review status</th>
                                <th>Feedback</th>
                            </tr>
                        </thead>
                        <tbody>
                        <% for (Map<String, Object> submission : taskSubmissions) { %>
                            <tr>
                                <td><%= esc(submission.get("task_name")) %></td>
                                <td><%= esc(submission.get("student_name")) %></td>
                                <td><%= esc(submission.get("description")) %></td>
                                <td><%= esc(submission.get("evidence_link")) %></td>
                                <td><%= esc(submission.get("review_status")) %></td>
                                <td><%= esc(submission.get("feedback")) %></td>
                            </tr>
                        <% } %>
                        </tbody>
                    </table>
                </div>
            <% } %>
        </section>

        <section class="app-section">
            <h2>Leader submissions awaiting review</h2>
            <c:choose>
                <c:when test="${not empty leaderPending}">
                    <div class="app-table-wrap">
                        <table>
                            <thead>
                                <tr>
                                    <th>Task</th>
                                    <th>Submitted by</th>
                                    <th>Submitted at</th>
                                    <th>Action</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="submission" items="${leaderPending}">
                                    <tr>
                                        <td><c:out value="${submission.taskName}"/></td>
                                        <td><c:out value="${submission.studentName}"/></td>
                                        <td><c:out value="${submission.submittedAt}"/></td>
                                        <td>
                                            <a class="btn" href="${pageContext.request.contextPath}/lecturer/review?id=${submission.id}">
                                                Review submission
                                            </a>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </c:when>
                <c:otherwise>
                    <p class="muted">No leader submissions are awaiting review.</p>
                </c:otherwise>
            </c:choose>
        </section>

        <section class="app-section">
            <h2>Final Assignment Submissions</h2>
            <% if (assignmentSubmissions == null || assignmentSubmissions.isEmpty()) { %>
                <p class="muted">No final assignment submissions found.</p>
            <% } else { %>
                <div class="app-table-wrap">
                    <table>
                        <thead>
                            <tr>
                                <th>Submitted by</th>
                                <th>Document</th>
                                <th>Notes</th>
                                <th>Status</th>
                                <th>Feedback</th>
                                <th>Submitted at</th>
                            </tr>
                        </thead>
                        <tbody>
                        <% for (Map<String, Object> submission : assignmentSubmissions) { %>
                            <tr>
                                <td><%= esc(submission.get("submitted_by_name")) %></td>
                                <td><%= esc(submission.get("document_link")) %></td>
                                <td><%= esc(submission.get("notes")) %></td>
                                <td><%= esc(submission.get("status")) %></td>
                                <td><%= esc(submission.get("feedback")) %></td>
                                <td><%= esc(submission.get("submitted_at")) %></td>
                            </tr>
                        <% } %>
                        </tbody>
                    </table>
                </div>
            <% } %>
        </section>

        <section class="app-section">
            <h2>Points and contribution per member</h2>
            <p class="muted">
                Contribution is based only on approved task points. Tasks awaiting approval,
                requiring revision, or still in progress are excluded.
            </p>
            <div class="app-table-wrap">
                <table>
                    <thead>
                        <tr>
                            <th>Member</th>
                            <th>Assigned pts</th>
                            <th>Approved pts</th>
                            <th>Contribution</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="p" items="${assignedPoints}">
                            <tr>
                                <td><c:out value="${p[0]}"/></td>
                                <td><c:out value="${p[1]}"/></td>
                                <td><c:out value="${p[2]}"/></td>
                                <td><c:out value="${p[3]}"/>%</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </section>

    <% } %>
</main>
</body>
</html>
