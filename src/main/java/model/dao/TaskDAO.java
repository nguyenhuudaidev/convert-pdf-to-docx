package model.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.bean.TaskBean;

public class TaskDAO {

    private Connection conn;

    public TaskDAO(Connection conn) {
        this.conn = conn;
    }

    // Thêm task mới
    public int insertTask(TaskBean task) throws SQLException {
        String sql = "INSERT INTO tasks(input_file, output_file, status, message) VALUES(?,?,?,?)";
        PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, task.getInputFile());
        ps.setString(2, task.getOutputFile());
        ps.setString(3, task.getStatus());
        ps.setString(4, task.getMessage());

        ps.executeUpdate();
        ResultSet rs = ps.getGeneratedKeys();
        if (rs.next()) {
            return rs.getInt(1); // trả về ID task
        }
        return -1;
    }

    // Lấy task theo ID
    public TaskBean getTaskById(int id) throws SQLException {
        String sql = "SELECT * FROM tasks WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            TaskBean task = new TaskBean();
            task.setId(rs.getInt("id"));
            task.setInputFile(rs.getString("input_file"));
            task.setOutputFile(rs.getString("output_file"));
            task.setStatus(rs.getString("status"));
            task.setMessage(rs.getString("message"));
            return task;
        }
        return null;
    }

    // Lấy tất cả task
    public List<TaskBean> getAllTasks() throws SQLException {
        List<TaskBean> list = new ArrayList<>();
        String sql = "SELECT * FROM tasks ORDER BY id DESC";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            TaskBean task = new TaskBean();
            task.setId(rs.getInt("id"));
            task.setInputFile(rs.getString("input_file"));
            task.setOutputFile(rs.getString("output_file"));
            task.setStatus(rs.getString("status"));
            task.setMessage(rs.getString("message"));
            list.add(task);
        }
        return list;
    }

    // Cập nhật trạng thái và message
    public void updateStatus(int id, String status, String message) throws SQLException {
        String sql = "UPDATE tasks SET status=?, message=? WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, status);
        ps.setString(2, message);
        ps.setInt(3, id);
        ps.executeUpdate();
    }

    public void deleteTask(int taskId) throws Exception {
        // Xóa task theo ID
        String sql = "DELETE FROM tasks WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, taskId);
            stmt.executeUpdate();
        }

        // Kiểm tra bảng còn dữ liệu không
        String countSql = "SELECT COUNT(*) FROM tasks";
        int count = 0;

        try (PreparedStatement stmt = conn.prepareStatement(countSql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) count = rs.getInt(1);
        }

        // Nếu bảng trống → reset AUTO_INCREMENT về 1
        if (count == 0) {
            String resetSql = "ALTER TABLE tasks AUTO_INCREMENT = 1";
            try (PreparedStatement stmt = conn.prepareStatement(resetSql)) {
                stmt.executeUpdate();
            }
        }
    }
    
    
    public String getOutputFilePath(int taskId) throws Exception {
		String sql = "SELECT output_file FROM tasks WHERE id = ?";
		try (PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setInt(1, taskId);
			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					return rs.getString("output_file");
				} else {
					return null;
				}
			}
		}
	}
    
    // Cập nhật file output sau khi convert
    public void updateOutputFile(int id, String outputFile) throws SQLException {
        String sql = "UPDATE tasks SET output_file=? WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, outputFile);
        ps.setInt(2, id);
        ps.executeUpdate();
    }
}
