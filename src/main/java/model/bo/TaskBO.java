package model.bo;

import java.sql.Connection;
import java.util.List;

import model.bean.TaskBean;
import model.dao.TaskDAO;

public class TaskBO {

    private TaskDAO taskDAO;

    public TaskBO(Connection conn) {
        this.taskDAO = new TaskDAO(conn);
    }

    // Tạo task mới và trả về ID
    public int createTask(String inputFile, String outputFile) throws Exception {
        TaskBean task = new TaskBean();
        task.setInputFile(inputFile);
        task.setOutputFile(outputFile);
        task.setStatus("pending");
        task.setMessage("");
        return taskDAO.insertTask(task);
    }

    // Lấy task theo ID
    public TaskBean getTask(int id) throws Exception {
        return taskDAO.getTaskById(id);
    }

    // Lấy tất cả task
    public List<TaskBean> getAllTasks() throws Exception {
        return taskDAO.getAllTasks();
    }

    // Cập nhật task (status / message / output file)
    public void updateTask(TaskBean task) throws Exception {
        taskDAO.updateStatus(task.getId(), task.getStatus(), task.getMessage());
        if (task.getOutputFile() != null) {
            taskDAO.updateOutputFile(task.getId(), task.getOutputFile());
        }
    }
}
