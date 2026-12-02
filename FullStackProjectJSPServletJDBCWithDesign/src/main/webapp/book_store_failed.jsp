<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Status Notification</title>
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

        .status-card {
            background: #ffffff;
            padding: 40px;
            border-radius: 12px;
            box-shadow: 0 8px 24px rgba(0, 0, 0, 0.1);
            width: 100%;
            max-width: 450px;
            text-align: center;
        }

        /* Default fallback styling */
        .status-message {
            font-size: 20px;
            font-weight: 600;
            color: #e74c3c; /* Matches your original red requirement */
            margin-bottom: 24px;
            line-height: 1.4;
        }

        /* Large icon container for status theme */
        .status-icon {
            font-size: 48px;
            margin-bottom: 16px;
        }

        .btn-home {
            display: inline-block;
            width: 100%;
            padding: 12px;
            background-color: #3498db;
            color: white;
            text-decoration: none;
            border-radius: 6px;
            font-size: 16px;
            font-weight: 600;
            transition: background-color 0.2s ease;
        }

        .btn-home:hover {
            background-color: #2980b9;
        }
    </style>
</head>
<body>

    <div class="status-card">
        <%
        String msg = (String) request.getAttribute("msg");
        if (msg != null && !msg.trim().isEmpty()) {
        %>
            <!-- Display status layout if a message exists -->
            <div class="status-icon">⚠️</div>
            <h2 class="status-message"><%= msg %></h2>
        <% 
        } else { 
        %>
            <!-- Fallback design for empty states -->
            <div class="status-icon">ℹ️</div>
            <h2 class="status-message" style="color: #7f8c8d;">No notification message found.</h2>
        <% 
        } 
        %>
        
        <a href="index.jsp" class="btn-home">Return to Dashboard</a>
    </div>

</body>
</html>
