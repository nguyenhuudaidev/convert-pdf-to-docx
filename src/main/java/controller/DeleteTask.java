package controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.sql.Connection;
import util.DBConnection; // giả sử bạn có class DBUtil
import model.dao.TaskDAO;

@WebServlet("/deleteTask")
public class DeleteTask extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String taskIdStr = request.getParameter("taskId");
        if (taskIdStr == null) {
            response.sendRedirect("status.jsp");
            return;
        }

        int taskId = Integer.parseInt(taskIdStr);

        try (Connection conn = DBConnection.getConnection()) {
            TaskDAO taskDAO = new TaskDAO(conn);

            // Xóa record task trong DB
            taskDAO.deleteTask(taskId);

            // Optionally: xóa file output nếu muốn
            String outputFilePath = taskDAO.getOutputFilePath(taskId);
            if (outputFilePath != null) {
                java.io.File f = new java.io.File(outputFilePath);
                if (f.exists()) f.delete();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("status.jsp");
    }
}
