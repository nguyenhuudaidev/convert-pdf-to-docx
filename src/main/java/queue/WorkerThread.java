package queue;

import model.bean.ConvertTask;

public class WorkerThread extends Thread {

    private boolean running = true;

    @Override
    public void run() {
        System.out.println(">>> WorkerThread started...");
        while (running) {
            try {
                // Lấy task từ TaskQueue (BlockingQueue)
                ConvertTask task = TaskQueue.takeTask();

                if (task != null) {
                    System.out.println(">>> Executing Task ID: " + task.getTaskId());
                    task.run(); // chạy task ngầm
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // Stop worker thread
    public void shutdown() {
        running = false;
        this.interrupt();
    }
}
