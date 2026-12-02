<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Portal</title>
    <style>
        * {
            box-sizing: border-box;
            margin: 0;
            padding: 0;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        body {
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
            background: linear-gradient(135deg, #f5f7fa, #c3cfe2);
        }

        .card {
            background: #ffffff;
            padding: 40px;
            border-radius: 12px;
            box-shadow: 0 8px 24px rgba(0, 0, 0, 0.1);
            text-align: center;
            width: 100%;
            max-width: 360px;
        }

        h2 {
            margin-bottom: 24px;
            color: #333333;
            font-size: 24px;
        }

        .btn {
            display: block;
            width: 100%;
            padding: 12px;
            margin-bottom: 14px;
            font-size: 16px;
            font-weight: 600;
            text-decoration: none;
            text-align: center;
            border-radius: 6px;
            transition: all 0.3s ease;
        }

        .btn-primary {
            background-color: #007bff;
            color: white;
            box-shadow: 0 4px 10px rgba(0, 123, 255, 0.3);
        }

        .btn-primary:hover {
            background-color: #0056b3;
        }

        .btn-secondary {
            background-color: #f8f9fa;
            color: #333;
            border: 1px solid #ced4da;
        }

        .btn-secondary:hover {
            background-color: #e2e6ea;
        }
    </style>
</head>
<body>

    <div class="card">
        <h2>Admin Portal</h2>
        <a href="admin_login.jsp" class="btn btn-primary">Admin Login</a>
        <a href="admin_register.jsp" class="btn btn-secondary">Admin Register</a>
    </div>

</body>
</html>
