package servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.User;
import service.UserService;
import service.UserServiceImpl;
import exception.InvalidLoginException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private UserService userService;

    @Override
    public void init() throws ServletException {
        userService = new UserServiceImpl();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String email = request.getParameter("username");
        String pass = request.getParameter("password");

        try {
            // FIXED: Using login() instead of loginUser()
            User loggedInUser = userService.login(email, pass);

            if (loggedInUser != null) {
                HttpSession session = request.getSession();
                session.setAttribute("currentUser", loggedInUser);
                
                if (loggedInUser.getRole().equalsIgnoreCase("ADMIN")) {
                    response.sendRedirect("AdminDashboardServlet"); 
                } else {
                    response.sendRedirect("employeeDashboard.jsp");
                }
            } else {
                request.setAttribute("error", "Invalid email or password!");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }
        } catch (InvalidLoginException e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("login.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error: " + e.getMessage());
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.sendRedirect("login.jsp");
    }
}