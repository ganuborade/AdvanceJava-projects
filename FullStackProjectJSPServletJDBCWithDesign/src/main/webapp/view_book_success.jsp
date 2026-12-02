<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="com.bean.BookBean"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Book Details Search Result</title>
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

        .details-card {
            background: #ffffff;
            padding: 40px;
            border-radius: 12px;
            box-shadow: 0 8px 24px rgba(0, 0, 0, 0.1);
            width: 100%;
            max-width: 500px;
            border-top: 5px solid #3498db; /* Blue accent line matching the dashboard's "View By Code" color */
        }

        h2 {
            color: #2c3e50;
            font-size: 24px;
            font-weight: 600;
            margin-bottom: 24px;
            text-align: center;
            border-bottom: 2px solid #f4f6f9;
            padding-bottom: 12px;
        }

        /* Success Status Alert Box */
        .alert-success {
            background-color: #d4edda;
            color: #155724;
            border: 1px solid #c3e6cb;
            padding: 12px 16px;
            border-radius: 6px;
            margin-bottom: 24px;
            font-size: 14px;
            font-weight: 500;
            text-align: center;
        }

        /* Data list field presentation items */
        .info-row {
            display: flex;
            justify-content: space-between;
            padding: 12px 0;
            border-bottom: 1px solid #f1f3f5;
            font-size: 15px;
        }

        .info-row:last-of-type {
            border-bottom: none;
            margin-bottom: 16px;
        }

        .label {
            color: #7f8c8d;
            font-weight: 500;
        }

        .value {
            color: #2c3e50;
            font-weight: 600;
            text-align: right;
        }

        /* Highlight classes for primary values */
        .code-highlight {
            background-color: #e8f4fd;
            color: #1d8cf8;
            padding: 2px 8px;
            border-radius: 4px;
            font-family: monospace;
        }

        .qty-badge {
            background-color: #e2f7eb;
            color: #27ae60;
            padding: 2px 8px;
            border-radius: 12px;
            font-size: 13px;
        }

        .back-link {
            display: block;
            text-align: center;
            margin-top: 24px;
            font-size: 14px;
            color: #6c757d;
            text-decoration: none;
            font-weight: 500;
        }

        .back-link:hover {
            color: #3498db;
        }
    </style>
</head>
<body>

    <div class="details-card">
        
        <%
        String msg = (String) request.getAttribute("msg");
        if (msg != null && !msg.trim().isEmpty()) {
        %>
            <div class="alert-success">
                <%= msg %>
            </div>
        <% 
        } 
        %>

        <h2>Book Specification Profile</h2>

        <%
        BookBean bean = (BookBean) request.getAttribute("bean");
        if (bean != null) {
        %>
            <div class="info-row">
                <span class="label">Book Code</span>
                <span class="value"><span class="code-highlight"><%= bean.getBcode() %></span></span>
            </div>
            
            <div class="info-row">
                <span class="label">Book Name</span>
                <span class="value"><%= bean.getBname() %></span>
            </div>
            
            <div class="info-row">
                <span class="label">Author</span>
                <span class="value"><%= bean.getAuthor() %></span>
            </div>
            
            <div class="info-row">
                <span class="label">Price</span>
                <span class="value">₹<%= String.format("%.2f", bean.getPrice()) %></span>
            </div>
            
            <div class="info-row">
                <span class="label">Quantity Available</span>
                <span class="value"><span class="qty-badge"><%= bean.getQty() %> units</span></span>
            </div>
        <% 
        } else { 
        %>
            <p style="text-align: center; color: #e74c3c; margin: 20px 0;">
                Error: Failed to process or load book record structure parameters.
            </p>
        <% 
        } 
        %>

        <a href="view_book.html" class="back-link">← Lookup Another Book</a>
    </div>

</body>
</html>
