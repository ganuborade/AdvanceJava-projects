<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>System Status Notification</title>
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
            transition: all 0.3s ease;
        }

        /* Success Theme (Green) */
        .status-card.success {
            border-top: 5px solid #2ecc71;
        }
        .success .status-message {
            color: #2ecc71;
        }
        .success .btn-home {
            background-color: #2ecc71;
        }
        .success .btn-home:hover {
            background-color: #27ae60;
        }

        /* Error/Alert Theme (Red) */
        .status-card.error {
            border-top: 5px solid #e74c3c;
        }
        .error .status-message {
            color: #e74c3c;
        }
        .error .btn-home {
            background-color: #e74c3c;
        }
        .error .btn-home:hover {
            background-color: #c0392b;
        }

        .status-message {
            font-size: 20px;
            font-weight: 600;
            margin-bottom: 24px;
            line-height: 1.4;
        }

        .status-icon {
            font-size: 56px;
            margin-bottom: 16px;
        }

        .btn-home {
            display: inline-block;
            width: 100%;
            padding: 12px;
            color: white;
            text-decoration: none;
            border-radius: 6px;
            font-size: 16px;
            font-weight: 600;
            transition: background-color 0.2s ease;
        }
    </style>
</head>
<body>

    <%
    String msg = (String) request.getAttribute("msg");
    
    // Smart detection: check if the message contains common success keywords
    boolean isSuccess = false;
    if (msg != null) {
        String lowerMsg = msg.toLowerCase();
        if (lowerMsg.contains("success") || lowerMsg.contains("add") || lowerMsg.contains("update") || lowerMsg.contains("welcome")) {
            isSuccess = true;
        }
    }
    %>

    <!-- The wrapper class switches between 'success' and 'error' dynamically -->
    <div class="status-card <%= (msg != null && isSuccess) ? "success" : "error" %>">
        <% if (msg != null && !msg.trim().isEmpty()) { %>
            
            <% if (isSuccess) { %>
                <div class="status-icon">✅</div>
            <% } else { %>
                <div class="status-icon">⚠️</div>
            <% } %>
            
            <h2 class="status-message"><%= msg %></h2>
            
        <% } else { %>
            
            <div class="status-icon">ℹ️</div>
            <h2 class="status-message" style="color: #7f8c8d;">No notification context provided.</h2>
            
        <% } %>
        
        <a href="index.jsp" class="btn-home">Return to Dashboard</a>
    </div>

</body>
</html>
