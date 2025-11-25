package queue;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

import model.bean.ConvertTask;

public class TaskQueue {

    private static BlockingQueue<ConvertTask> queue = new LinkedBlockingQueue<>();

    private TaskQueue() {}

    public static void addTask(ConvertTask task) {
        try {
            queue.put(task);
            System.out.println(">>> Task added to queue: " + task.getTaskId());
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static ConvertTask takeTask() {
        try {
            return queue.take();
        } catch (InterruptedException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Worker xử lý task
    static {
        Thread worker = new Thread(() -> {
            while (true) {
                try {
                    ConvertTask task = TaskQueue.takeTask();
                    if (task != null) {
                        System.out.println(">>> Running task: " + task.getTaskId());
                        task.run();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        worker.setDaemon(true);
        worker.start();
    }
}
