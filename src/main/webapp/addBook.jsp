<!DOCTYPE html>
<html>
<head>
    <title>Add Book</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
<%@ include file="navbar.jsp" %>

<%
    if (session.getAttribute("role") == null ||
        !"admin".equals(session.getAttribute("role"))) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<h2>Add New Book</h2>

<form action="AddBookServlet" method="post">
    Title:
    <input type="text" name="title" required><br><br>

    Author:
    <input type="text" name="author" required><br><br>

    Category:
    <input type="text" name="category" required><br><br>

    Quantity:
    <input type="number" name="available" min="1" required><br><br>

    Borrow Days:
    <input type="number" name="borrow_days" min="1" required><br><br>

    <input type="submit" value="Add Book">
</form>

<br>
<a href="adminDashboard.jsp">Back to Dashboard</a>

</body>
</html>
