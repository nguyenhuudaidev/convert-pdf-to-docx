<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<title>Đăng nhập</title>

<!-- Bootstrap 5 -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.1/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
    body {
        height: 100vh;
        background: linear-gradient(135deg, #4f8dff, #6fd4ff);
        display: flex;
        justify-content: center;
        align-items: center;
        font-family: 'Segoe UI', Tahoma, sans-serif;
    }
    .login-card {
        width: 380px;
        background: #fff;
        border-radius: 14px;
        padding: 35px;
        box-shadow: 0 4px 20px rgba(0,0,0,0.18);
    }
    .login-title {
        font-weight: 700;
        text-align: center;
        margin-bottom: 25px;
    }
    .input-group-text {
        background: #f0f0f0;
    }
    button {
        padding: 10px;
        font-size: 17px;
        border-radius: 6px;
    }
</style>

</head>

<body>

<div class="login-card">

    <h3 class="login-title">🔐 Đăng nhập hệ thống</h3>


    <form method="post" action="login">

        <!-- Username -->
        <div class="mb-3">
            <label class="form-label fw-bold">Tên đăng nhập</label>
            <div class="input-group">
                <span class="input-group-text">
                    <i class="bi bi-person-fill"></i>
                </span>
                <input type="text" name="username" class="form-control" required>
            </div>
        </div>

        <!-- Password -->
        <div class="mb-3">
            <label class="form-label fw-bold">Mật khẩu</label>
            <div class="input-group">
                <span class="input-group-text">
                    <i class="bi bi-lock-fill"></i>
                </span>
                <input type="password" name="password" class="form-control" required>
            </div>
        </div>

        <!-- Login button -->
        <button type="submit" class="btn btn-primary w-100 mt-2">
            Đăng nhập
        </button>

    </form>
</div>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">

</body>
</html>
