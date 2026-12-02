<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.*,com.bean.BookBean"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Book Inventory Catalog</title>
    <style>
        * {
            box-sizing: border-box;
            margin: 0;
            padding: 0;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        body {
            background-color: #f4f6f9;
            color: #333;
            padding: 40px 20px;
            min-height: 100vh;
        }

        .container {
            max-width: 1000px;
            margin: 0 auto;
            background: #ffffff;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 8px 24px rgba(0, 0, 0, 0.05);
        }

        .header-section {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 24px;
            border-bottom: 2px solid #f4f6f9;
            padding-bottom: 16px;
        }

        .header-section h2 {
            color: #2c3e50;
            font-size: 24px;
            font-weight: 600;
        }

        .back-btn {
            background-color: #3498db;
            color: white;
            text-decoration: none;
            padding: 10px 18px;
            border-radius: 6px;
            font-size: 14px;
            font-weight: 600;
            transition: background-color 0.2s;
        }

        .back-btn:hover {
            background-color: #2980b9;
        }

        /* Success Alert */
        .alert-success {
            background-color: #d4edda;
            color: #155724;
            border: 1px solid #c3e6cb;
            padding: 12px 16px;
            border-radius: 6px;
            margin-bottom: 20px;
            font-size: 14px;
            font-weight: 500;
        }

        /* Modern Table Styling */
        .table-responsive {
            overflow-x: auto;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            text-align: left;
            margin-top: 10px;
        }

        th {
            background-color: #f8f9fa;
            color: #7f8c8d;
            font-size: 13px;
            text-transform: uppercase;
            letter-spacing: 0.5px;
            padding: 14px 16px;
            font-weight: 600;
            border-bottom: 2px solid #dee2e6;
        }

        td {
            padding: 14px 16px;
            font-size: 15px;
            color: #495057;
            border-bottom: 1px solid #dee2e6;
            vertical-align: middle;
        }

        tr:hover td {
            background-color: #f8fafd;
        }

        /* Custom cell formatting labels */
        .code-badge {
            background-color: #e8f4fd;
            color: #1d8cf8;
            padding: 4px 8px;
            border-radius: 4px;
            font-family: monospace;
            font-weight: 600;
            font-size: 13px;
        }

        .qty-badge {
            background-color: #e2f7eb;
            color: #27ae60;
            padding: 4px 10px;
            border-radius: 20px;
            font-size: 13px;
            font-weight: 600;
            display: inline-block;
        }

        .qty-low {
            background-color: #fce8e6;
            color: #e74c3c;
        }

        .empty-state {
            text-align: center;
            padding: 40px;
            color: #7f8c8d;
            font-size: 16px;
        }
    </style>
</head>
<body>

    <div class="container">
        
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

        <div class="header-section">
            <h2>Book Inventory Catalog</h2>
            <a href="index.jsp" class="back-btn">Dashboard</a>
        </div>

        <div class="table-responsive">
            <table>
                <thead>
                    <tr>
                        <th>Book Code</th>
                        <th>Book Name</th>
                        <th>Author</th>
                        <th>Price</th>
                        <th>Quantity Available</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                    List<BookBean> list = (List<BookBean>) request.getAttribute("listOfBooks");
                    if (list != null && !list.isEmpty()) {
                        for (BookBean bb : list) {
                    %>
                            <tr>
                                <td><span class="code-badge"><%= bb.getBcode() %></span></td>
                                <td style="font-weight: 500; color: #2c3e50;"><%= bb.getBname() %></td>
                                <td><%= bb.getAuthor() %></td>
                                <td style="font-weight: 600;">₹<%= String.format("%.2f", bb.getPrice()) %></td>
                                <td>
                                    <!-- Displays a warning style badge if quantities are running low -->
                                    <span class="qty-badge <%= bb.getQty() < 5 ? "qty-low" : "" %>">
                                        <%= bb.getQty() %> units
                                    </span>
                                </td>
                            </tr>
                    <%
                        }
                    } else {
                    %>
                        <tr>
                            <td colspan="5" class="empty-state">
                                No books are currently registered inside the database system catalog.
                            </td>
                        </tr>
                    <%
                    }
                    %>
                </tbody>
            </table>
        </div>
    </div>

</body>
</html>
