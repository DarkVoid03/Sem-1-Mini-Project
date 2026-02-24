<%@ page import="java.sql.*, com.library.dao.DBConnection" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Book</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
<%@ include file="navbar.jsp" %>

<%
    if (!"admin".equals(session.getAttribute("role"))) {
        response.sendRedirect("login.jsp");
        return;
    }

    int id = Integer.parseInt(request.getParameter("id"));
    Connection con = DBConnection.getConnection();
    PreparedStatement ps = con.prepareStatement("SELECT * FROM books WHERE id=?");
    ps.setInt(1, id);
    ResultSet rs = ps.executeQuery();

    String title = "", author = "", category = "";
    int available = 0, borrowDays = 0;

    if (rs.next()) {
        title = rs.getString("title");
        author = rs.getString("author");
        category = rs.getString("category");
        available = rs.getInt("available");
        borrowDays = rs.getInt("borrow_days");
    }
%>

<h2>Edit Book</h2>

<form action="EditBookServlet" method="post">
    <input type="hidden" name="id" value="<%= id %>">
    Title: <input type="text" name="title" value="<%= title %>" required><br><br>
    Author: <input type="text" name="author" value="<%= author %>" required><br><br>
    Category: <input type="text" name="category" value="<%= category %>" required><br><br>
    Quantity: <input type="number" name="available" value="<%= available %>" min="0" required><br><br>
    Borrow Days: <input type="number" name="borrow_days" value="<%= borrowDays %>" min="1" required><br><br>
    <input type="submit" value="Update Book">
</form>

<br>
<a href="ViewBooksServlet">Back to Books</a>

<%
    rs.close();
    ps.close();
    con.close();
%>

</body>
</html>
