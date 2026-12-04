package servlets;

import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtils;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

import model.TimeLog;
import service.TimeLogService;
import service.TimeLogServiceImpl;

@WebServlet("/ReportServlet")
public class ReportServlet extends HttpServlet {
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 1. Get data from database
        TimeLogService service = new TimeLogServiceImpl();
        List<TimeLog> logs = service.getAllLogs();
        
        // 2. Create the dataset for the chart
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        for(TimeLog log : logs) {
            // Grouping by task for a simple demo chart
            dataset.addValue(log.getTotalHours(), "Hours", log.getTask());
        }

        // 3. Create the chart
        JFreeChart barChart = ChartFactory.createBarChart(
                "Total Hours per Task", 
                "Task", "Hours", 
                dataset);

        // 4. Set response type to image and write the image
        response.setContentType("image/png");
        OutputStream out = response.getOutputStream();
        ChartUtils.writeChartAsPNG(out, barChart, 800, 500);
        out.close();
    }
}