<%@ page import="java.sql.*, com.library.dao.DBConnection" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student List</title>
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
        "SELECT id, email FROM users WHERE role='student'"
    );
    ResultSet rs = ps.executeQuery();
%>

<h2>Students</h2>
<a href="addStudent.jsp">Add Student</a>
<br><br>

<table border="1" cellpadding="5">
<tr>
    <th>ID</th>
    <th>Email</th>
    <th>Actions</th>
</tr>

<%
    while (rs.next()) {
%>
<tr>
    <td><%= rs.getInt("id") %></td>
    <td><%= rs.getString("email") %></td>
    <td>
        <a href="editStudent.jsp?id=<%= rs.getInt("id") %>">Edit</a>
        |
        <a href="DeleteStudentServlet?userId=<%= rs.getInt("id") %>"
           onclick="return confirm('Are you sure you want to delete this student?');">
           Delete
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
