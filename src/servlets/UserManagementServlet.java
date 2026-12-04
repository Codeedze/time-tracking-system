package servlets;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.User;
import model.Employee;
import service.UserService;
import service.UserServiceImpl;

@WebServlet("/UserManagementServlet")
public class UserManagementServlet extends HttpServlet {
    private UserService userService;

    @Override
    public void init() throws ServletException {
        userService = new UserServiceImpl();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Fetch all users to display in the table
        List<User> users = userService.getAllUsers();
        request.setAttribute("users", users);
        request.getRequestDispatcher("userManagement.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Handle adding a new employee
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        User newUser;
        if ("ADMIN".equalsIgnoreCase(role)) {
            newUser = new model.Admin(0, name, email, password);
        } else {
            newUser = new model.Employee(0, name, email, password);
        }
        try {
            userService.registerUser(newUser);
            request.setAttribute("msg", "User added successfully!");
        } catch (Exception e) {
            request.setAttribute("msg", "Error: " + e.getMessage());
        }

        // Reload the page to show the new user
        doGet(request, response);
    }
}