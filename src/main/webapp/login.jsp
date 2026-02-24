<!DOCTYPE html>
<html>
<head>
    <title>Library Login</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>

<h2> Login</h2>

<%
    String error = request.getParameter("error");
    if ("InvalidCredentials".equals(error)) {
%>
    <p style="color:red;">Invalid email or password</p>
<%
    }
%>

<form action="LoginServlet" method="post">
    Email:
    <input type="email" name="email" required><br><br>

    Password:
    <input type="password" name="password" required><br><br>

    <input type="submit" value="Login">
    <a href="forgotPassword.jsp">Forgot Password?</a>
</form>

<br>


</body>
</html>
