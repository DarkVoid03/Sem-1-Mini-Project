<%@ page import="java.util.List, com.library.model.Book" %>
<!DOCTYPE html>
<html>
<head>
    <title>View Books</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
<%@ include file="navbar.jsp" %>

<%
    if (session.getAttribute("role") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<h2>Books List</h2>

<table border="1" cellpadding="5">
<tr>
    <th>ID</th>
    <th>Title</th>
    <th>Author</th>
    <th>Category</th>
    <th>Available</th>
    <th>Borrow Days</th>
    <th>Action</th>
</tr>

<%
    List<Book> list = (List<Book>) request.getAttribute("bookList");
    String role = (String) session.getAttribute("role");

    if (list != null) {
        for (Book b : list) {
%>
<tr>
    <td><%= b.getId() %></td>
    <td><%= b.getTitle() %></td>
    <td><%= b.getAuthor() %></td>
    <td><%= b.getCategory() %></td>
    <td><%= b.getAvailable() %></td>
    <td><%= b.getBorrowDays() %></td>

    <td>
    <%
        if ("admin".equals(role)) {
    %>
        <a href="editBook.jsp?id=<%= b.getId() %>">Edit</a>
        |
        <a href="DeleteBookServlet?bookId=<%= b.getId() %>"
           onclick="return confirm('Delete this book permanently?');">
           Delete
        </a>
    <%
        } else if ("student".equals(role) && b.getAvailable() > 0) {
    %>
        <a href="RequestBookServlet?bookId=<%= b.getId() %>">Request</a>
    <%
        } else {
    %>
        --
    <%
        }
    %>
    </td>
</tr>
<%
        }
    }
%>
</table>

<br>

<%
    if ("admin".equals(role)) {
%>
    <a href="adminDashboard.jsp">Back to Dashboard</a>
<%
    } else {
%>
    <a href="studentDashboard.jsp">Back to Dashboard</a>
<%
    }
%>

</body>
</html>
