<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Error Notification</title>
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
            padding: 20px;
        }

        .error-card {
            background: #ffffff;
            padding: 40px;
            border-radius: 12px;
            box-shadow: 0 8px 24px rgba(0, 0, 0, 0.1);
            width: 100%;
            max-width: 450px;
            text-align: center;
            border-top: 5px solid #e74c3c; /* Red accent matching your original style preference */
        }

        .error-icon {
            font-size: 56px;
            color: #e74c3c;
            margin-bottom: 16px;
        }

        .error-message {
            font-size: 20px;
            font-weight: 600;
            color: #e74c3c; /* Retaining your red text color requirement */
            margin-bottom: 24px;
            line-height: 1.4;
        }

        .btn-home {
            display: inline-block;
            width: 100%;
            padding: 12px;
            background-color: #e74c3c;
            color: white;
            text-decoration: none;
            border-radius: 6px;
            font-size: 16px;
            font-weight: 600;
            transition: background-color 0.2s ease;
        }

        .btn-home:hover {
            background-color: #c0392b;
        }
    </style>
</head>
<body>

    <div class="error-card">
        <%
        String msg = (String) request.getAttribute("msg");
        if (msg != null && !msg.trim().isEmpty()) {
        %>
            <!-- Active layout when an error message is forwarded -->
            <div class="error-icon">⚠️</div>
            <h2 class="error-message"><%= msg %></h2>
        <% 
        } else { 
        %>
            <!-- Fallback condition for empty or null message attributes -->
            <div class="error-icon">ℹ️</div>
            <h2 class="error-message" style="color: #7f8c8d;">An unexpected error has occurred.</h2>
        <% 
        } 
        %>
        
        <a href="index.jsp" class="btn-home">Return to Dashboard</a>
    </div>

</body>
</html>
