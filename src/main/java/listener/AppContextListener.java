package listener;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import queue.WorkerThread;

@WebListener
public class AppContextListener implements ServletContextListener {

    private WorkerThread worker;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println(">>> Server started → Starting WorkerThread...");
        worker = new WorkerThread();
        worker.start();
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println(">>> Server stopping → shutdown worker...");
        worker.shutdown();
    }
}
