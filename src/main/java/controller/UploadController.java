package controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.sql.Connection;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

import model.bean.ConvertTask;
import model.bean.Users;
import model.bo.TaskBO;
import queue.TaskQueue;
import util.DBConnection;

@WebServlet("/upload")
@MultipartConfig
public class UploadController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher rd = request.getRequestDispatcher("upload.jsp");
        rd.forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Users user = (Users) session.getAttribute("userLogin");

        if (user == null) {
            response.sendRedirect("login");
            return;
        }

        Part filePart = request.getPart("pdf");
        String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

        if (!fileName.endsWith(".pdf")) {
            request.setAttribute("error", "Chỉ được upload file PDF!");
            RequestDispatcher rd = request.getRequestDispatcher("upload.jsp");
            rd.forward(request, response);
            return;
        }
        
        

        // Đường dẫn lưu file PDF
        String uploadDir = "D:\\JSP SERVLET\\result\\uploads";
        File folder = new File(uploadDir); 
        if (!folder.exists()) folder.mkdirs();

        String pdfPath = uploadDir + File.separator + fileName;
        filePart.write(pdfPath);

        // Tên file DOCX sau khi convert
        String outputName = fileName.replace(".pdf", ".docx");
        String docxPath = uploadDir + File.separator + outputName;
        

        try {
            Connection conn = DBConnection.getConnection();
            TaskBO taskBO = new TaskBO(conn);

            // Tạo task trong DB và lấy ID
            int taskId = taskBO.createTask(pdfPath, docxPath);

            // Tạo ConvertTask chạy nền
            ConvertTask task = new ConvertTask(taskId, pdfPath, docxPath, conn);

            // Đẩy task vào hàng đợi để xử lý ngầm
            TaskQueue.addTask(task);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Lỗi server: " + e.getMessage());
            RequestDispatcher rd = request.getRequestDispatcher("upload.jsp");
            rd.forward(request, response);
            return;
        }

        response.sendRedirect("status");  // chuyển sang trang xem tiến độ
    }
}
