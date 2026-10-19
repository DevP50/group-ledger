<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html><html><head><title>Admin</title></head><body>
<%@ include file="/WEB-INF/views/header.jsp" %>
<div class="container">
  <h2>Admin</h2>
  <c:if test="${not empty flash}"><div class="card"><b><c:out value="${flash}"/></b></div></c:if>

  <div class="card"><h3>Add institution</h3>
    <form method="post"><input type="hidden" name="action" value="addInstitution">
      <input name="name" placeholder="Institution name"> <button class="btn" type="submit">Add</button></form>
  </div>

  <div class="card"><h3>Add class</h3>
    <form method="post"><input type="hidden" name="action" value="addClass">
      <p><select name="institution" style="width:100%">
        <c:forEach var="i" items="${institutions}"><option value="${i[0]}"><c:out value="${i[1]}"/></option></c:forEach>
      </select></p>
      <p><input name="name" placeholder="Class name, e.g. PREPA 2" style="width:100%"></p>
      <button class="btn" type="submit">Add class</button></form>
    <p><c:forEach var="c" items="${classes}"><c:out value="${c[1]}"/>; </c:forEach></p>
  </div>

  <div class="card"><h3>Create lecturer account</h3>
    <form method="post"><input type="hidden" name="action" value="createLecturer">
      <p><input name="name" placeholder="Full name" style="width:100%"></p>
      <p><input name="email" type="email" placeholder="Email" style="width:100%"></p>
      <p><input name="password" placeholder="Temporary password" style="width:100%"></p>
      <p><select name="institution" style="width:100%">
        <c:forEach var="i" items="${institutions}"><option value="${i[0]}"><c:out value="${i[1]}"/></option></c:forEach>
      </select></p>
      <button class="btn" type="submit">Create lecturer</button></form>
  </div>

  <div class="card"><h3>All accounts</h3><div style="overflow-x:auto"><table>
    <tr><th>Name</th><th>Role</th><th>Institution / class</th><th>Status</th><th></th></tr>
    <c:forEach var="u" items="${users}">
      <tr><td><c:out value="${u[1]}"/><br><small><c:out value="${u[2]}"/></small></td>
        <td>${u[3]}</td>
        <td><c:out value="${u[4]}"/><br><small><c:out value="${u[5]}"/></small></td>
        <td>${u[6] == '1' ? 'Active' : 'Deactivated'}</td>
        <td><c:if test="${u[0] != sessionScope.userId}">
          <form method="post" style="display:inline"><input type="hidden" name="id" value="${u[0]}">
            <button class="btn" name="action" value="${u[6] == '1' ? 'deactivate' : 'activate'}" type="submit">${u[6] == '1' ? 'Deactivate' : 'Activate'}</button>
            <button class="btn" name="action" value="delete" type="submit" onclick="return confirm('Delete this account?')">Delete</button>
          </form></c:if></td></tr>
    </c:forEach></table></div></div>
</div></body></html>