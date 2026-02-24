<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>

<%
    if (session.getAttribute("role") == null ||
        !"admin".equals(session.getAttribute("role"))) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<h2>Admin Dashboard</h2>
<div class="dashboard-container">
<form action="addBook.jsp" method="get">
    <button type="submit">Add Book</button>
</form>

<form action="ViewBooksServlet" method="get">
    <button type="submit">View Books</button>
</form>

<form action="viewStudents.jsp" method="get">
    <button type="submit">View / Edit Students</button>
</form>

<form action="viewRequests.jsp" method="get">
    <button type="submit">View Book Requests</button>
</form>

<form action="ViewBooksServlet" method="get">
    <button type="submit">View / Edit Books</button>
</form>

<form action="viewIssuedBooks.jsp" method="get">
    <button type="submit">View Borrowed Books</button>
</form>

<form action="logout.jsp" method="get" >
    <button type="submit" class="nav-link logout-link">Logout</button>
</form>
</div>
</body>
</html>
