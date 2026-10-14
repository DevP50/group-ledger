<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
 <head>
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>GroupLedger</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
 </head>
  <body>
      <div class="topbar"><b>GroupLedger</b></div>
      <h2>GroupLedger Login</h2>
    <p style="color:red">${error}</p>
    <form method="post" action="${pageContext.request.contextPath}/login">
      <b>Email</b> <input type="email" name="email"><br>
      <b>Password</b> <input type="password" name="password"><br>
      <button type="submit">Log in</button>
    </form>
  </body>
</html>
