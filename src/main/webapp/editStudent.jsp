<%@ page import="java.sql.*, com.library.dao.DBConnection" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Student</title>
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
    PreparedStatement ps = con.prepareStatement("SELECT email, password FROM users WHERE id=?");
    ps.setInt(1, id);
    ResultSet rs = ps.executeQuery();
    String email = "";
    String password = "";
    if (rs.next()) {
        email = rs.getString("email");
        password = rs.getString("password");
    }
%>

<h2>Edit Student</h2>

<form action="EditStudentServlet" method="post">
    <input type="hidden" name="id" value="<%= id %>">
    Email: <input type="email" name="email" value="<%= email %>" required><br><br>
    Password: <input type="text" name="password" value="<%= password %>" required><br><br>
    <input type="submit" value="Update">
</form>

<br>
<a href="viewStudents.jsp">Back to Student List</a>

<%
    rs.close();
    ps.close();
    con.close();
%>

</body>
</html>
