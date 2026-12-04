<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="model.User" %>
<!DOCTYPE html>
<html>
<head>
    <title>User Management</title>
    <style>
        body { font-family: Arial; margin: 0; background: #f4f4f9; }
        .navbar { background: #333; color: white; padding: 15px 30px; display: flex; justify-content: space-between; }
        .navbar a { color: #ff4c4c; text-decoration: none; font-weight: bold; }
        .container { max-width: 800px; margin: 30px auto; background: white; padding: 20px; border-radius: 8px; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { padding: 10px; border: 1px solid #ddd; text-align: left; }
        th { background: #007bff; color: white; }
        input, select { padding: 8px; margin: 5px; width: 100%; box-sizing: border-box; }
        button { padding: 10px; background: #28a745; color: white; border: none; cursor: pointer; width: 100%; margin-top: 10px;}
    </style>
</head>
<body>
    <div class="navbar"><h2>User Management</h2><a href="AdminDashboardServlet">Back to Dashboard</a></div>
    <div class="container">
        <h3>Add New User</h3>
        <% if(request.getAttribute("msg") != null) { %>
            <p style="color: green;"><%= request.getAttribute("msg") %></p>
        <% } %>
        <form action="UserManagementServlet" method="POST">
            <input type="text" name="name" placeholder="Full Name" required>
            <input type="email" name="email" placeholder="Email" required>
            <input type="password" name="password" placeholder="Password" required>
            <select name="role">
                <option value="EMPLOYEE">Employee</option>
                <option value="ADMIN">Admin</option>
            </select>
            <button type="submit">Add User</button>
        </form>

        <h3>All Users</h3>
        <table>
            <tr><th>ID</th><th>Name</th><th>Email</th><th>Role</th></tr>
            <% 
                List<User> users = (List<User>) request.getAttribute("users");
                if (users != null) {
                    for (User u : users) {
            %>
                <tr>
                    <td><%= u.getId() %></td>
                    <td><%= u.getName() %></td>
                    <td><%= u.getEmail() %></td>
                    <td><%= u.getRole() %></td>
                </tr>
            <%      }
                } 
            %>
        </table>
    </div>
</body>
</html>