package servlets;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.TimeLog;
import model.User;
import service.TimeLogService;
import service.TimeLogServiceImpl;
import service.UserService;
import service.UserServiceImpl;

@WebServlet("/AdminDashboardServlet")
public class AdminDashboardServlet extends HttpServlet {
    
    private TimeLogService timeLogService;
    private UserService userService;

    @Override
    public void init() throws ServletException {
        // Initialize both services
        timeLogService = new TimeLogServiceImpl();
        userService = new UserServiceImpl(); 
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 1. Security Check
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("currentUser") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {
            // 2. Fetch Data
            List<TimeLog> allLogs = timeLogService.getAllLogs();
            List<User> allUsers = userService.getAllUsers();
            
            // 3. Attach Data to Request
            request.setAttribute("allLogs", allLogs);
            request.setAttribute("allUsers", allUsers); 
            
            // 4. Forward to JSP
            request.getRequestDispatcher("adminDashboard.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error loading dashboard: " + e.getMessage());
        }
    }
}