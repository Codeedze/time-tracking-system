<!DOCTYPE html>
<html>
<head>
    <title>Reports</title>
    <style>
        body { font-family: Arial; text-align: center; background: #f4f4f9; }
        .navbar { background: #333; color: white; padding: 15px 30px; display: flex; justify-content: space-between; text-align: left;}
        .navbar a { color: #ff4c4c; text-decoration: none; font-weight: bold; }
    </style>
</head>
<body>
    <div class="navbar"><h2>Reports</h2><a href="AdminDashboardServlet">Back to Dashboard</a></div>
    <h2>Time Tracking Report</h2>
    <!-- This img tag calls the Servlet to generate the image! -->
    <img src="ReportServlet" alt="Hours per Task Chart" style="border: 1px solid #ccc; box-shadow: 0 4px 8px rgba(0,0,0,0.1);">
</body>
</html>