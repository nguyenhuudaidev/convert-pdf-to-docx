<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%
    if (session.getAttribute("userLogin") == null) {
        response.sendRedirect("login");
        return;
    }
%>
<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<title>Upload PDF</title>

<!-- Bootstrap -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.1/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
    body {
        background: #eef2f7;
        font-family: "Segoe UI", Arial;
    }
    .upload-box {
        width: 450px;
        margin: 90px auto;
        padding: 30px;
        background: #fff;
        border-radius: 12px;
        box-shadow: 0 4px 15px rgba(0,0,0,0.1);
    }
    .title {
        text-align: center;
        margin-bottom: 20px;
        font-weight: 600;
        color: #0d6efd;
    }
</style>

</head>

<body>

<div class="upload-box">

    <h3 class="title">📄 Convert PDF ➜ DOCX</h3>

    <% if (request.getAttribute("error") != null) { %>
        <div class="alert alert-danger">
            <%= request.getAttribute("error") %>
        </div>
    <% } %>

    <form action="upload" method="post" enctype="multipart/form-data">

        <label class="form-label">Chọn file PDF:</label>
        <input type="file" name="pdf" accept="application/pdf" class="form-control" required>

        <button type="submit" class="btn btn-primary w-100 mt-3">
            Upload & Convert
        </button>
    </form>

    <div class="mt-3 text-center">
        <a href="status" class="text-decoration-none">
            🔍 Xem danh sách file đã convert
        </a>
    </div>

</div>

</body>
</html>
