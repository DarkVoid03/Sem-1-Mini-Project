<%@ page import="java.util.*, com.library.controller.ViewMyBooksServlet.MyBook" %>
<!DOCTYPE html>
<html>
<head>
    <title>My Borrowed Books</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
<%@ include file="navbar.jsp" %>

<%
    List<MyBook> myBooks = (List<MyBook>) request.getAttribute("myBooks");
    java.util.Date today = new java.util.Date();
%>

<h2>My Borrowed Books</h2>

<table border="1" cellpadding="5">
<tr>
    <th>Title</th>
    <th>Issue Date</th>
    <th>Due Date</th>
    <th>Remaining Days</th>
</tr>

<%
    if (myBooks != null) {
        for (MyBook mb : myBooks) {
            long remainingDays = (mb.dueDate.getTime() - today.getTime()) / (1000*60*60*24);
%>
<tr>
    <td><%= mb.title %></td>
    <td><%= mb.issueDate %></td>
    <td><%= mb.dueDate %></td>
    <td><%= remainingDays >= 0 ? remainingDays : 0 %></td>
</tr>
<%
        }
    }
%>
</table>

<br>
<a href="studentDashboard.jsp">Back to Dashboard</a>

</body>
</html>
