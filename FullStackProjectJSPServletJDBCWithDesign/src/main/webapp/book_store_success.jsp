<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Action Successful</title>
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
            border-top: 5px solid #2ecc71; /* Green success accent line */
        }

        .status-message {
            font-size: 20px;
            font-weight: 600;
            color: #2ecc71; /* Matches your original green requirement */
            margin-bottom: 24px;
            line-height: 1.4;
        }

        .status-icon {
            font-size: 56px;
            color: #2ecc71;
            margin-bottom: 16px;
        }

        .btn-home {
            display: inline-block;
            width: 100%;
            padding: 12px;
            background-color: #2ecc71;
            color: white;
            text-decoration: none;
            border-radius: 6px;
            font-size: 16px;
            font-weight: 600;
            transition: background-color 0.2s ease, transform 0.1s ease;
        }

        .btn-home:hover {
            background-color: #27ae60;
        }
    </style>
</head>
<body>

    <div class="status-card">
        <%
        String msg = (String) request.getAttribute("msg");
        if (msg != null && !msg.trim().isEmpty()) {
        %>
            <!-- Display success confirmation layout if message exists -->
            <div class="status-icon">✅</div>
            <h2 class="status-message"><%= msg %></h2>
        <% 
        } else { 
        %>
            <!-- Fallback design for empty states -->
            <div class="status-icon">ℹ️</div>
            <h2 class="status-message" style="color: #7f8c8d;">Action completed successfully.</h2>
        <% 
        } 
        %>
        
        <a href="index.jsp" class="btn-home">Return to Dashboard</a>
    </div>

</body>
</html>
