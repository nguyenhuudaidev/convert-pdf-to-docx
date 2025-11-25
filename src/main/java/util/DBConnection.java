package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static String url = "jdbc:mysql://localhost:3306/pdf_converter?useUnicode=true&characterEncoding=UTF-8";
    private static String username = "root";   // XAMPP mặc định
    private static String password = "";       // nếu XAMPP của bạn có mật khẩu thì sửa vào đây

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(url, username, password);
    }
}