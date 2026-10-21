<header class="app-header">
  <a class="home-brand" href="${pageContext.request.contextPath}/" aria-label="GroupLedger home">
    <span class="brand-mark" aria-hidden="true">G</span>
    <span>GroupLedger</span>
  </a>
  <p class="app-header-title">
    <%
      String role = (String) session.getAttribute("role");
      if ("lecturer".equals(role)) {
    %>Lecturer workspace<%
      } else if ("student".equals(role)) {
    %>Student workspace<%
      } else if ("admin".equals(role)) {
    %>Administration<%
      } else {
    %>Clearer teamwork. Fairer assessment<%
      }
    %>
  </p>
  <%@ include file="/WEB-INF/views/app-navigation.jspf" %>
  <div class="app-header-actions">
    <% if (role != null) { %>
      <a class="btn btn-secondary" href="${pageContext.request.contextPath}/logout">Log out</a>
    <% } %>
  </div>
</header>
