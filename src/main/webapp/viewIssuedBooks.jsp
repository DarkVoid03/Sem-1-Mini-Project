<%@ page import="java.sql.*, java.util.*, com.library.dao.DBConnection" %>
<!DOCTYPE html>
<html>
<head>
    <title>Borrowed Books</title>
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
    	    "SELECT ir.id, ir.book_id, u.email, b.title, ir.issue_date, ir.due_date " +
    	    "FROM issue_records ir " +
    	    "JOIN users u ON ir.user_id=u.id " +
    	    "JOIN books b ON ir.book_id=b.id"
    	);
    ResultSet rs = ps.executeQuery();
%>

<h2>Borrowed Books</h2>

<table border="1" cellpadding="5">
<tr>
    <th>Record ID</th>
    <th>Student Email</th>
    <th>Book Title</th>
    <th>Issue Date</th>
    <th>Due Date</th>
    <th>Remaining Days</th>
    <th>Action</th>
</tr>

<%
    java.util.Date today = new java.util.Date();
    while (rs.next()) {
        java.sql.Date dueDate = rs.getDate("due_date");
        long remainingMillis = dueDate.getTime() - today.getTime();
        long remainingDays = remainingMillis / (1000 * 60 * 60 * 24);
%>
<tr>
    <td><%= rs.getInt("id") %></td>
    <td><%= rs.getString("email") %></td>
    <td><%= rs.getString("title") %></td>
    <td><%= rs.getDate("issue_date") %></td>
    <td><%= dueDate %></td>
    <td><%= remainingDays >= 0 ? remainingDays : 0 %></td>
    <td>
    <a href="ReturnBookServlet?issueId=<%= rs.getInt("id") %>&bookId=<%= rs.getInt("book_id") %>"
       onclick="return confirm('Confirm book return?')">
       Return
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
<a href="adminDashboard.jsp">Back to Dashboard</a>

</body>
</html>
