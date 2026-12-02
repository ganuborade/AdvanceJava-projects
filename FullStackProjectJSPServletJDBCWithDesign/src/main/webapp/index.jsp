<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="com.bean.*"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Dashboard</title>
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
            min-height: 100vh;
            display: flex;
            flex-direction: column;
        }

        /* Top Navigation Header */
        .navbar {
            background-color: #ffffff;
            padding: 15px 30px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.06);
            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        .navbar h1 {
            font-size: 20px;
            color: #2c3e50;
        }

        .logout-btn {
            color: #e74c3c;
            text-decoration: none;
            font-weight: 600;
            font-size: 14px;
        }

        /* Main Content Container */
        .container {
            max-width: 1000px;
            margin: 40px auto;
            padding: 0 20px;
            width: 100%;
        }

        /* Dynamic Status Alert Box */
        .alert-success {
            background-color: #d4edda;
            color: #155724;
            border: 1px solid #c3e6cb;
            padding: 15px;
            border-radius: 8px;
            margin-bottom: 30px;
            font-size: 16px;
            font-weight: 500;
            box-shadow: 0 2px 8px rgba(21, 87, 36, 0.05);
        }

        .dashboard-title {
            font-size: 24px;
            margin-bottom: 24px;
            color: #2c3e50;
        }

        /* Grid Layout for Actions */
        .menu-grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
            gap: 20px;
        }

        /* Dashboard Item Cards */
        .menu-card {
            background: #ffffff;
            border-radius: 10px;
            padding: 24px;
            box-shadow: 0 4px 12px rgba(0,0,0,0.04);
            text-align: left;
            text-decoration: none;
            color: inherit;
            transition: transform 0.2s ease, box-shadow 0.2s ease, border-left 0.2s ease;
            border-left: 5px solid #3498db;
            display: flex;
            flex-direction: column;
            justify-content: space-between;
        }

        .menu-card:hover {
            transform: translateY(-3px);
            box-shadow: 0 6px 18px rgba(0,0,0,0.08);
        }

        /* Styling individual card accent colors for context */
        .card-add { border-left-color: #2ecc71; }
        .card-view { border-left-color: #3498db; }
        .card-view-all { border-left-color: #9b59b6; }
        .card-update { border-left-color: #f1c40f; }
        .card-delete { border-left-color: #e74c3c; }

        .menu-card h3 {
            font-size: 18px;
            color: #2c3e50;
            margin-bottom: 8px;
        }

        .menu-card p {
            font-size: 14px;
            color: #7f8c8d;
        }

        .card-arrow {
            align-self: flex-end;
            font-weight: bold;
            color: #95a5a6;
            margin-top: 15px;
        }
    </style>
</head>
<body>

    <%
    AdminBean ab = (AdminBean) request.getAttribute("abean");
    String msg = (String) request.getAttribute("msg");
    %>

    <!-- Simple Dashboard Navbar Header -->
    <header class="navbar">
        <h1>Book Inventory Management Portal</h1>
        <a href="admin_login.jsp" class="logout-btn">Log Out</a>
    </header>

    <div class="container">
        <!-- Display Dynamic Success Message if available -->
        <% if (msg != null && !msg.trim().isEmpty()) { %>
            <div class="alert-success">
                <%= msg %>
            </div>
        <% } %>

        <h2 class="dashboard-title">Welcome Back, Admin</h2>

        <!-- Main Dashboard Actions Grid -->
        <div class="menu-grid">
            
            <a href="book_info.html" class="menu-card card-add">
                <div>
                    <h3>Add Book Details</h3>
                    <p>Register new titles, specify stock quantities, and append catalog details.</p>
                </div>
                <div class="card-arrow">→</div>
            </a>

            <a href="view_book.html" class="menu-card card-view">
                <div>
                    <h3>View Book by Code</h3>
                    <p>Search and isolate individual library books instantly via primary key/ID codes.</p>
                </div>
                <div class="card-arrow">→</div>
            </a>

            <a href="viewAllBooks" class="menu-card card-view-all">
                <div>
                    <h3>View All Books</h3>
                    <p>Generate a structured report grid featuring every record inside your storage base.</p>
                </div>
                <div class="card-arrow">→</div>
            </a>

            <a href="update.html" class="menu-card card-update">
                <div>
                    <h3>Update Book</h3>
                    <p>Modify active values, edit pricing scales, or correct title entry typos safely.</p>
                </div>
                <div class="card-arrow">→</div>
            </a>

            <a href="delete.html" class="menu-card card-delete">
                <div>
                    <h3>Delete Book</h3>
                    <p>Permanently remove outdated data parameters or physical stock clear-outs from tracking.</p>
                </div>
                <div class="card-arrow">→</div>
            </a>

        </div>
    </div>

</body>
</html>
