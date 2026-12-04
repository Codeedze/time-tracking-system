<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Employee Dashboard</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; background-color: #f4f4f9; }
        .navbar { background: #333; color: white; padding: 15px 30px; display: flex; justify-content: space-between; align-items: center; }
        .navbar h2 { margin: 0; }
        .navbar a { color: #ff4c4c; text-decoration: none; font-weight: bold; font-size: 16px; }
        .container { max-width: 600px; margin: 40px auto; background: white; padding: 30px; border-radius: 8px; box-shadow: 0 4px 10px rgba(0,0,0,0.1); }
        h3 { text-align: center; color: #333; margin-bottom: 20px; }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; color: #555; }
        input[type="date"], input[type="time"], input[type="text"], textarea {
            width: 100%; padding: 10px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; font-family: inherit;
        }
        textarea { resize: vertical; height: 100px; }
        button { width: 100%; padding: 12px; background-color: #007bff; color: white; border: none; border-radius: 4px; cursor: pointer; font-size: 16px; font-weight: bold; }
        button:hover { background-color: #0056b3; }
        .msg { padding: 10px; border-radius: 4px; margin-bottom: 15px; text-align: center; }
        .success { background-color: #d4edda; color: #155724; border: 1px solid #c3e6cb; }
        .error { background-color: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }
    </style>
</head>
<body>

    <div class="navbar">
        <h2>Employee Dashboard</h2>
        <a href="LogoutServlet">Logout</a>
    </div>

    <div class="container">
        <h3>Submit Daily Time Log</h3>
        
        <!-- Show success or error message -->
        <% if(request.getAttribute("msg") != null) { %>
            <div class="msg <%= request.getAttribute("msgType") %>">
                <%= request.getAttribute("msg") %>
            </div>
        <% } %>

        <form action="AddTimeLogServlet" method="POST">
            <div class="form-group">
                <label>Date:</label>
                <input type="date" name="logDate" required>
            </div>
            
            <div class="form-group" style="display: flex; gap: 10px;">
                <div style="flex: 1;">
                    <label>Start Time:</label>
                    <input type="time" name="startTime" required>
                </div>
                <div style="flex: 1;">
                    <label>End Time:</label>
                    <input type="time" name="endTime" required>
                </div>
            </div>

            <div class="form-group">
                <label>Task Title:</label>
                <input type="text" name="task" placeholder="e.g., Backend Development" required>
            </div>
            
            <div class="form-group">
                <label>Task Description:</label>
                <textarea name="description" required></textarea>
            </div>
            
            <button type="submit">Submit Log</button>
        </form>
    </div>

</body>
</html>