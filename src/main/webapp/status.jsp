<%@ page language="java" contentType="text/html; charset=UTF-8" import="java.util.List, model.bean.TaskBean" %>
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
<title>Task Status</title>
<style>
    body { font-family: Arial; background: #f0f0f0; }
    table { border-collapse: collapse; width: 90%; margin: 30px auto; background: #fff; }
    th, td { border: 1px solid #ccc; padding: 10px; text-align: left; }
    th { background: #007bff; color: #fff; }
    .done { color: green; }
    .pending { color: orange; }
    .running { color: blue; }
    .error { color: red; }
    .delete-btn { background: red; color: #fff; border: none; padding: 5px 10px; cursor: pointer; }
</style>
<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<script>
function loadTasks() {
    $.ajax({
        url: 'status?ajax=true',
        method: 'GET',
        dataType: 'json',
        success: function(data) {
            var tbody = '';
            data.forEach(function(task) {
                tbody += '<tr>';
                tbody += '<td>' + task.id + '</td>';
                tbody += '<td>' + task.inputFile + '</td>';
                tbody += '<td>' + task.outputFile + '</td>';
                tbody += '<td class="' + task.status + '">' + task.status + '</td>';
                tbody += '<td>' + (task.message || '') + '</td>';
                // Thêm nút xóa
                tbody += '<td><form onsubmit="return confirm(\'Xác nhận xóa?\');" method="post" action="deleteTask">' +
                         '<input type="hidden" name="taskId" value="' + task.id + '">' +
                         '<input type="submit" value="Xóa" class="delete-btn">' +
                         '</form></td>';
                tbody += '</tr>';
            });
            $('#taskBody').html(tbody);
        }
    });
}

$(document).ready(function() {
    loadTasks();                 // load lần đầu
    setInterval(loadTasks, 2000); // refresh mỗi 2 giây
});
</script>
</head>
<body>

<div style="width: 90%; margin: 20px auto;">

    <!-- Nút quay lại -->
    <a href="upload.jsp" 
       style="display:inline-block; 
              padding:10px 18px; 
              background:#28a745; 
              color:#fff; 
              text-decoration:none; 
              border-radius:5px; 
              font-weight:bold;">
        ← Quay lại Upload
    </a>
    
    <div style="text-align:right; margin: 10px 30px;">
    <a href="logout"
       style="background:#dc3545; padding:8px 15px; color:white; text-decoration:none; 
              border-radius:5px;">
       Đăng xuất
    </a>
</div>

    <h2 style="text-align:center; margin-top:20px;">Tiến độ Convert PDF → DOCX</h2>

    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>File PDF</th>
                <th>File DOCX</th>
                <th>Status</th>
                <th>Message</th>
                <th>Action</th>
            </tr>
        </thead>
        <tbody id="taskBody">
            <% 
                List<TaskBean> tasks = (List<TaskBean>) request.getAttribute("tasks");
                if(tasks != null){
                    for(TaskBean t : tasks){
            %>
            <tr>
                <td><%= t.getId() %></td>
                <td><%= t.getInputFile() %></td>
                <td><%= t.getOutputFile() %></td>
                <td class="<%= t.getStatus() %>"><%= t.getStatus() %></td>
                <td><%= t.getMessage() %></td>
                <td>
                    <form onsubmit="return confirm('Xác nhận xóa?');" method="post" action="deleteTask">
                        <input type="hidden" name="taskId" value="<%= t.getId() %>">
                        <input type="submit" value="Xóa" class="delete-btn">
                    </form>
                </td>
            </tr>
            <%      }
                }
            %>
        </tbody>
    </table>
    
    

</div>

</body>
</html>
