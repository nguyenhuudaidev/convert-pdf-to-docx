package model.bean;

import java.sql.Connection;

import model.dao.TaskDAO;
import util.PDFConverter;

public class ConvertTask implements Runnable {

    private int taskId;               // ID task trong database
    private String inputFilePath;     // file PDF
    private String outputFilePath;    // file DOCX
    private Connection conn;          // kết nối DB
    private TaskDAO taskDAO;

    public ConvertTask(int taskId, String inputFilePath, String outputFilePath, Connection conn) {
        this.taskId = taskId;
        this.inputFilePath = inputFilePath;
        this.outputFilePath = outputFilePath;
        this.conn = conn;
        this.taskDAO = new TaskDAO(conn);
    }
    
    @Override
    public void run() {
        try {
            System.out.println("[TASK " + taskId + "] Bắt đầu, trạng thái -> running");
            taskDAO.updateStatus(taskId, "running", "Processing...");

            System.out.println("[TASK " + taskId + "] Gọi PDFConverter.convert...");
            PDFConverter.convert(inputFilePath, outputFilePath);

            System.out.println("[TASK " + taskId + "] Convert xong, update DB");
            taskDAO.updateOutputFile(taskId, outputFilePath);
            taskDAO.updateStatus(taskId, "done", "Convert successfully!");

            System.out.println("[TASK " + taskId + "] Hoàn tất.");
            
            
        } catch (Exception e) {
            e.printStackTrace();
            try {
                taskDAO.updateStatus(taskId, "error", e.getMessage());
                System.err.println("[TASK " + taskId + "] Lỗi: " + e.getMessage());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    

    // GETTER
    public String getInputFilePath() {
        return inputFilePath;
    }

    public String getOutputFilePath() {
        return outputFilePath;
    }

    public int getTaskId() {
        return taskId;
    }
}
