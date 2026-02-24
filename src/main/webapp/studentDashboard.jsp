<!DOCTYPE html>
<html>
<head>
    <title>Student Dashboard</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>

<%
    if (session.getAttribute("role") == null ||
        !"student".equals(session.getAttribute("role"))) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<h2>Student Dashboard</h2>


        <form action="ViewBooksServlet" method="get">
            <button type="submit">View / Request Books</button>
        </form>

        <form action="ViewMyBooksServlet" method="get">
            <button type="submit">My Borrowed Books</button>
        </form>

        <form action="logout.jsp" method="get">
            <button type="submit">Logout</button>
        </form>



</body>
</html>
