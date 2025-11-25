package controller;

import java.io.IOException;
import java.sql.Connection;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.google.gson.Gson;

import model.bean.TaskBean;
import model.bean.Users;
import model.bo.TaskBO;
import util.DBConnection;

@WebServlet("/status")
public class TaskStatusController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Users user = (Users) session.getAttribute("userLogin");

        if (user == null) {
            response.sendRedirect("login");
            return;
        }

        // Nếu request là ajax → trả về JSON
        String ajax = request.getParameter("ajax");
        try {
            Connection conn = DBConnection.getConnection();
            TaskBO taskBO = new TaskBO(conn);
            List<TaskBean> tasks = taskBO.getAllTasks(); // hoặc lọc theo userId nếu muốn

            if ("true".equals(ajax)) {
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                String json = new Gson().toJson(tasks);
                response.getWriter().write(json);
                return;
            }

            request.setAttribute("tasks", tasks);
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        request.getRequestDispatcher("status.jsp").forward(request, response);
    }
}
