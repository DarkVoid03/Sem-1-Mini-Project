<%@ page import="java.sql.*, com.library.dao.DBConnection" %>
<!DOCTYPE html>
<html>
<head>
    <title>Book Requests</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
<%@ include file="navbar.jsp" %>

<%
    if (!"admin".equals(session.getAttribute("role"))) {
        response.sendRedirect("login.jsp");
        return;
    }

    Connection con = DBConnection.getConnection();
    PreparedStatement ps = con.prepareStatement(
        "SELECT br.id AS request_id, br.user_id, br.book_id, b.title, br.request_date " +
        "FROM book_requests br " +
        "JOIN books b ON br.book_id = b.id " +
        "WHERE br.status='PENDING'"
    );

    ResultSet rs = ps.executeQuery();
%>

<h2>Pending Book Requests</h2>

<table border="1" cellpadding="5">
<tr>
    <th>Request ID</th>
    <th>Book Title</th>
    <th>Request Date</th>
    <th>Action</th>
</tr>

<%
    while (rs.next()) {
        int requestId = rs.getInt("request_id");
        int userId = rs.getInt("user_id");
        int bookId = rs.getInt("book_id");
%>
<tr>
    <td><%= requestId %></td>
    <td><%= rs.getString("title") %></td>
    <td><%= rs.getDate("request_date") %></td>
    <td>
        <a href="ApproveRequestServlet?requestId=<%= requestId %>&userId=<%= userId %>&bookId=<%= bookId %>">
    		Approve
		</a>
        |
        <a href="DenyRequestServlet?requestId=<%= requestId %>">
            Deny
        </a>
    </td>
</tr>
<%
    }

    rs.close();
    ps.close();
    con.close();
%>

</table>

<br>
<a href="adminDashboard.jsp">Back</a>

</body>
</html>
