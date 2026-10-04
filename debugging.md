# GroupLedger Debugging Log

A record of problems met while building GroupLedger, what caused them, and how they were fixed.

---

## Bug 1: `/dbhello` returned 404 (Not Found)

**Date:** 4 Oct 2026
**Component:** `DbHelloServlet`, `dbhello.jsp`, WAR packaging

### Symptom
`http://localhost:8080/groupledger/dbhello` returned 404, even though `/hello` worked, WildFly was running and MySQL was running.

### Investigation
1. Opened `/hello`. It worked, so the server and deployment were fine.
2. Listed the WAR contents with `jar tf target\groupledger.war`. The servlet and `DBUtil` classes were present, so compilation was not the problem.
3. Noticed `dbhello.jsp` was at `WEB-INF/dbhello.jsp` instead of `WEB-INF/views/dbhello.jsp`.
4. Checked port 8080 with `netstat -ano | findstr :8080`. One `java` process (WildFly) owned it, so a port clash was ruled out.
5. Opened the browser's Network tab and read the path in the error. It contained an extra `/webapp` segment.

### Root causes (two)
1. The JSP was saved in the wrong folder, so the servlet's forward target did not exist.
2. The forward path contained `/webapp`. Since `src/main/webapp` becomes the root of the application inside the WAR, that folder name does not exist at runtime.

### Fix
1. Moved the file to `src/main/webapp/WEB-INF/views/dbhello.jsp`.
2. Changed the forward line to:
   ```java
   req.getRequestDispatcher("/WEB-INF/views/dbhello.jsp").forward(req, resp);
   ```
3. Rebuilt and redeployed:
   ```
   mvn clean package
   mvn wildfly:redeploy
   ```

### Result
The page displays "Users in database: 1".

### Lessons
- A 404 after a `forward()` can mean the forward target is missing, not the servlet. The address bar still shows the servlet's URL.
- Forward paths start from the application root (`/WEB-INF/...`) and never include `src/main/webapp`.
- When a path is wrong, check the WAR contents and read the exact path printed in the error.
- A successful build says nothing about whether files are in the right folder.

---

## Other setup issues

| Problem | Cause | Fix |
|---|---|---|
| `mvn` not recognized | Maven folder not on PATH | Added Maven's `bin` folder to PATH and opened a new terminal |
| `mvn archetype:generate` failed in PowerShell | PowerShell split `-D` arguments at the dot | Put each `-D` argument in quotes |
| Could not run WildFly from the zip path | The zip was not extracted, and a space split the command | Extracted it, then ran `cd` and `.\standalone.bat` as separate commands |
| `wildfly:deploy` connection refused | WildFly was not running | Started the server in its own terminal first |
| `localhost/phpmyadmin` refused connection | Apache was stopped | Started Apache in XAMPP (phpMyAdmin is served by Apache) |
| `dir ... /s /b` failed | Command Prompt switches used in PowerShell | Used `Get-ChildItem ... -Recurse -Name` |
| Wrong guess: port clash on 8080 | Suspected XAMPP Tomcat | `netstat` showed only WildFly on 8080 and 9990, so ruled out |

---

## Quick reference

- **Build only (no server needed):** `mvn clean package`
- **Deploy to a running WildFly:** `mvn wildfly:redeploy` (or `mvn wildfly:deploy` the first time)
- **Offline build:** `mvn -o clean package`
- **Look inside the WAR:** `jar tf target\groupledger.war`
- **Who owns a port:** `netstat -ano | findstr :8080`

One more thing to add to your debugging log: "Duplicate entry '0' for key PRIMARY. Cause: id was not AUTO_INCREMENT, so every insert got id 0. Fix: ALTER TABLE users MODIFY id INT NOT NULL AUTO_INCREMENT."
