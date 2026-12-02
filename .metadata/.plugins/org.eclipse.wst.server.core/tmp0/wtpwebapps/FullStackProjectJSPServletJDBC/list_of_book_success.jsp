<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.*,com.bean.BookBean"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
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
                                
                                
                                <td>
                                <a href="editServlet?bcode=<%=bb.getBcode()%>&bname=<%=bb.getBname()%>">Edit</a>
                                <a href="deleteServlet?bcode=<%=bb.getBcode()%>&bname=<%=bb.getBname()%>">Delete</a>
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