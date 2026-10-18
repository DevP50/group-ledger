
import com.groupledger.dao.UserDAO;
import com.groupledger.model.User;
import com.groupledger.service.PasswordUtil;
import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import com.groupledger.dao.GroupSetupDAO;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
@WebServlet("/lecturer/new-group")
public class NewGroupServlet extends HttpServlet {
    private final GroupSetupDAO dao = new GroupSetupDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int lecturerId = (Integer) req.getSession(false).getAttribute("userId");
            int assignmentId = dao.assignmentFor(lecturerId);
            req.setAttribute("students", dao.freeStudents(assignmentId));
            req.getRequestDispatcher("/WEB-INF/views/lecturer/new-group.jsp").forward(req, resp);
        } catch (SQLException e) { 
            throw new ServletException("Could not load form", e); 
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int lecturerId = (Integer) req.getSession(false).getAttribute("userId");
            int assignmentId = dao.assignmentFor(lecturerId);
            String name = req.getParameter("name") == null ? "" : req.getParameter("name").trim();
            String[] picked = req.getParameterValues("member");
            String leader = req.getParameter("leader");
            String self = req.getContextPath() + "/lecturer/new-group";

            if (name.isEmpty() || picked == null || picked.length < 2 || leader == null) {
                resp.sendRedirect(self + "?error=Add a name, at least 2 students and a leader."); return;
            }
            List<Integer> ids = new ArrayList<>();
            Set<String> free = new HashSet<>();
            for (String[] s : dao.freeStudents(assignmentId)) free.add(s[0]);
            for (String p : picked) {
                if (!free.contains(p)) { 
                resp.sendRedirect(self + "?error=A student is already in a group."); return; }
                ids.add(Integer.parseInt(p));
            }
            if (!Arrays.asList(picked).contains(leader)) {
                resp.sendRedirect(self + "?error=The leader must be one of the selected students."); return;
            }
            dao.createGroup(assignmentId, name, Integer.parseInt(leader), ids);
            resp.sendRedirect(req.getContextPath() + "/lecturer/home");
        } catch (NumberFormatException | SQLException e) { throw new ServletException("Could not create group", e); }
    }
}