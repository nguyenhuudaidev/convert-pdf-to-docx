package controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import model.bean.Users;

@WebServlet("/download")
public class FileDownloadController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Users user = (Users) session.getAttribute("userLogin");

        if (user == null) {
            response.sendRedirect("login");
            return;
        }

        String filePath = request.getParameter("file"); // đường dẫn tuyệt đối hoặc tương đối
        if (filePath == null || filePath.isEmpty()) {
            request.setAttribute("error", "File không tồn tại");
            request.getRequestDispatcher("result.jsp").forward(request, response);
            return;
        }

        File file = new File(filePath);
        if (!file.exists()) {
            request.setAttribute("error", "File không tồn tại: " + file.getName());
            request.getRequestDispatcher("result.jsp").forward(request, response);
            return;
        }

        // Set header cho download
        response.setContentType("application/vnd.openxmlformats-officedocument.wordprocessingml.document");
        response.setHeader("Content-Disposition", "attachment; filename=\"" + file.getName() + "\"");

        // Stream file
        try (FileInputStream in = new FileInputStream(file);
             OutputStream out = response.getOutputStream()) {

            byte[] buffer = new byte[4096];
            int length;
            while ((length = in.read(buffer)) > 0) {
                out.write(buffer, 0, length);
            }
        }
    }
}
