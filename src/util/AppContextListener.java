package util;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import thread.AutoSaveThread; 

@WebListener
public class AppContextListener implements ServletContextListener {
    private AutoSaveThread autoSaveThread;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("Web App Started. Starting AutoSave Thread...");
        autoSaveThread = new AutoSaveThread();
        autoSaveThread.start(); // Just start it directly!
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("Web App Shutting down. Stopping AutoSave Thread...");
        if (autoSaveThread != null) {
            autoSaveThread.shutdown(); // Assuming your thread has this method
        }
    }
}