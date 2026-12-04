package servlets;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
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
import exception.InvalidTimeLogException;

@WebServlet("/AddTimeLogServlet")
public class AddTimeLogServlet extends HttpServlet {
    private TimeLogService timeLogService;

    @Override
    public void init() throws ServletException {
        timeLogService = new TimeLogServiceImpl();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("currentUser") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {
            String dateStr = request.getParameter("logDate");
            String startStr = request.getParameter("startTime");
            String endStr = request.getParameter("endTime");
            String taskStr = request.getParameter("task");
            String description = request.getParameter("description");
            
            User currentUser = (User) session.getAttribute("currentUser");
            
            TimeLog newLog = new TimeLog();
            // FIXED: Using getId() instead of getUserId()
            newLog.setUserId(currentUser.getId()); 
            
            newLog.setLogDate(LocalDate.parse(dateStr));
            newLog.setStartTime(LocalTime.parse(startStr));
            newLog.setEndTime(LocalTime.parse(endStr));
            newLog.setTask(taskStr);
            newLog.setDescription(description);
            
            // FIXED: Using addLog() instead of addTimeLog()
            boolean isSaved = timeLogService.addLog(newLog);
            
            if (isSaved) {
                request.setAttribute("msg", "Time log submitted successfully!");
                request.setAttribute("msgType", "success");
            } else {
                request.setAttribute("msg", "Failed to save log.");
                request.setAttribute("msgType", "error");
            }
            request.getRequestDispatcher("employeeDashboard.jsp").forward(request, response);
        } catch (InvalidTimeLogException e) {
            request.setAttribute("msg", "Validation Error: " + e.getMessage());
            request.setAttribute("msgType", "error");
            request.getRequestDispatcher("employeeDashboard.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("msg", "Error: " + e.getMessage());
            request.setAttribute("msgType", "error");
            request.getRequestDispatcher("employeeDashboard.jsp").forward(request, response);
        }
    }
}